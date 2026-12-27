// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class job implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mob b;

    public /* synthetic */ job(mob mobVar, byte b) {
        this.a = b;
        this.b = mobVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xm7 xm7Var;
        int i;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        int i4;
        int i5;
        ArrayList arrayList;
        int i6;
        switch (this.a) {
            case 0:
                mob mobVar = this.b;
                long j = mobVar.N;
                String str = mobVar.f;
                boolean z3 = mobVar.b;
                vqb vqbVar = mobVar.c;
                int i7 = mobVar.Q.a;
                byte b = 1;
                osb osbVar = null;
                if (tLObject instanceof TLRPC.Updates) {
                    mobVar.M = false;
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (vqbVar.b0) {
                        wp7.w1(i7).f4(updates, false);
                        an.h3(new kob(mobVar, b));
                        break;
                    } else {
                        int i8 = 0;
                        int i9 = 0;
                        TL_stories.StoryItem storyItem = null;
                        while (i8 < updates.updates.size()) {
                            if (updates.updates.get(i8) instanceof bec) {
                                TL_stories.StoryItem storyItem2 = ((bec) updates.updates.get(i8)).story;
                                storyItem2.attachPath = mobVar.e;
                                storyItem2.firstFramePath = str;
                                storyItem2.justUploaded = !z3;
                                int i10 = storyItem2.id;
                                if (storyItem == null) {
                                    storyItem = storyItem2;
                                } else {
                                    storyItem.media = storyItem2.media;
                                }
                                i9 = i10;
                            }
                            if (updates.updates.get(i8) instanceof cec) {
                                cec cecVar = (cec) updates.updates.get(i8);
                                if (storyItem == null) {
                                    storyItem = new TL_stories.TL_storyItem();
                                    int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                    storyItem.date = currentTime;
                                    int i11 = vqbVar.I0;
                                    if (i11 == Integer.MAX_VALUE) {
                                        i11 = 86400;
                                    }
                                    storyItem.expire_date = currentTime + i11;
                                    storyItem.parsedPrivacy = osbVar;
                                    ArrayList arrayList2 = vqbVar.F0;
                                    ArrayList<TLRPC.PrivacyRule> arrayList3 = new ArrayList<>();
                                    int i12 = 0;
                                    while (i12 < arrayList2.size()) {
                                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList2.get(i12);
                                        int i13 = i8;
                                        if (inputPrivacyRule != null) {
                                            if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowAll) {
                                                arrayList3.add(new TLRPC.TL_privacyValueAllowAll());
                                            } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowCloseFriends) {
                                                arrayList3.add(new TLRPC.TL_privacyValueAllowCloseFriends());
                                            } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowContacts) {
                                                arrayList3.add(new TLRPC.TL_privacyValueAllowContacts());
                                            } else {
                                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueDisallowUsers) {
                                                    TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = (TLRPC.TL_inputPrivacyValueDisallowUsers) inputPrivacyRule;
                                                    TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = new TLRPC.TL_privacyValueDisallowUsers();
                                                    z2 = z3;
                                                    i4 = i9;
                                                    int i14 = 0;
                                                    while (i14 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                                        i14 = vsf.f(i14, 1, tL_inputPrivacyValueDisallowUsers.users.get(i14).user_id, tL_privacyValueDisallowUsers.users);
                                                        i7 = i7;
                                                        arrayList2 = arrayList2;
                                                        i12 = i12;
                                                    }
                                                    i5 = i7;
                                                    arrayList = arrayList2;
                                                    i6 = i12;
                                                    arrayList3.add(tL_privacyValueDisallowUsers);
                                                } else {
                                                    z2 = z3;
                                                    i4 = i9;
                                                    i5 = i7;
                                                    arrayList = arrayList2;
                                                    i6 = i12;
                                                    if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                                        TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule;
                                                        TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                                        for (int i15 = 0; i15 < tL_inputPrivacyValueAllowUsers.users.size(); i15 = vsf.f(i15, 1, tL_inputPrivacyValueAllowUsers.users.get(i15).user_id, tL_privacyValueAllowUsers.users)) {
                                                        }
                                                        arrayList3.add(tL_privacyValueAllowUsers);
                                                    }
                                                }
                                                i12 = i6 + 1;
                                                i8 = i13;
                                                z3 = z2;
                                                i9 = i4;
                                                i7 = i5;
                                                arrayList2 = arrayList;
                                            }
                                        }
                                        z2 = z3;
                                        i4 = i9;
                                        i5 = i7;
                                        arrayList = arrayList2;
                                        i6 = i12;
                                        i12 = i6 + 1;
                                        i8 = i13;
                                        z3 = z2;
                                        i9 = i4;
                                        i7 = i5;
                                        arrayList2 = arrayList;
                                    }
                                    i = i8;
                                    z = z3;
                                    i2 = i9;
                                    i3 = i7;
                                    storyItem.privacy = arrayList3;
                                    storyItem.pinned = vqbVar.I0 == Integer.MAX_VALUE;
                                    storyItem.dialogId = aee.h(i3).n;
                                    storyItem.attachPath = mobVar.e;
                                    storyItem.firstFramePath = str;
                                    storyItem.id = cecVar.id;
                                    storyItem.justUploaded = !z;
                                    i8 = i + 1;
                                    z3 = z;
                                    i9 = i2;
                                    i7 = i3;
                                    osbVar = null;
                                }
                            }
                            i = i8;
                            z = z3;
                            i2 = i9;
                            i3 = i7;
                            i8 = i + 1;
                            z3 = z;
                            i9 = i2;
                            i7 = i3;
                            osbVar = null;
                        }
                        boolean z4 = z3;
                        int i16 = i7;
                        if (mobVar.w) {
                            vgd vgdVar = new vgd();
                            vgdVar.peer = wp7.w1(i16).n1(j);
                            vgdVar.id.add(Integer.valueOf(i9));
                            ConnectionsManager.getInstance(i16).sendRequest(vgdVar, new job(mobVar, (byte) 1));
                        } else {
                            if ((i9 == 0 || z4) && storyItem != null) {
                                bec becVar = new bec();
                                becVar.peer = wp7.w1(i16).C1(j);
                                becVar.story = storyItem;
                                an.h3(new uab((Object) mobVar, (Object) becVar, (byte) 25));
                            }
                            TLRPC.MessageMedia messageMedia = storyItem.media;
                            if (messageMedia != null && storyItem.attachPath != null) {
                                if (messageMedia.document != null) {
                                    gk4.I(i16).h0(storyItem.attachPath, storyItem.media.document);
                                } else {
                                    TLRPC.Photo photo = messageMedia.photo;
                                    if (photo != null) {
                                        gk4.I(i16).h0(storyItem.attachPath, gk4.y(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false));
                                    }
                                }
                            }
                            an.h3(new oxa((Object) mobVar, j, (Object) storyItem, (byte) 6));
                            wp7.w1(i16).e4(updates.updates, updates.users, updates.chats, false, updates.date);
                        }
                    }
                } else if (tLObject instanceof j0c) {
                    mobVar.P = (j0c) tLObject;
                } else if (tL_error != null && il4.r(tL_error.text) && vqbVar.c0 != null && (xm7Var = vqbVar.d0) != null) {
                    xm7Var.a(new lob(mobVar, (byte) 0));
                    vqbVar.d0 = null;
                    break;
                } else if (tL_error != null && !z3) {
                    an.h3(new uab((Object) mobVar, (Object) tL_error, (byte) 26));
                }
                an.h3(new kob(mobVar, (byte) 1));
                break;
            default:
                an.h3(new qnb(this.b.Q, (byte) 2));
                break;
        }
    }
}

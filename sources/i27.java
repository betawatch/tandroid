// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ i27(long j, red redVar, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = redVar;
        this.b = j;
        this.e = tLObject;
        this.f = tL_error;
        this.h = atomicBoolean;
        this.n = atomicInteger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // java.lang.Runnable
    public final void run() {
        c57 c57Var;
        boolean z;
        Runnable runnable;
        boolean z2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        long j = this.b;
        int i = 0;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                c57 c57Var2 = (c57) obj6;
                hvd hvdVar = (hvd) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                dv6 dv6Var = (dv6) obj2;
                Runnable runnable2 = (Runnable) obj;
                hvd.a((gvd) obj5);
                gvd d = hvd.d(hvdVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = c57Var2.getMessagesStorage().b;
                    Locale locale = Locale.US;
                    ?? r6 = 0;
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT m.data, m.mid, m.date, r.random_id FROM randoms_v2 as r INNER JOIN messages_v2 as m ON r.mid = m.mid AND r.uid = m.uid WHERE r.random_id IN(" + TextUtils.join(",", arrayList) + ")", new Object[0]);
                    while (true) {
                        boolean next = queryFinalized.next();
                        long j2 = this.b;
                        if (!next) {
                            int i2 = r6;
                            Runnable runnable3 = runnable2;
                            queryFinalized.dispose();
                            if (dv6Var.m() != 0) {
                                int i3 = i2;
                                while (i3 < dv6Var.m()) {
                                    ArrayList arrayList3 = (ArrayList) dv6Var.n(i3);
                                    int i4 = i2;
                                    while (i4 < arrayList3.size()) {
                                        TLRPC.MessageReplyHeader messageReplyHeader = ((hh7) arrayList3.get(i4)).k.reply_to;
                                        if (messageReplyHeader != null) {
                                            c57Var = c57Var2;
                                            messageReplyHeader.reply_to_random_id = 0L;
                                        } else {
                                            c57Var = c57Var2;
                                        }
                                        i4++;
                                        c57Var2 = c57Var;
                                    }
                                    i3++;
                                    i2 = 0;
                                }
                            }
                            hvd.a(d);
                            an.h3(new dn7((Object) c57Var2, (Object) hvd.d(hvdVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, (Object) arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                break;
                            }
                        } else {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r6);
                            if (byteBufferValue != 0) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                runnable = runnable2;
                                TLdeserialize.readAttachPath(byteBufferValue, c57Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList4 = (ArrayList) dv6Var.f(longValue);
                                dv6Var.l(longValue);
                                if (arrayList4 != null) {
                                    z = false;
                                    hh7 hh7Var = new hh7(c57Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(hh7Var);
                                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                                        hh7 hh7Var2 = (hh7) arrayList4.get(i5);
                                        hh7Var2.C = hh7Var;
                                        hh7Var2.m();
                                        hh7Var2.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = hh7Var2.k.reply_to;
                                        messageReplyHeader2.flags |= 16;
                                        messageReplyHeader2.reply_to_msg_id = hh7Var.P1();
                                    }
                                } else {
                                    z = false;
                                }
                            } else {
                                z = r6;
                                runnable = runnable2;
                            }
                            runnable2 = runnable;
                            r6 = z;
                        }
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
                break;
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((red) obj5, this.b, (TLObject) obj4, (TLRPC.TL_error) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                break;
            case 2:
                q56 q56Var = (q56) obj6;
                ((df) obj5).b(400L);
                q56.C0((Context) obj4, q56Var.a, -j, ((TLRPC.TL_chatInviteExported) obj3).subscription_pricing, (TLRPC.TL_chatInviteImporter) obj2, (TLRPC.ChannelParticipant) obj, q56Var.K0);
                break;
            case 3:
                qx1 qx1Var = (qx1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((TLRPC.TL_error) obj6) == null) {
                    TLRPC.User b2 = qx1Var.getMessagesController().b2(Long.valueOf(qx1Var.getUserConfig().e()));
                    doc docVar = (doc) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = docVar.photo.sizes;
                    TLRPC.PhotoSize y = gk4.y(arrayList5, q28.f2, false, null, false);
                    TLRPC.PhotoSize y2 = gk4.y(arrayList5, 800, false, null, false);
                    TLRPC.VideoSize z3 = docVar.photo.video_sizes.isEmpty() ? null : gk4.z(1000, docVar.photo.video_sizes);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    b2.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = docVar.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y == null || fileLocationArr[0] == null) {
                        z2 = true;
                    } else {
                        gk4.I(qx1Var.getCurrentAccount());
                        File M = gk4.M(y, null, true, true);
                        gk4.I(qx1Var.getCurrentAccount());
                        gk4.M(fileLocationArr[0], null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String j3 = uwb.j(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        String j4 = uwb.j(sb2, y.location.local_id, "@50_50");
                        z2 = true;
                        lz5.z().P(j3, j4, mz5.m(qx1Var.getCurrentAccount(), 1, b2));
                    }
                    if (z3 != null && str != null) {
                        gk4.I(qx1Var.getCurrentAccount());
                        new File(str).renameTo(gk4.M(z3, "mp4", z2, z2));
                    } else if (y2 != null && fileLocationArr2[0] != null) {
                        gk4.I(qx1Var.getCurrentAccount());
                        File M2 = gk4.M(y2, null, true, true);
                        gk4.I(qx1Var.getCurrentAccount());
                        gk4.M(fileLocationArr2[0], null, true, true).renameTo(M2);
                    }
                    qx1Var.getMessagesController().W0(b2.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(b2);
                    qx1Var.getMessagesStorage().r1(arrayList6, null, false, true);
                    TLRPC.UserFull c2 = qx1Var.getMessagesController().c2(j);
                    c2.profile_photo = docVar.photo;
                    qx1Var.getMessagesStorage().q2(c2, false);
                    w51.b0(qx1Var).V(Collections.singletonList(b2), an.X2(oo6.M0(2131754172, null)), an.S2(oo6.M0(2131754173, null), -1, 0, new sq0(j, qx1Var), null), null).j();
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj5;
                bqd bqdVar = (bqd) obj4;
                as9 as9Var = new as9(activity, bqdVar, this.b, (byte[]) obj3);
                as9Var.F0((lhc) obj6);
                as9Var.t1 = new jqa((qx1) obj2, activity, bqdVar, (hh7) obj, false, (byte) 15);
                as9Var.show();
                break;
            case 5:
                h1e h1eVar = (h1e) obj6;
                slc slcVar = (slc) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                e60 e60Var = (e60) obj;
                h1eVar.getMessagesController().q4(slcVar.users, false);
                h1eVar.getMessagesController().j4(slcVar.chats, false);
                long j5 = this.b;
                h1eVar.v(j5, arrayList7, (dv6) obj2, false, 2, -1);
                long j6 = -j5;
                h1eVar.getMessagesStorage().H1(h1eVar.getConnectionsManager().getCurrentTime(), j6, (List) h1eVar.a.f(j5), true);
                h1eVar.getMessagesStorage().o1(slcVar.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj7 = arrayList7.get(i);
                    i++;
                    hashSet.remove(Long.valueOf(cm3.n(((TLRPC.TL_forumTopic) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    ms7 messagesStorage = h1eVar.getMessagesStorage();
                    long j7 = j6;
                    j6 = j7;
                    messagesStorage.a.b(new pq7(messagesStorage, j7, longValue2, (byte) 2));
                    h1eVar.t(j5, longValue2);
                }
                if (e60Var != null) {
                    e60Var.run();
                    break;
                }
                break;
            default:
                final z3e z3eVar = (z3e) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                c8 c8Var = (c8) obj4;
                final w66 w66Var = (w66) obj3;
                final TLRPC.User user = (TLRPC.User) obj2;
                final TLRPC.Chat chat = (TLRPC.Chat) obj;
                final boolean z4 = (channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant.banned_rights) != null && tL_chatBannedRights.view_messages;
                c8Var.setVisibility(0);
                c8Var.setText(oo6.M0(z4 ? 2131743361 : 2131753680, null));
                final long j8 = this.b;
                c8Var.setOnClickListener(new View.OnClickListener() { // from class: l3e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        z3e z3eVar2 = z3e.this;
                        int i6 = z3eVar2.e;
                        w66Var.v();
                        boolean z5 = z4;
                        TLRPC.User user2 = user;
                        if (!z5) {
                            wp7.w1(i6).f0(j8, user2, null, false, false);
                            return;
                        }
                        zwc zwcVar = new zwc();
                        zwcVar.participant = wp7.r1(user2);
                        zwcVar.channel = wp7.k1(chat);
                        zwcVar.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i6).sendRequest(zwcVar, new sia(z3eVar2, (byte) 15));
                    }
                });
                break;
        }
    }

    public /* synthetic */ i27(h1e h1eVar, slc slcVar, long j, ArrayList arrayList, dv6 dv6Var, HashSet hashSet, e60 e60Var) {
        this.a = (byte) 5;
        this.c = h1eVar;
        this.d = slcVar;
        this.b = j;
        this.f = arrayList;
        this.h = dv6Var;
        this.e = hashSet;
        this.n = e60Var;
    }

    public /* synthetic */ i27(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ i27(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ i27(TLRPC.TL_error tL_error, qx1 qx1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.d = qx1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }
}

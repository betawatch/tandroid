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
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_phone_getGroupCallChainBlocks;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ d37(long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error, TLMethod_phone_getGroupCallChainBlocks tLMethod_phone_getGroupCallChainBlocks) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = tLMethod_phone_getGroupCallChainBlocks;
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
        x57 x57Var;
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
                x57 x57Var2 = (x57) obj6;
                qdc qdcVar = (qdc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                mv6 mv6Var = (mv6) obj2;
                Runnable runnable2 = (Runnable) obj;
                qdc.a((pdc) obj5);
                pdc d = qdc.d(qdcVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = x57Var2.getMessagesStorage().b;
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
                            if (mv6Var.m() != 0) {
                                int i3 = i2;
                                while (i3 < mv6Var.m()) {
                                    ArrayList arrayList3 = (ArrayList) mv6Var.n(i3);
                                    int i4 = i2;
                                    while (i4 < arrayList3.size()) {
                                        TLRPC.MessageReplyHeader messageReplyHeader = ((fi7) arrayList3.get(i4)).k.reply_to;
                                        if (messageReplyHeader != null) {
                                            x57Var = x57Var2;
                                            messageReplyHeader.reply_to_random_id = 0L;
                                        } else {
                                            x57Var = x57Var2;
                                        }
                                        i4++;
                                        x57Var2 = x57Var;
                                    }
                                    i3++;
                                    i2 = 0;
                                }
                            }
                            qdc.a(d);
                            cn.g3(new qn7((Object) x57Var2, (Object) qdc.d(qdcVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, (Object) arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                break;
                            }
                        } else {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r6);
                            if (byteBufferValue != 0) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                runnable = runnable2;
                                TLdeserialize.readAttachPath(byteBufferValue, x57Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList4 = (ArrayList) mv6Var.f(longValue);
                                mv6Var.l(longValue);
                                if (arrayList4 != null) {
                                    z = false;
                                    fi7 fi7Var = new fi7(x57Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(fi7Var);
                                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                                        fi7 fi7Var2 = (fi7) arrayList4.get(i5);
                                        fi7Var2.C = fi7Var;
                                        fi7Var2.m();
                                        fi7Var2.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = fi7Var2.k.reply_to;
                                        messageReplyHeader2.flags |= 16;
                                        messageReplyHeader2.reply_to_msg_id = fi7Var.P1();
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
                    tk4.g(e, true);
                    return;
                }
                break;
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((TLMethod_phone_getGroupCallChainBlocks) obj5, this.b, (TLObject) obj4, (TLRPC.TL_error) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                break;
            case 2:
                a66 a66Var = (a66) obj6;
                ((ef) obj5).b(400L);
                a66.C0((Context) obj4, a66Var.a, -j, ((TLRPC.TL_chatInviteExported) obj3).subscription_pricing, (TLRPC.TL_chatInviteImporter) obj2, (TLRPC.ChannelParticipant) obj, a66Var.K0);
                break;
            case 3:
                yx1 yx1Var = (yx1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((TLRPC.TL_error) obj6) == null) {
                    TLRPC.User a2 = yx1Var.getMessagesController().a2(Long.valueOf(yx1Var.getUserConfig().e()));
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize y = ok4.y(arrayList5, j38.f2, false, null, false);
                    TLRPC.PhotoSize y2 = ok4.y(arrayList5, 800, false, null, false);
                    TLRPC.VideoSize z3 = tL_photos_photo.photo.video_sizes.isEmpty() ? null : ok4.z(1000, tL_photos_photo.photo.video_sizes);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    a2.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y == null || fileLocationArr[0] == null) {
                        z2 = true;
                    } else {
                        ok4.I(yx1Var.getCurrentAccount());
                        File M = ok4.M(y, null, true, true);
                        ok4.I(yx1Var.getCurrentAccount());
                        ok4.M(fileLocationArr[0], null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String i6 = xyb.i(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        String i7 = xyb.i(sb2, y.location.local_id, "@50_50");
                        z2 = true;
                        wz5.z().P(i6, i7, xz5.m(yx1Var.getCurrentAccount(), 1, a2));
                    }
                    if (z3 != null && str != null) {
                        ok4.I(yx1Var.getCurrentAccount());
                        new File(str).renameTo(ok4.M(z3, "mp4", z2, z2));
                    } else if (y2 != null && fileLocationArr2[0] != null) {
                        ok4.I(yx1Var.getCurrentAccount());
                        File M2 = ok4.M(y2, null, true, true);
                        ok4.I(yx1Var.getCurrentAccount());
                        ok4.M(fileLocationArr2[0], null, true, true).renameTo(M2);
                    }
                    yx1Var.getMessagesController().V0(a2.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(a2);
                    yx1Var.getMessagesStorage().q1(arrayList6, null, false, true);
                    TLRPC.UserFull b2 = yx1Var.getMessagesController().b2(j);
                    b2.profile_photo = tL_photos_photo.photo;
                    yx1Var.getMessagesStorage().p2(b2, false);
                    d61.b0(yx1Var).V(Collections.singletonList(a2), cn.W2(xo6.M0(2131754172, null)), cn.R2(xo6.M0(2131754173, null), -1, 0, new wq0(j, yx1Var), null), null).j();
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj5;
                h8c h8cVar = (h8c) obj4;
                gt9 gt9Var = new gt9(activity, h8cVar, this.b, (byte[]) obj3);
                gt9Var.E0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj6);
                gt9Var.t1 = new omd((yx1) obj2, activity, h8cVar, (fi7) obj, (byte) 14);
                gt9Var.show();
                break;
            case 5:
                qjc qjcVar = (qjc) obj6;
                TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                g60 g60Var = (g60) obj;
                qjcVar.getMessagesController().o4(tL_messages_savedDialogs.users, false);
                qjcVar.getMessagesController().h4(tL_messages_savedDialogs.chats, false);
                long j3 = this.b;
                qjcVar.v(j3, arrayList7, (mv6) obj2, false, 2, -1);
                long j4 = -j3;
                qjcVar.getMessagesStorage().G1(qjcVar.getConnectionsManager().getCurrentTime(), j4, (List) qjcVar.a.f(j3), true);
                qjcVar.getMessagesStorage().n1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj7 = arrayList7.get(i);
                    i++;
                    hashSet.remove(Long.valueOf(km3.n(((TLRPC.TL_forumTopic) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    et7 messagesStorage = qjcVar.getMessagesStorage();
                    long j5 = j4;
                    j4 = j5;
                    messagesStorage.a.b(new jr7(messagesStorage, j5, longValue2, (byte) 2));
                    qjcVar.t(j3, longValue2);
                }
                if (g60Var != null) {
                    g60Var.run();
                    break;
                }
                break;
            default:
                final imc imcVar = (imc) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                c8 c8Var = (c8) obj4;
                final g76 g76Var = (g76) obj3;
                final TLRPC.User user = (TLRPC.User) obj2;
                final TLRPC.Chat chat = (TLRPC.Chat) obj;
                final boolean z4 = (channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant.banned_rights) != null && tL_chatBannedRights.view_messages;
                c8Var.setVisibility(0);
                c8Var.setText(xo6.M0(z4 ? 2131743358 : 2131753680, null));
                final long j6 = this.b;
                c8Var.setOnClickListener(new View.OnClickListener() { // from class: ulc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        imc imcVar2 = imc.this;
                        int i8 = imcVar2.e;
                        g76Var.v();
                        boolean z5 = z4;
                        TLRPC.User user2 = user;
                        if (!z5) {
                            pq7.v1(i8).e0(j6, user2, null, false, false);
                            return;
                        }
                        TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
                        tLMethod_channels_editBanned.participant = pq7.q1(user2);
                        tLMethod_channels_editBanned.channel = pq7.j1(chat);
                        tLMethod_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i8).sendRequest(tLMethod_channels_editBanned, new aka(imcVar2, (byte) 15));
                    }
                });
                break;
        }
    }

    public /* synthetic */ d37(qjc qjcVar, TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs, long j, ArrayList arrayList, mv6 mv6Var, HashSet hashSet, g60 g60Var) {
        this.a = (byte) 5;
        this.c = qjcVar;
        this.d = tL_messages_savedDialogs;
        this.b = j;
        this.f = arrayList;
        this.h = mv6Var;
        this.e = hashSet;
        this.n = g60Var;
    }

    public /* synthetic */ d37(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ d37(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ d37(TLRPC.TL_error tL_error, yx1 yx1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.d = yx1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class br6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ br6(long j, bvb bvbVar, fke fkeVar, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = fkeVar;
        this.b = j;
        this.e = tLObject;
        this.f = bvbVar;
        this.h = atomicBoolean;
        this.n = atomicInteger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // java.lang.Runnable
    public final void run() {
        ut6 ut6Var;
        boolean z;
        Runnable runnable;
        boolean z2;
        mlb mlbVar;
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
                ut6 ut6Var2 = (ut6) obj6;
                yze yzeVar = (yze) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                xj6 xj6Var = (xj6) obj2;
                Runnable runnable2 = (Runnable) obj;
                yze.a((xze) obj5);
                xze d = yze.d(yzeVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = ut6Var2.getMessagesStorage().b;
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
                            if (xj6Var.m() != 0) {
                                int i3 = i2;
                                while (i3 < xj6Var.m()) {
                                    ArrayList arrayList3 = (ArrayList) xj6Var.n(i3);
                                    int i4 = i2;
                                    while (i4 < arrayList3.size()) {
                                        agc agcVar = ((n57) arrayList3.get(i4)).k.reply_to;
                                        if (agcVar != null) {
                                            ut6Var = ut6Var2;
                                            agcVar.reply_to_random_id = 0L;
                                        } else {
                                            ut6Var = ut6Var2;
                                        }
                                        i4++;
                                        ut6Var2 = ut6Var;
                                    }
                                    i3++;
                                    i2 = 0;
                                }
                            }
                            yze.a(d);
                            pm.h3(new qa7((Object) ut6Var2, (Object) yze.d(yzeVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, (Object) arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                break;
                            }
                        } else {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r6);
                            if (byteBufferValue != 0) {
                                a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                runnable = runnable2;
                                pvd.b(TLdeserialize, byteBufferValue, ut6Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList4 = (ArrayList) xj6Var.f(longValue);
                                xj6Var.l(longValue);
                                if (arrayList4 != null) {
                                    z = false;
                                    n57 n57Var = new n57(ut6Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(n57Var);
                                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                                        n57 n57Var2 = (n57) arrayList4.get(i5);
                                        n57Var2.C = n57Var;
                                        n57Var2.m();
                                        n57Var2.k.reply_to = new bgc();
                                        agc agcVar2 = n57Var2.k.reply_to;
                                        agcVar2.flags |= 16;
                                        agcVar2.reply_to_msg_id = n57Var.Q1();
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
                    xc4.g(e, true);
                    return;
                }
                break;
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((fke) obj5, this.b, (TLObject) obj4, (bvb) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                break;
            case 2:
                ou5 ou5Var = (ou5) obj6;
                ((bf) obj5).b(400L);
                ou5.C0((Context) obj4, ou5Var.a, -j, ((cvb) obj3).subscription_pricing, (inb) obj2, (TLRPC.ChannelParticipant) obj, ou5Var.K0);
                break;
            case 3:
                ku1 ku1Var = (ku1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((bvb) obj6) == null) {
                    w8d b2 = ku1Var.getMessagesController().b2(Long.valueOf(ku1Var.getUserConfig().e()));
                    psd psdVar = (psd) tLObject;
                    ArrayList<qnc> arrayList5 = psdVar.photo.sizes;
                    qnc y = sc4.y(arrayList5, jq7.f2, false, null, false);
                    qnc y2 = sc4.y(arrayList5, 800, false, null, false);
                    hbd z3 = psdVar.photo.video_sizes.isEmpty() ? null : sc4.z(1000, psdVar.photo.video_sizes);
                    v9d v9dVar = new v9d();
                    b2.photo = v9dVar;
                    v9dVar.photo_id = psdVar.photo.id;
                    if (y != null) {
                        v9dVar.photo_small = y.location;
                    }
                    if (y2 != null) {
                        v9dVar.photo_big = y2.location;
                    }
                    if (y == null || fileLocationArr[0] == null) {
                        z2 = true;
                    } else {
                        sc4.I(ku1Var.getCurrentAccount());
                        File M = sc4.M(y, null, true, true);
                        sc4.I(ku1Var.getCurrentAccount());
                        sc4.M(fileLocationArr[0], null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String k = dja.k(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        String k2 = dja.k(sb2, y.location.local_id, "@50_50");
                        z2 = true;
                        uo5.z().P(k, k2, vo5.m(ku1Var.getCurrentAccount(), 1, b2));
                    }
                    if (z3 != null && str != null) {
                        sc4.I(ku1Var.getCurrentAccount());
                        new File(str).renameTo(sc4.M(z3, "mp4", z2, z2));
                    } else if (y2 != null && fileLocationArr2[0] != null) {
                        sc4.I(ku1Var.getCurrentAccount());
                        File M2 = sc4.M(y2, null, true, true);
                        sc4.I(ku1Var.getCurrentAccount());
                        sc4.M(fileLocationArr2[0], null, true, true).renameTo(M2);
                    }
                    ku1Var.getMessagesController().W0(b2.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(b2);
                    ku1Var.getMessagesStorage().s1(arrayList6, null, false, true);
                    x8d c2 = ku1Var.getMessagesController().c2(j);
                    c2.profile_photo = psdVar.photo;
                    ku1Var.getMessagesStorage().r2(c2, false);
                    d41.b0(ku1Var).V(Collections.singletonList(b2), pm.X2(md6.M0(2131754172, null)), pm.S2(md6.M0(2131754173, null), -1, 0, new lp0(j, ku1Var), null), null).j();
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj5;
                ave aveVar = (ave) obj4;
                ic9 ic9Var = new ic9(activity, aveVar, this.b, (byte[]) obj3);
                ic9Var.F0((rhd) obj6);
                ic9Var.t1 = new m7g((ku1) obj2, activity, aveVar, (n57) obj, (byte) 16);
                ic9Var.show();
                break;
            case 5:
                t5f t5fVar = (t5f) obj6;
                qod qodVar = (qod) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                j50 j50Var = (j50) obj;
                t5fVar.getMessagesController().o4(qodVar.users, false);
                t5fVar.getMessagesController().h4(qodVar.chats, false);
                long j3 = this.b;
                t5fVar.v(j3, arrayList7, (xj6) obj2, false, 2, -1);
                long j4 = -j3;
                t5fVar.getMessagesStorage().I1(t5fVar.getConnectionsManager().getCurrentTime(), j4, (List) t5fVar.a.f(j3), true);
                t5fVar.getMessagesStorage().p1(qodVar.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj7 = arrayList7.get(i);
                    i++;
                    hashSet.remove(Long.valueOf(pth.n(((xvb) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    hg7 messagesStorage = t5fVar.getMessagesStorage();
                    long j5 = j4;
                    j4 = j5;
                    messagesStorage.a.b(new ke7(messagesStorage, j5, longValue2, (byte) 2));
                    t5fVar.t(j3, longValue2);
                }
                if (j50Var != null) {
                    j50Var.run();
                    break;
                }
                break;
            default:
                final c8f c8fVar = (c8f) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                c8 c8Var = (c8) obj4;
                final uv5 uv5Var = (uv5) obj3;
                final w8d w8dVar = (w8d) obj2;
                final jlb jlbVar = (jlb) obj;
                final boolean z4 = (channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (mlbVar = channelParticipant.banned_rights) != null && mlbVar.view_messages;
                c8Var.setVisibility(0);
                c8Var.setText(md6.M0(z4 ? 2131743263 : 2131753680, null));
                final long j6 = this.b;
                c8Var.setOnClickListener(new View.OnClickListener() { // from class: p7f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        c8f c8fVar2 = c8f.this;
                        int i6 = c8fVar2.e;
                        uv5Var.v();
                        boolean z5 = z4;
                        w8d w8dVar2 = w8dVar;
                        if (!z5) {
                            rd7.w1(i6).f0(j6, w8dVar2, null, false, false);
                            return;
                        }
                        m2e m2eVar = new m2e();
                        m2eVar.participant = rd7.q1(w8dVar2);
                        m2eVar.channel = rd7.k1(jlbVar);
                        m2eVar.banned_rights = new mlb();
                        ConnectionsManager.getInstance(i6).sendRequest(m2eVar, new xfa(c8fVar2, (byte) 14));
                    }
                });
                break;
        }
    }

    public /* synthetic */ br6(bvb bvbVar, ku1 ku1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = bvbVar;
        this.d = ku1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }

    public /* synthetic */ br6(t5f t5fVar, qod qodVar, long j, ArrayList arrayList, xj6 xj6Var, HashSet hashSet, j50 j50Var) {
        this.a = (byte) 5;
        this.c = t5fVar;
        this.d = qodVar;
        this.b = j;
        this.f = arrayList;
        this.h = xj6Var;
        this.e = hashSet;
        this.n = j50Var;
    }

    public /* synthetic */ br6(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ br6(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }
}

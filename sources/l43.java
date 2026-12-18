// default package

import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ExternalActionActivity;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ l43(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0635  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        TLRPC.User user;
        SQLiteCursor sQLiteCursor2;
        int i;
        SQLiteDatabase sQLiteDatabase;
        long j = 0;
        byte b = 4;
        byte b2 = 3;
        b2 = 3;
        int i2 = 0;
        SQLiteCursor sQLiteCursor3 = null;
        r9 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r9 = null;
        SQLiteCursor sQLiteCursor4 = null;
        switch (this.a) {
            case 0:
                r3c r3cVar = (r3c) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                f6c f6cVar = (f6c) this.d;
                r3cVar.setText(charSequence);
                m7c.X(r3cVar.getTextView(), j6c.v6, f6cVar);
                return;
            case 1:
                bp3 bp3Var = (bp3) this.b;
                mk1 mk1Var = (mk1) this.c;
                e eVar = (e) this.d;
                bp3Var.removeSelfFromStack();
                mk1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 2:
                bp3 bp3Var2 = (bp3) this.b;
                ap3 ap3Var = (ap3) this.c;
                int length = ((Object[]) this.d).length;
                bp3Var2.W4(ap3Var);
                po3 po3Var = bp3Var2.D0;
                if (po3Var == null || po3Var.getVisibility() != 0) {
                    return;
                }
                bp3Var2.D0.d();
                return;
            case 3:
                so3 so3Var = (so3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ko7 ko7Var = (ko7) this.d;
                boolean z = zArr[0];
                bp3 bp3Var3 = so3Var.b;
                if (z) {
                    bp3Var3.presentFragment(new zl4(ko7Var, null));
                    return;
                } else {
                    pm4.V0(bp3Var3, ko7Var, null);
                    return;
                }
            case 4:
                sp3 sp3Var = (sp3) this.b;
                sr7 sr7Var = (sr7) this.c;
                rp3 rp3Var = (rp3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = sr7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
                    str = null;
                    while (queryFinalized.next()) {
                        try {
                            arrayList4.add(Long.valueOf(queryFinalized.longValue(0)));
                            j = Math.max(j, queryFinalized.longValue(1));
                            str = queryFinalized.stringValue(2);
                        } catch (Exception e) {
                            e = e;
                            sQLiteCursor = queryFinalized;
                            try {
                                pj4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                cm.f3(new lm7((Object) sp3Var, (Object) arrayList3, j, (Object) str, (Object) rp3Var, (byte) 6));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor = queryFinalized;
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    queryFinalized.dispose();
                    ArrayList k0 = sr7Var.k0(arrayList4);
                    int size = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList4.get(i3);
                        i3++;
                        long longValue = ((Long) obj).longValue();
                        int size2 = k0.size();
                        int i4 = i2;
                        while (true) {
                            if (i2 < size2) {
                                Object obj2 = k0.get(i2);
                                i2++;
                                user = (TLRPC.User) obj2;
                                if (user != null) {
                                    arrayList = arrayList4;
                                    arrayList2 = k0;
                                    if (user.id == longValue) {
                                    }
                                } else {
                                    arrayList = arrayList4;
                                    arrayList2 = k0;
                                }
                                arrayList4 = arrayList;
                                k0 = arrayList2;
                            } else {
                                arrayList = arrayList4;
                                arrayList2 = k0;
                                user = null;
                            }
                        }
                        if (user != null) {
                            arrayList3.add(user);
                        }
                        arrayList4 = arrayList;
                        i2 = i4;
                        k0 = arrayList2;
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    str = null;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                cm.f3(new lm7((Object) sp3Var, (Object) arrayList3, j, (Object) str, (Object) rp3Var, (byte) 6));
                return;
            case 5:
                ar3 ar3Var = (ar3) this.b;
                HashSet hashSet = (HashSet) this.c;
                pq3 pq3Var = (pq3) this.d;
                int i5 = ar3Var.w0;
                ep7 s1 = ep7.s1(i5);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? s1.V : s1.U;
                    sr7 a0 = sr7.a0(i5);
                    try {
                        sQLiteDatabase = a0.b;
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor2 = null;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    if (booleanValue) {
                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT outbox_max FROM dialogs WHERE did = " + longValue2, new Object[0]);
                        try {
                            try {
                            } catch (Throwable th5) {
                                th = th5;
                                sQLiteCursor3 = sQLiteCursor2;
                                if (sQLiteCursor3 != null) {
                                    sQLiteCursor3.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            a0.p(e, true);
                            if (sQLiteCursor2 != null) {
                                sQLiteCursor2.dispose();
                            }
                            i = 0;
                            concurrentHashMap.put(l, Integer.valueOf(i));
                        }
                        if (sQLiteCursor2.next()) {
                            i = sQLiteCursor2.intValue(0);
                            sQLiteCursor2.dispose();
                            concurrentHashMap.put(l, Integer.valueOf(i));
                        }
                        i = 0;
                        sQLiteCursor2.dispose();
                        concurrentHashMap.put(l, Integer.valueOf(i));
                    } else {
                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT last_mid, inbox_max FROM dialogs WHERE did = " + longValue2, new Object[0]);
                        if (sQLiteCursor2.next()) {
                            int intValue = sQLiteCursor2.intValue(0);
                            int intValue2 = sQLiteCursor2.intValue(1);
                            if (intValue2 <= intValue) {
                                i = intValue2;
                                sQLiteCursor2.dispose();
                                concurrentHashMap.put(l, Integer.valueOf(i));
                            }
                        }
                        i = 0;
                        sQLiteCursor2.dispose();
                        concurrentHashMap.put(l, Integer.valueOf(i));
                    }
                }
                cm.f3(pq3Var);
                return;
            case 6:
                ((yq3) this.b).a((cu6) this.d, (ArrayList) this.c);
                return;
            case 7:
                kr3 kr3Var = (kr3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                ir3 ir3Var = (ir3) this.d;
                kr3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                kr3Var.b();
                ir3Var.d(null, null);
                return;
            case 8:
                ns3 ns3Var = (ns3) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                ns3Var.getClass();
                DictationAsr.u0(str2, str3);
                ns3Var.D(str2);
                return;
            case 9:
                ns3 ns3Var2 = (ns3) this.b;
                String str4 = (String) this.c;
                jr3 jr3Var = (jr3) this.d;
                if (ns3Var2.r == 4) {
                    ns3Var2.J(3);
                    ns3Var2.y(str4);
                    ns3Var2.w.e(jr3Var.a(), false);
                    ns3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 10:
                ku3 ku3Var = (ku3) this.b;
                Runnable runnable = (Runnable) this.c;
                ju3 ju3Var = (ju3) this.d;
                ku3Var.getClass();
                runnable.run();
                Utilities.e.b(new gj3(ku3Var, ju3Var, (byte) 22));
                return;
            case 11:
                bw3 bw3Var = (bw3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = bw3Var.K;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = bw3Var.L;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 12:
                ax3 ax3Var = (ax3) this.b;
                ((bx3) this.c).a(ax3Var.a, ax3Var.b, (Exception) this.d);
                return;
            case 13:
                ax3 ax3Var2 = (ax3) this.b;
                ((bx3) this.c).m(ax3Var2.a, ax3Var2.b, (c5g) this.d);
                return;
            case 14:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 15:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 16:
                ((q14) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (ug7) this.d);
                return;
            case 17:
                j24 j24Var = (j24) this.b;
                String str5 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = j24Var.w;
                k24 k24Var = j24Var.R;
                ArrayList arrayList10 = j24Var.s;
                if (TextUtils.equals(str5, j24Var.L)) {
                    j24Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    j24Var.H.clear();
                    j24Var.n.clear();
                    j24Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        j24Var.y = tL_messages_stickers.stickers.size() + j24Var.y;
                    }
                    j24Var.M = j24Var.L;
                    j24Var.f();
                    z14 z14Var = k24Var.b;
                    int i6 = z14.s3;
                    z14Var.G1(0, 0);
                    k24Var.f.c(false);
                    k24Var.e.n(false);
                    return;
                }
                return;
            case 18:
                f63 f63Var = (f63) this.b;
                a6f a6fVar = (a6f) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    qv4 a = f4f.a(f63Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    pv4 pv4Var = (pv4) a.a;
                    synchronized (pv4Var.c) {
                        try {
                            pv4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.a(new e34(a6fVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    a6fVar.a(th6);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 19:
                FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.b;
                Intent intent = (Intent) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                try {
                    firebaseMessagingService.b(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(null);
                }
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                ee eeVar = (ee) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    eeVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ee u0 = ek.u0(externalActionActivity, on6.M0(2131743342, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new cg(externalActionActivity, tL_error, (byte) 9));
                        } else {
                            externalActionActivity.setResult(1, new Intent().putExtra("error", tL_error.text));
                            externalActionActivity.finish();
                        }
                    } else if ("BOT_INVALID".equals(tL_error.text) || "PUBLIC_KEY_REQUIRED".equals(tL_error.text) || "PUBLIC_KEY_INVALID".equals(tL_error.text) || "SCOPE_EMPTY".equals(tL_error.text) || "PAYLOAD_EMPTY".equals(tL_error.text)) {
                        externalActionActivity.setResult(1, new Intent().putExtra("error", tL_error.text));
                        externalActionActivity.finish();
                    } else {
                        externalActionActivity.setResult(0);
                        externalActionActivity.finish();
                    }
                    return;
                } catch (Exception e5) {
                    pj4.g(e5, true);
                    return;
                }
            case 21:
                sr7 sr7Var2 = (sr7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                rnc rncVar = (rnc) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = sr7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size3 = arrayList12.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj3 = arrayList12.get(i7);
                            i7++;
                            arrayList14.add(Long.valueOf(((af4) obj3).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                TLRPC.TL_factCheck TLdeserialize = TLRPC.TL_factCheck.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (TLdeserialize != null) {
                                    int i8 = -1;
                                    while (i2 < arrayList12.size()) {
                                        if (TLdeserialize.hash == ((af4) arrayList12.get(i2)).b) {
                                            i8 = i2;
                                        }
                                        i2++;
                                    }
                                    if (i8 >= 0 && i8 < arrayList13.size()) {
                                        arrayList13.set(i8, TLdeserialize);
                                    }
                                }
                            }
                        }
                        sQLiteCursor4.dispose();
                    } catch (Throwable th7) {
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                        throw th7;
                    }
                } catch (Exception e6) {
                    pj4.g(e6, true);
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                }
                cm.f3(new s34(rncVar, arrayList13, (byte) 11));
                return;
            case 22:
                ti4 ti4Var = (ti4) this.b;
                int[] iArr = (int[]) this.c;
                ki4 ki4Var = (ki4) this.d;
                ti4Var.l = null;
                ti4Var.k = true;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    ki4Var.run();
                    return;
                }
                return;
            case 23:
                ui4 ui4Var = (ui4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (ui4Var.Y != 3 || ui4Var.z) {
                    fileArr[0] = ui4Var.J0;
                } else {
                    fileArr[0] = ui4Var.L0;
                }
                countDownLatch.countDown();
                return;
            case 24:
                kj4 kj4Var = (kj4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj4 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = xk4.L;
                } else {
                    Integer num = (Integer) xk4.M.get(Long.valueOf(document.id));
                    if (num != null) {
                        b2 = num.intValue();
                    }
                }
                kj4Var.a0(document, null, null, null, null, obj4, null, 0L, b2, kj4.Q, 0L, false, 0);
                return;
            case 25:
                kj4 kj4Var2 = (kj4) this.b;
                mj4 mj4Var = (mj4) this.c;
                ui4 ui4Var2 = (ui4) this.d;
                if (((ArrayList) mj4Var.d).remove(ui4Var2)) {
                    kj4Var2.w.remove(ui4Var2.r);
                    mj4Var.b(ui4Var2.j);
                    return;
                }
                return;
            case 26:
                xj4 xj4Var = (xj4) this.b;
                File file = (File) this.c;
                wj4 wj4Var = (wj4) this.d;
                xj4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = xj4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, wj4Var.a);
                        sQLitePreparedStatement.bindInteger(3, wj4Var.b);
                        sQLitePreparedStatement.bindInteger(4, wj4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th8) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th8;
                    }
                } catch (Exception e7) {
                    pj4.g(e7, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 27:
                bn4 bn4Var = (bn4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                bn4Var.getClass();
                bn4.F0(tL_error2, bn4Var, d51.b0(bn4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ep7.e1().edit().putBoolean("n_0", true).apply();
                    bn4Var.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    zl4 zl4Var = new zl4(bn4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    zl4Var.y = new dm4(bn4Var, b2);
                    zl4Var.x = new dm4(bn4Var, b);
                    bn4Var.presentFragment(zl4Var);
                    cm.g3(new hm4(bn4Var, tL_chatlists_exportedChatlistInvite, b2), 200L);
                    return;
                }
                return;
            case 28:
                pm4 pm4Var = (pm4) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                e eVar2 = pm4Var.q1;
                bn4.F0(tL_error3, eVar2, new d51(pm4Var.U1, null));
                if (tLObject3 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ep7.e1().edit().putBoolean("n_0", true).apply();
                    pm4Var.dismiss();
                    eVar2.getMessagesController().k3(true, null);
                    eVar2.presentFragment(new zl4(pm4Var.S1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject3).invite));
                    return;
                }
                return;
            default:
                vm4 vm4Var = (vm4) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                um4 um4Var = (um4) this.d;
                if (tL_error4 != null) {
                    d51.b0(vm4Var.a).t(on6.M0(2131743401, null), null).j();
                    cm.r(um4Var);
                    return;
                }
                return;
        }
    }
}

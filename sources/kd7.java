// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kd7(wu1 wu1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = wu1Var;
        this.d = arrayList;
        this.b = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b2, code lost:
    
        if (r1 == null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        x51 x51Var = (x51) this.c;
        wi7 wi7Var = (wi7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = wi7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
                while (sQLiteCursor.next()) {
                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                    arrayList.add(lnb.a(byteBufferValue, byteBufferValue.readInt32(false), false));
                }
                sQLiteCursor.dispose();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    lnb lnbVar = (lnb) arrayList.get(i);
                    if (!lnbVar.entities.isEmpty()) {
                        for (int i2 = 0; i2 < lnbVar.entities.size(); i2++) {
                            fec fecVar = lnbVar.entities.get(i2);
                            if (fecVar instanceof wec) {
                                arrayList4.add(Long.valueOf(((wec) fecVar).user_id));
                            } else if (fecVar instanceof gec) {
                                arrayList4.add(Long.valueOf(((gec) fecVar).user_id.user_id));
                            }
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    wi7Var.o0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    wi7Var.T(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            sQLiteCursor.dispose();
            pm.h3(new sd7((Object) x51Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        if (np3.b() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        boolean z = this.b;
        oh2 oh2Var = (oh2) this.c;
        Context context = (Context) this.d;
        boolean z2 = false;
        byte b = 1;
        if (z) {
            io3[] io3VarArr = DictationAsr.a;
            io3 io3Var = (io3) oh2Var.b;
            long currentTimeMillis = System.currentTimeMillis();
            SharedPreferences g1 = gg7.g1();
            StringBuilder sb = new StringBuilder("tinyasr_checked_");
            sb.append(io3Var.a);
            boolean z3 = currentTimeMillis - g1.getLong(sb.toString(), 0L) > 86400000;
            if (DictationAsr.N(io3Var)) {
                if (!io3Var.l) {
                    io3Var.l = true;
                    DictationAsr.e.execute(new do3(io3Var, b));
                }
                if (!z3) {
                    if (DictationAsr.X() && !new File(DictationAsr.D(), "tinypar.tpar").exists() && np3.b()) {
                        DictationAsr.H(false);
                    }
                }
                DictationAsr.F(io3Var, false);
            }
        }
        ExecutorService executorService = DictationLid.a;
        if (DictationAsr.R()) {
            io3[] k0 = DictationAsr.k0();
            int length = k0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                io3 io3Var2 = k0[i];
                if (DictationAsr.N(io3Var2) && DictationAsr.V(io3Var2)) {
                    z2 = true;
                    break;
                }
                i++;
            }
            DictationLid.a(context, z2, true);
        }
    }

    private final void c() {
        ea2 ea2Var = (ea2) this.c;
        iqb iqbVar = (iqb) this.d;
        wa2 wa2Var = (wa2) ((st) ea2Var.H).e;
        wa2Var.S = false;
        if (this.b || !iqbVar.join_request) {
            return;
        }
        iqbVar.join_request = false;
        wa2Var.T = true;
        wa2Var.getMessagesController().v5(iqbVar.id, 0L, false, false, false, new ua2(ea2Var, (byte) 1), new sa2(ea2Var, iqbVar, (byte) 4));
    }

    private final void d() {
        ((sn2) this.c).U0((yjf) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        uh2 uh2Var = (uh2) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        jl3 jl3Var = (jl3) uh2Var.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i >= size) {
                break;
            }
            qub qubVar = (qub) arrayList.get(i);
            if (qubVar != null) {
                jl3Var.getNotificationsController().W(qubVar.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        j31 j31Var = new j31(jl3Var.getParentActivity(), null);
        j31Var.b.setText(z ? rf6.G(i2, "NotificationsMutedHintChats", new Object[0]) : rf6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            j31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            j31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        c41.g(jl3Var, j31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        wi7 wi7Var = (wi7) this.c;
        yjf yjfVar = (yjf) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = wi7Var.b;
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (sQLiteDatabase == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            StringBuilder sb = new StringBuilder("SELECT id, data, type FROM story_drafts WHERE type = ");
            sb.append(this.b ? "2" : "0 OR type = 1");
            sb.append(" ORDER BY date DESC");
            sQLiteCursor = sQLiteDatabase.queryFinalized(sb.toString(), new Object[0]);
            while (sQLiteCursor.next()) {
                long longValue = sQLiteCursor.longValue(0);
                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(1);
                if (byteBufferValue != null) {
                    try {
                        zs3 zs3Var = new zs3(byteBufferValue);
                        zs3Var.a = longValue;
                        arrayList.add(zs3Var);
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        arrayList2.add(Long.valueOf(longValue));
                    }
                    byteBufferValue.reuse();
                }
            }
            sQLiteCursor.dispose();
            if (arrayList2.size() > 0) {
                for (int i = 0; i < arrayList2.size(); i++) {
                    sQLiteDatabase.executeFast("DELETE FROM story_drafts WHERE id = " + arrayList2.get(i)).stepThis().dispose();
                }
            }
            sQLiteCursor.dispose();
            pm.h3(new xs3(yjfVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        le4 le4Var = (le4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        eg4 eg4Var = !z ? (eg4) le4Var.h.get(str) : (eg4) le4Var.n.get(str);
        le4Var.y.remove(str);
        if (eg4Var != null) {
            le4Var.n.remove(str);
            le4Var.e.remove(eg4Var);
            le4Var.f.remove(eg4Var);
            if (eg4Var.m != 3) {
                eg4Var.m = (byte) 2;
                Utilities.d.b(new ag4(eg4Var, (byte) 1));
                String str2 = eg4Var.l;
                if (str2 == null) {
                    Set set = q80.a;
                } else {
                    q80.a.remove(str2);
                }
                eg4Var.o.i();
                eg4Var.b();
            }
        }
    }

    private final void h() {
        ((zg4) this.c).j0((sp4) this.d, !this.b);
    }

    private final void i() {
        ((vp4) this.c).V0((sp4) this.d, !this.b);
    }

    private final void j() {
        mw4 mw4Var = (mw4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = mw4Var.c;
        if (tLObject instanceof kld) {
            kld kldVar = (kld) tLObject;
            mw4Var.h = kldVar.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < kldVar.results.size(); i++) {
                pmb pmbVar = kldVar.results.get(i);
                TLRPC.Document document = pmbVar.document;
                if (document != null) {
                    arrayList.add(document);
                } else {
                    TLRPC.Photo photo = pmbVar.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (pmbVar.content != null) {
                        arrayList.add(pmbVar);
                    }
                }
            }
            mw4Var.d = false;
            mw4Var.F(false);
            mw4Var.f();
        }
    }

    private final void k() {
        q85 q85Var = (q85) this.c;
        g02 g02Var = (g02) this.d;
        boolean z = this.b;
        if (q85Var.b) {
            return;
        }
        try {
            if (g02Var.b != ((l85) g02Var.c).l()) {
                q85Var.c("STORAGE_CANCELED");
                return;
            }
            syh.b = q85Var;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.s().P()) {
                q85Var.c("AUTH_UNAVAILABLE");
                return;
            }
            q85Var.e = launchActivity;
            try {
                if (z) {
                    q85Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    q85Var.d();
                } else {
                    q85Var.b();
                }
            } catch (Exception e) {
                qe4.g(e, true);
                q85Var.a();
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
            q85Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        qe5 qe5Var = (qe5) this.c;
        qe5 qe5Var2 = (qe5) this.d;
        if (this.b) {
            qe5Var.y.removeView(qe5Var2);
        }
        qe5Var2.setVisibility(8);
        qe5Var.D0 = null;
    }

    private final void m() {
        sq5 sq5Var = (sq5) this.c;
        ImageReceiver imageReceiver = (ImageReceiver) this.d;
        int i = 0;
        while (true) {
            int i2 = 3;
            if (i >= 3) {
                return;
            }
            if (i > 0 && !this.b) {
                return;
            }
            if (i == 0) {
                i2 = 1;
            } else if (i == 1) {
                i2 = 0;
            }
            int z = imageReceiver.z(i2);
            if (z != 0) {
                if (i == 0) {
                    HashMap hashMap = sq5Var.l;
                    SparseArray sparseArray = sq5Var.m;
                    String str = (String) sparseArray.get(z);
                    if (str != null) {
                        qq5 qq5Var = (qq5) hashMap.get(str);
                        if (qq5Var != null) {
                            ArrayList arrayList = qq5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                qq5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(z);
                    }
                }
                gq5 gq5Var = (gq5) sq5Var.k.get(z);
                if (gq5Var != null) {
                    gq5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        bf bfVar = (bf) this.d;
        languageSelectActivity.getClass();
        bfVar.dismiss();
        if (this.b) {
            return;
        }
        pm.i3(new y26(languageSelectActivity, (byte) 2), 10L);
    }

    private final void o() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        e eVar = (e) this.d;
        String str = LaunchActivity.I1;
        launchActivity.v0(eVar, this.b, false);
    }

    private final void p() {
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        fj0 fj0Var = (fj0) this.d;
        String str = LaunchActivity.I1;
        ((ApplicationLoaderImpl) a.a).getClass();
        ij0 e = ij0.e();
        String str2 = e.a;
        fj0 fj0Var2 = (str2 == null || (i = e.b) == 0) ? null : new fj0(str2, i, e.c);
        if (fj0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (ij0.e().j) {
                return;
            }
            if (this.b || fj0Var == null || (oia.S(fj0Var2.b, fj0Var.b) && fj0Var2.a > fj0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new khf(launchActivity, fj0Var2).show();
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:128|129|(3:131|(2:134|132)|135)(1:137)|136)|125|126) */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0322, code lost:
    
        if (r12 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0324, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0327, code lost:
    
        r0 = new bm6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0331, code lost:
    
        if (r2 >= r1.m()) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0333, code lost:
    
        r4 = r1.j(r2);
        r6 = (java.util.ArrayList) r1.n(r2);
        r8 = r6.size();
        r10 = r3;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0343, code lost:
    
        if (r9 >= r8) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0345, code lost:
    
        r12 = r6.get(r9);
        r9 = r9 + 1;
        r12 = (fxb) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x034f, code lost:
    
        if (r13 == 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0351, code lost:
    
        r14 = r11.r0;
        r15 = r12.id;
        r14 = (bm6) r14.a;
        r3 = (android.util.SparseIntArray) r14.f(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0361, code lost:
    
        if (r3 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0368, code lost:
    
        if (r3.get(r13, -1) != r15) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x036a, code lost:
    
        r3.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0371, code lost:
    
        if (r3.size() != 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0373, code lost:
    
        r14.l(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0376, code lost:
    
        r3 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0378, code lost:
    
        if (r3 == 0) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x037a, code lost:
    
        r3 = r11.e0(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x037f, code lost:
    
        if (r3 == null) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0381, code lost:
    
        if (r10 != 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0383, code lost:
    
        r10 = zo6.s(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0388, code lost:
    
        r10.add(new z77(r11.currentAccount, r3, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0394, code lost:
    
        r2 = r2 + 1;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x039c, code lost:
    
        if (r0.i() != false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x039e, code lost:
    
        pm.h3(new ng7(r11, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03a7, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0310, code lost:
    
        if (r12 != null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0316, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0317, code lost:
    
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x05cf, code lost:
    
        if (gd2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x05e8, code lost:
    
        if (gd2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:262:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0519  */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        fac facVar;
        int i2;
        bnc bncVar;
        int i3;
        fac facVar2;
        bm6 bm6Var;
        Integer num;
        bm6 bm6Var2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        int i4;
        byte b = this.a;
        long j = 0;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        boolean z2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj2;
                gmd gmdVar = (gmd) obj;
                ConcurrentHashMap concurrentHashMap = gg7Var.V;
                ConcurrentHashMap concurrentHashMap2 = gg7Var.U;
                Integer num2 = 0;
                boolean z3 = this.b;
                if (!z3) {
                    gg7Var.o(gmdVar.dialogs);
                }
                bm6 bm6Var3 = new bm6();
                bm6 bm6Var4 = new bm6();
                bm6 bm6Var5 = new bm6(gmdVar.users.size());
                bm6 bm6Var6 = new bm6(gmdVar.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < gmdVar.users.size(); i5++) {
                    s8d s8dVar = gmdVar.users.get(i5);
                    bm6Var5.k(s8dVar.id, s8dVar);
                }
                for (int i6 = 0; i6 < gmdVar.chats.size(); i6++) {
                    iqb iqbVar = gmdVar.chats.get(i6);
                    bm6Var6.k(iqbVar.id, iqbVar);
                }
                ArrayList arrayList2 = new ArrayList();
                int i7 = 0;
                bm6 bm6Var7 = bm6Var5;
                bm6 bm6Var8 = bm6Var6;
                while (i7 < gmdVar.messages.size()) {
                    fac facVar3 = gmdVar.messages.get(i7);
                    long j2 = gg7Var.x2;
                    if ((j2 == 0 || j2 != facVar3.dialog_id) && (bncVar = facVar3.peer_id) != null) {
                        i3 = i7;
                        facVar2 = facVar3;
                        long j3 = bncVar.channel_id;
                        if (j3 != 0) {
                            iqb iqbVar2 = (iqb) bm6Var8.f(j3);
                            if (iqbVar2 != null) {
                                break;
                            }
                        } else {
                            long j4 = bncVar.chat_id;
                            if (j4 != 0) {
                                iqb iqbVar3 = (iqb) bm6Var8.f(j4);
                                if (iqbVar3 != null) {
                                    if (iqbVar3.migrated_to == null) {
                                        break;
                                    }
                                    bm6Var = bm6Var7;
                                    num = num2;
                                    bm6Var2 = bm6Var8;
                                }
                            }
                        }
                        i7 = i3 + 1;
                        bm6Var8 = bm6Var2;
                        num2 = num;
                        bm6Var7 = bm6Var;
                    } else {
                        i3 = i7;
                        facVar2 = facVar3;
                    }
                    bm6Var = bm6Var7;
                    bm6 bm6Var9 = bm6Var8;
                    z77 z77Var = new z77(gg7Var.currentAccount, facVar2, bm6Var, bm6Var9, false, false);
                    bm6Var2 = bm6Var9;
                    arrayList2.add(z77Var);
                    long E0 = z77.E0(z77Var.k);
                    ArrayList arrayList3 = (ArrayList) bm6Var4.f(E0);
                    if (arrayList3 == null) {
                        num = num2;
                        arrayList3 = new ArrayList(1);
                    } else {
                        num = num2;
                    }
                    arrayList3.add(z77Var);
                    bm6Var4.k(E0, arrayList3);
                    i7 = i3 + 1;
                    bm6Var8 = bm6Var2;
                    num2 = num;
                    bm6Var7 = bm6Var;
                }
                Integer num3 = num2;
                bm6 bm6Var10 = bm6Var8;
                gg7Var.getFileLoader().m(arrayList2);
                for (0; i < gmdVar.dialogs.size(); i + 1) {
                    qub qubVar = gmdVar.dialogs.get(i);
                    nth.w(qubVar);
                    long j5 = gg7Var.x2;
                    if (j5 == 0 || j5 != qubVar.id) {
                        if (nth.x(qubVar)) {
                            iqb iqbVar4 = (iqb) bm6Var10.f(-qubVar.id);
                            i = (iqbVar4 != null && gd2.r0(iqbVar4)) ? i + 1 : 0;
                        } else if (nth.y(qubVar.id)) {
                            iqb iqbVar5 = (iqb) bm6Var10.f(-qubVar.id);
                            if (iqbVar5 != null) {
                                if (iqbVar5.migrated_to == null) {
                                    if (gd2.r0(iqbVar5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (qubVar.last_message_date == 0 && (arrayList = (ArrayList) bm6Var4.f(qubVar.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            z77 z77Var2 = (z77) arrayList.get(i9);
                            if (z77Var2 != null && (facVar = z77Var2.k) != null && (i2 = facVar.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            qubVar.last_message_date = i8;
                        }
                    }
                    bm6Var3.k(qubVar.id, qubVar);
                    longSparseIntArray.put(qubVar.id, qubVar.unread_count);
                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(qubVar.id));
                    if (num4 == null) {
                        num4 = num3;
                    }
                    int i10 = qubVar.read_inbox_max_id;
                    int i11 = qubVar.top_message;
                    if (i10 > i11) {
                        qubVar.read_inbox_max_id = i11;
                    }
                    int intValue = num4.intValue();
                    int i12 = qubVar.top_message;
                    if (intValue > i12) {
                        num4 = Integer.valueOf(i12);
                    }
                    concurrentHashMap2.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(num4.intValue(), qubVar.read_inbox_max_id)));
                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(qubVar.id));
                    if (num5 == null) {
                        num5 = num3;
                    }
                    concurrentHashMap.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(num5.intValue(), qubVar.read_outbox_max_id)));
                }
                pm.h3(new oaa((byte) 11, (Object) gg7Var, (Object) gmdVar, (Object) bm6Var3, (Object) bm6Var4, (Object) longSparseIntArray, z3));
                return;
            case 1:
                wi7 wi7Var = (wi7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (n21.a) {
                        qe4.b(wi7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    wi7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    wi7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = wi7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                    try {
                        executeFast = wi7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                        try {
                            Iterator it = hashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                rv2 rv2Var = (rv2) ((Map.Entry) it.next()).getValue();
                                ArrayList arrayList4 = rv2Var.e;
                                ArrayList arrayList5 = rv2Var.g;
                                if (!arrayList4.isEmpty() && !arrayList5.isEmpty()) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, rv2Var.b);
                                    executeFast2.bindInteger(2, rv2Var.a);
                                    executeFast2.bindString(3, rv2Var.i);
                                    executeFast2.bindString(4, rv2Var.j);
                                    executeFast2.bindInteger(5, rv2Var.l);
                                    executeFast2.step();
                                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                                        executeFast.requery();
                                        executeFast.bindString(1, rv2Var.b);
                                        executeFast.bindString(2, (String) arrayList4.get(i13));
                                        executeFast.bindString(3, (String) arrayList5.get(i13));
                                        executeFast.bindInteger(4, ((Integer) rv2Var.h.get(i13)).intValue());
                                        executeFast.step();
                                    }
                                }
                            }
                            executeFast2.dispose();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast2;
                            sQLitePreparedStatement2 = executeFast;
                        } catch (Throwable th) {
                            th = th;
                            sQLitePreparedStatement = executeFast2;
                            sQLitePreparedStatement2 = executeFast;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLitePreparedStatement = executeFast2;
                        z = true;
                        sQLitePreparedStatement2 = null;
                        try {
                            wi7Var.p(e, z);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLitePreparedStatement2 != null) {
                                sQLitePreparedStatement2.dispose();
                            }
                            sQLiteDatabase2 = wi7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                            sQLiteDatabase2.commitTransaction();
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLitePreparedStatement2 != null) {
                                sQLitePreparedStatement2.dispose();
                            }
                            sQLiteDatabase = wi7Var.b;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.commitTransaction();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLitePreparedStatement = executeFast2;
                        sQLitePreparedStatement2 = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLitePreparedStatement2 != null) {
                        }
                        sQLiteDatabase = wi7Var.b;
                        if (sQLiteDatabase != null) {
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    sQLitePreparedStatement = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                }
                try {
                    executeFast.dispose();
                    wi7Var.b.commitTransaction();
                    if (z2) {
                        wi7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                        wi7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                        wi7Var.a.b(new wh7(wi7Var, false, false ? 1 : 0));
                    }
                    sQLiteDatabase2 = wi7Var.b;
                    if (sQLiteDatabase2 == null) {
                        return;
                    }
                } catch (Exception e4) {
                    e = e4;
                    sQLitePreparedStatement2 = executeFast;
                    sQLitePreparedStatement = null;
                    z = true;
                    wi7Var.p(e, z);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase2 = wi7Var.b;
                    if (sQLiteDatabase2 == null) {
                    }
                    sQLiteDatabase2.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement2 = executeFast;
                    sQLitePreparedStatement = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase = wi7Var.b;
                    if (sQLiteDatabase != null) {
                    }
                    throw th;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                wi7 wi7Var2 = (wi7) obj2;
                bm6 bm6Var11 = (bm6) obj;
                bm6 bm6Var12 = new bm6();
                if (z2) {
                    try {
                        wi7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        wi7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = wi7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < bm6Var11.m()) {
                    try {
                        try {
                            long j6 = bm6Var11.j(i14);
                            ArrayList arrayList6 = (ArrayList) bm6Var11.n(i14);
                            if (arrayList6 != null) {
                                bm6Var12.k(j6, wi7Var2.a0(arrayList6, j6));
                                for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                                    sQLitePreparedStatement4.requery();
                                    sQLitePreparedStatement4.bindLong(1, j6);
                                    sQLitePreparedStatement4.bindInteger(2, ((Integer) arrayList6.get(i15)).intValue());
                                    sQLitePreparedStatement4.step();
                                }
                            }
                            i14++;
                            sQLitePreparedStatement5 = null;
                        } catch (Exception e6) {
                            e = e6;
                            sQLitePreparedStatement3 = null;
                            wi7Var2.p(e, true);
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        sQLitePreparedStatement5 = sQLitePreparedStatement4;
                        if (sQLitePreparedStatement5 != null) {
                            sQLitePreparedStatement5.dispose();
                        }
                        throw th;
                    }
                }
                int i16 = 0;
                while (i16 < bm6Var11.m()) {
                    long j7 = bm6Var11.j(i16);
                    ArrayList arrayList7 = (ArrayList) bm6Var11.n(i16);
                    cw6 mediaDataController = wi7Var2.getMediaDataController();
                    vi7 a = vi7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        pm.h3(new dk6(mediaDataController, sQLitePreparedStatement3, a, (byte) 10));
                        String join = TextUtils.join(",", arrayList7);
                        SQLiteDatabase sQLiteDatabase3 = wi7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        wi7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e7) {
                        e = e7;
                        wi7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z2) {
                    wi7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                ib ibVar = (ib) obj2;
                String str = (String) obj;
                za zaVar = ibVar.x;
                ArrayList arrayList8 = ibVar.y;
                arrayList8.clear();
                c0a.a().getClass();
                ArrayList arrayList9 = new ArrayList();
                try {
                    JSONArray jSONArray = l8i.b(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList9.add(jSONArray.getString(i17));
                    }
                } catch (Exception e8) {
                    qe4.g(e8, false);
                    try {
                        JSONArray jSONArray2 = l8i.c(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList9.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e9) {
                        qe4.g(e9, false);
                        try {
                            JSONArray b2 = l8i.b(str);
                            for (int i19 = 0; i19 < b2.length(); i19++) {
                                String string = b2.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList9.add(string);
                                }
                            }
                        } catch (Exception e10) {
                            qe4.g(e10, false);
                        }
                    }
                }
                arrayList8.addAll(arrayList9);
                zaVar.j3.O(true);
                if (z2 != (!arrayList8.isEmpty())) {
                    zaVar.i3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                bf bfVar = (bf) obj2;
                View view = (View) obj;
                if (view instanceof yte) {
                    yte yteVar = (yte) view;
                    if (yteVar.a) {
                        yteVar.a = false;
                        yteVar.invalidate();
                    }
                }
                if (z2) {
                    bfVar.dismiss();
                    return;
                }
                return;
            case 5:
                int i20 = AnimatedPhoneNumberEditText.f2;
                ((AnimatedPhoneNumberEditText) obj2).C((String) obj, z2);
                return;
            case 6:
                a();
                return;
            case 7:
                ((CameraController) obj2).lambda$initCamera$4(z2, (Runnable) obj);
                return;
            case 8:
                ((wu1) obj2).qb(z2 ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((wu1) obj2).ud((z77) obj, z2);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                wu1 wu1Var = ((iu1) obj2).a;
                wu1Var.Kc.b();
                if (!(tLObject instanceof dpd)) {
                    j41.b0(wu1Var).Q(R.raw.error, 36, rf6.M0(z2 ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) wu1Var).currentAccount;
                dpd dpdVar = (dpd) tLObject;
                cw6.e0(i4).N1(dpdVar, false);
                if (wu1Var.getParentActivity() == null || wu1Var.getParentActivity() == null) {
                    return;
                }
                a7c a7cVar = new a7c();
                rzc rzcVar = dpdVar.set;
                a7cVar.access_hash = rzcVar.access_hash;
                a7cVar.id = rzcVar.id;
                if (!z2) {
                    l7b l7bVar = new l7b(wu1Var.getParentActivity(), wu1Var, a7cVar, null, wu1Var.e0, wu1Var.Na);
                    boolean g8 = wu1Var.g8();
                    l7bVar.j0 = g8;
                    l7bVar.h = g8;
                    wu1Var.showDialog(l7bVar);
                    return;
                }
                ArrayList arrayList10 = new ArrayList(1);
                arrayList10.add(a7cVar);
                l04 l04Var = new l04(wu1Var, wu1Var.getParentActivity(), wu1Var.Na, arrayList10);
                boolean g82 = wu1Var.g8();
                l04Var.j0 = g82;
                l04Var.h = g82;
                wu1Var.showDialog(l04Var);
                return;
            case 11:
                b();
                return;
            case 12:
                ((s12) obj2).d0((EditTextBoldCursor) obj, z2, 10);
                return;
            case 13:
                ((rjf) obj2).a((Bitmap) obj, Boolean.valueOf(z2));
                return;
            case 14:
                qf1 qf1Var = (qf1) obj2;
                fa2 fa2Var = (fa2) qf1Var.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fa2Var.r2, fa2Var.getContext());
                String M0 = rf6.M0(2131743085, null);
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = M0;
                bfVar2.X = rf6.M0(2131743086, null);
                alertDialog$Builder.j(rf6.M0(2131747363, null), new li((Object) qf1Var, obj, z2, (byte) 6));
                alertDialog$Builder.o();
                return;
            case 15:
                c();
                return;
            case 16:
                d();
                return;
            case 17:
                e();
                return;
            case 18:
                f();
                return;
            case 19:
                g();
                return;
            case 20:
                h();
                return;
            case 21:
                i();
                return;
            case 22:
                j();
                return;
            case 23:
                k();
                return;
            case 24:
                l();
                return;
            case 25:
                m();
                return;
            case 26:
                n();
                return;
            case 27:
                o();
                return;
            case 28:
                p();
                return;
            default:
                jq6 jq6Var = (jq6) obj2;
                jq6Var.getMessagesController().S1().r0(jq6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ kd7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ kd7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ kd7(boolean z, oh2 oh2Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = oh2Var;
        this.d = context;
    }
}

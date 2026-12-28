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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eg7(yv1 yv1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = yv1Var;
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
        i61 i61Var = (i61) this.c;
        xl7 xl7Var = (xl7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = xl7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
                while (sQLiteCursor.next()) {
                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                    arrayList.add(wrb.a(byteBufferValue, byteBufferValue.readInt32(false), false));
                }
                sQLiteCursor.dispose();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    wrb wrbVar = (wrb) arrayList.get(i);
                    if (!wrbVar.entities.isEmpty()) {
                        for (int i2 = 0; i2 < wrbVar.entities.size(); i2++) {
                            TLRPC.MessageEntity messageEntity = wrbVar.entities.get(i2);
                            if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                                arrayList4.add(Long.valueOf(((TLRPC.TL_messageEntityMentionName) messageEntity).user_id));
                            } else if (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                arrayList4.add(Long.valueOf(((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id));
                            }
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    xl7Var.n0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    xl7Var.S(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            sQLiteCursor.dispose();
            nm.h3(new gh7((Object) i61Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        if (cr3.b() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        boolean z = this.b;
        bl2 bl2Var = (bl2) this.c;
        Context context = (Context) this.d;
        boolean z2 = false;
        byte b = 1;
        if (z) {
            xp3[] xp3VarArr = DictationAsr.a;
            xp3 xp3Var = (xp3) bl2Var.b;
            long currentTimeMillis = System.currentTimeMillis();
            SharedPreferences g1 = gj7.g1();
            StringBuilder sb = new StringBuilder("tinyasr_checked_");
            sb.append(xp3Var.a);
            boolean z3 = currentTimeMillis - g1.getLong(sb.toString(), 0L) > 86400000;
            if (DictationAsr.N(xp3Var)) {
                if (!xp3Var.l) {
                    xp3Var.l = true;
                    DictationAsr.e.execute(new sp3(xp3Var, b));
                }
                if (!z3) {
                    if (DictationAsr.X() && !new File(DictationAsr.D(), "tinypar.tpar").exists() && cr3.b()) {
                        DictationAsr.H(false);
                    }
                }
                DictationAsr.F(xp3Var, false);
            }
        }
        ExecutorService executorService = DictationLid.a;
        if (DictationAsr.R()) {
            xp3[] k0 = DictationAsr.k0();
            int length = k0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                xp3 xp3Var2 = k0[i];
                if (DictationAsr.N(xp3Var2) && DictationAsr.V(xp3Var2)) {
                    z2 = true;
                    break;
                }
                i++;
            }
            DictationLid.a(context, z2, true);
        }
    }

    private final void c() {
        kb2 kb2Var = (kb2) this.c;
        tub tubVar = (tub) this.d;
        dc2 dc2Var = (dc2) ((m82) kb2Var.H).e;
        dc2Var.S = false;
        if (this.b || !tubVar.join_request) {
            return;
        }
        tubVar.join_request = false;
        dc2Var.T = true;
        dc2Var.getMessagesController().x5(tubVar.id, 0L, false, false, false, new bc2(kb2Var, (byte) 1), new zb2(kb2Var, tubVar, (byte) 4));
    }

    private final void d() {
        ((fp2) this.c).U0((d8f) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        qm3 qm3Var = (qm3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        zm3 zm3Var = qm3Var.b;
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i >= size) {
                break;
            }
            yxb yxbVar = (yxb) arrayList.get(i);
            if (yxbVar != null) {
                zm3Var.getNotificationsController().T(yxbVar.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        u31 u31Var = new u31(zm3Var.getParentActivity(), null);
        u31Var.b.setText(z ? ki6.G(i2, "NotificationsMutedHintChats", new Object[0]) : ki6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            u31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            u31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        n41.g(zm3Var, u31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        xl7 xl7Var = (xl7) this.c;
        d8f d8fVar = (d8f) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = xl7Var.b;
            } catch (Exception e) {
                tg4.g(e, true);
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
                        ou3 ou3Var = new ou3(byteBufferValue);
                        ou3Var.a = longValue;
                        arrayList.add(ou3Var);
                    } catch (Exception e2) {
                        tg4.g(e2, true);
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
            nm.h3(new mu3(d8fVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        og4 og4Var = (og4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        hi4 hi4Var = !z ? (hi4) og4Var.h.get(str) : (hi4) og4Var.n.get(str);
        og4Var.y.remove(str);
        if (hi4Var != null) {
            og4Var.n.remove(str);
            og4Var.e.remove(hi4Var);
            og4Var.f.remove(hi4Var);
            if (hi4Var.m != 3) {
                hi4Var.m = (byte) 2;
                Utilities.d.b(new di4(hi4Var, (byte) 1));
                String str2 = hi4Var.l;
                if (str2 == null) {
                    Set set = v80.a;
                } else {
                    v80.a.remove(str2);
                }
                hi4Var.o.j();
                hi4Var.b();
            }
        }
    }

    private final void h() {
        ((ej4) this.c).k0((fs4) this.d, !this.b);
    }

    private final void i() {
        ((is4) this.c).V0((fs4) this.d, !this.b);
    }

    private final void j() {
        bz4 bz4Var = (bz4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = bz4Var.c;
        if (tLObject instanceof kad) {
            kad kadVar = (kad) tLObject;
            bz4Var.h = kadVar.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < kadVar.results.size(); i++) {
                frb frbVar = kadVar.results.get(i);
                TLRPC.Document document = frbVar.document;
                if (document != null) {
                    arrayList.add(document);
                } else {
                    TLRPC.Photo photo = frbVar.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (frbVar.content != null) {
                        arrayList.add(frbVar);
                    }
                }
            }
            bz4Var.d = false;
            bz4Var.F(false);
            bz4Var.f();
        }
    }

    private final void k() {
        ib5 ib5Var = (ib5) this.c;
        j12 j12Var = (j12) this.d;
        boolean z = this.b;
        if (ib5Var.b) {
            return;
        }
        try {
            if (j12Var.b != ((db5) j12Var.c).l()) {
                ib5Var.c("STORAGE_CANCELED");
                return;
            }
            zmh.b = ib5Var;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.s().P()) {
                ib5Var.c("AUTH_UNAVAILABLE");
                return;
            }
            ib5Var.e = launchActivity;
            try {
                if (z) {
                    ib5Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    ib5Var.d();
                } else {
                    ib5Var.b();
                }
            } catch (Exception e) {
                tg4.g(e, true);
                ib5Var.a();
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
            ib5Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        lh5 lh5Var = (lh5) this.c;
        lh5 lh5Var2 = (lh5) this.d;
        if (this.b) {
            lh5Var.y.removeView(lh5Var2);
        }
        lh5Var2.setVisibility(8);
        lh5Var.D0 = null;
    }

    private final void m() {
        xt5 xt5Var = (xt5) this.c;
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
                    HashMap hashMap = xt5Var.l;
                    SparseArray sparseArray = xt5Var.m;
                    String str = (String) sparseArray.get(z);
                    if (str != null) {
                        vt5 vt5Var = (vt5) hashMap.get(str);
                        if (vt5Var != null) {
                            ArrayList arrayList = vt5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                vt5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(z);
                    }
                }
                lt5 lt5Var = (lt5) xt5Var.k.get(z);
                if (lt5Var != null) {
                    lt5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        ze zeVar = (ze) this.d;
        languageSelectActivity.getClass();
        zeVar.dismiss();
        if (this.b) {
            return;
        }
        nm.i3(new g66(languageSelectActivity, (byte) 2), 10L);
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
        lj0 lj0Var = (lj0) this.d;
        String str = LaunchActivity.I1;
        ((ApplicationLoaderImpl) a.a).getClass();
        oj0 e = oj0.e();
        String str2 = e.a;
        lj0 lj0Var2 = (str2 == null || (i = e.b) == 0) ? null : new lj0(str2, i, e.c);
        if (lj0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (oj0.e().j) {
                return;
            }
            if (this.b || lj0Var == null || (fna.S(lj0Var2.b, lj0Var.b) && lj0Var2.a > lj0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new o5f(launchActivity, lj0Var2).show();
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x031d, code lost:
    
        if (r11 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x031f, code lost:
    
        r11.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0322, code lost:
    
        r0 = new xo6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x032c, code lost:
    
        if (r2 >= r1.m()) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x032e, code lost:
    
        r4 = r1.j(r2);
        r7 = (java.util.ArrayList) r1.n(r2);
        r8 = r7.size();
        r11 = r3;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x033e, code lost:
    
        if (r9 >= r8) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0340, code lost:
    
        r12 = r7.get(r9);
        r9 = r9 + 1;
        r12 = (tzb) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x034a, code lost:
    
        if (r13 == 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x034c, code lost:
    
        r14 = r10.r0;
        r15 = r12.id;
        r14 = (xo6) r14.b;
        r3 = (android.util.SparseIntArray) r14.f(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x035c, code lost:
    
        if (r3 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0363, code lost:
    
        if (r3.get(r13, -1) != r15) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0365, code lost:
    
        r3.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x036c, code lost:
    
        if (r3.size() != 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x036e, code lost:
    
        r14.l(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0371, code lost:
    
        r3 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0373, code lost:
    
        if (r3 == 0) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0375, code lost:
    
        r3 = r10.d0(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x037a, code lost:
    
        if (r3 == null) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x037c, code lost:
    
        if (r11 != 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x037e, code lost:
    
        r11 = ss6.s(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0383, code lost:
    
        r11.add(new xa7(r10.currentAccount, r3, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x038f, code lost:
    
        r2 = r2 + 1;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0397, code lost:
    
        if (r0.i() != false) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0399, code lost:
    
        nm.h3(new oj7(r10, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03a2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x030b, code lost:
    
        if (r11 != null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x05be, code lost:
    
        if (pe2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x05d7, code lost:
    
        if (pe2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0508  */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v53 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        TLRPC.Message message;
        int i2;
        cic cicVar;
        int i3;
        TLRPC.Message message2;
        xo6 xo6Var;
        Integer num;
        xo6 xo6Var2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        int i4;
        byte b = this.a;
        long j = 0;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj2;
                fbd fbdVar = (fbd) obj;
                ConcurrentHashMap concurrentHashMap = gj7Var.V;
                ConcurrentHashMap concurrentHashMap2 = gj7Var.U;
                Integer num2 = 0;
                boolean z2 = this.b;
                if (!z2) {
                    gj7Var.o(fbdVar.dialogs);
                }
                xo6 xo6Var3 = new xo6();
                xo6 xo6Var4 = new xo6();
                xo6 xo6Var5 = new xo6(fbdVar.users.size());
                xo6 xo6Var6 = new xo6(fbdVar.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < fbdVar.users.size(); i5++) {
                    qzc qzcVar = fbdVar.users.get(i5);
                    xo6Var5.k(qzcVar.id, qzcVar);
                }
                for (int i6 = 0; i6 < fbdVar.chats.size(); i6++) {
                    tub tubVar = fbdVar.chats.get(i6);
                    xo6Var6.k(tubVar.id, tubVar);
                }
                ArrayList arrayList2 = new ArrayList();
                int i7 = 0;
                xo6 xo6Var7 = xo6Var5;
                xo6 xo6Var8 = xo6Var6;
                while (i7 < fbdVar.messages.size()) {
                    TLRPC.Message message3 = fbdVar.messages.get(i7);
                    long j2 = gj7Var.x2;
                    if ((j2 == 0 || j2 != message3.dialog_id) && (cicVar = message3.peer_id) != null) {
                        i3 = i7;
                        message2 = message3;
                        long j3 = cicVar.channel_id;
                        if (j3 != 0) {
                            tub tubVar2 = (tub) xo6Var8.f(j3);
                            if (tubVar2 != null) {
                                break;
                            }
                        } else {
                            long j4 = cicVar.chat_id;
                            if (j4 != 0) {
                                tub tubVar3 = (tub) xo6Var8.f(j4);
                                if (tubVar3 != null) {
                                    if (tubVar3.migrated_to == null) {
                                        break;
                                    }
                                    xo6Var = xo6Var7;
                                    num = num2;
                                    xo6Var2 = xo6Var8;
                                }
                            }
                        }
                        i7 = i3 + 1;
                        xo6Var8 = xo6Var2;
                        num2 = num;
                        xo6Var7 = xo6Var;
                    } else {
                        i3 = i7;
                        message2 = message3;
                    }
                    xo6Var = xo6Var7;
                    xo6 xo6Var9 = xo6Var8;
                    xa7 xa7Var = new xa7(gj7Var.currentAccount, message2, xo6Var, xo6Var9, false, false);
                    xo6Var2 = xo6Var9;
                    arrayList2.add(xa7Var);
                    long E0 = xa7.E0(xa7Var.k);
                    ArrayList arrayList3 = (ArrayList) xo6Var4.f(E0);
                    if (arrayList3 == null) {
                        num = num2;
                        arrayList3 = new ArrayList(1);
                    } else {
                        num = num2;
                    }
                    arrayList3.add(xa7Var);
                    xo6Var4.k(E0, arrayList3);
                    i7 = i3 + 1;
                    xo6Var8 = xo6Var2;
                    num2 = num;
                    xo6Var7 = xo6Var;
                }
                Integer num3 = num2;
                xo6 xo6Var10 = xo6Var8;
                gj7Var.getFileLoader().m(arrayList2);
                for (0; i < fbdVar.dialogs.size(); i + 1) {
                    yxb yxbVar = fbdVar.dialogs.get(i);
                    fj3.w(yxbVar);
                    long j5 = gj7Var.x2;
                    if (j5 == 0 || j5 != yxbVar.id) {
                        if (fj3.x(yxbVar)) {
                            tub tubVar4 = (tub) xo6Var10.f(-yxbVar.id);
                            i = (tubVar4 != null && pe2.r0(tubVar4)) ? i + 1 : 0;
                        } else if (fj3.y(yxbVar.id)) {
                            tub tubVar5 = (tub) xo6Var10.f(-yxbVar.id);
                            if (tubVar5 != null) {
                                if (tubVar5.migrated_to == null) {
                                    if (pe2.r0(tubVar5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (yxbVar.last_message_date == 0 && (arrayList = (ArrayList) xo6Var4.f(yxbVar.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            xa7 xa7Var2 = (xa7) arrayList.get(i9);
                            if (xa7Var2 != null && (message = xa7Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            yxbVar.last_message_date = i8;
                        }
                    }
                    xo6Var3.k(yxbVar.id, yxbVar);
                    longSparseIntArray.put(yxbVar.id, yxbVar.unread_count);
                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(yxbVar.id));
                    if (num4 == null) {
                        num4 = num3;
                    }
                    int i10 = yxbVar.read_inbox_max_id;
                    int i11 = yxbVar.top_message;
                    if (i10 > i11) {
                        yxbVar.read_inbox_max_id = i11;
                    }
                    int intValue = num4.intValue();
                    int i12 = yxbVar.top_message;
                    if (intValue > i12) {
                        num4 = Integer.valueOf(i12);
                    }
                    concurrentHashMap2.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(num4.intValue(), yxbVar.read_inbox_max_id)));
                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(yxbVar.id));
                    if (num5 == null) {
                        num5 = num3;
                    }
                    concurrentHashMap.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(num5.intValue(), yxbVar.read_outbox_max_id)));
                }
                nm.h3(new qea((byte) 11, (Object) gj7Var, (Object) fbdVar, (Object) xo6Var3, (Object) xo6Var4, (Object) longSparseIntArray, z2));
                return;
            case 1:
                xl7 xl7Var = (xl7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (y21.a) {
                        tg4.b(xl7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    xl7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    xl7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    xl7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = xl7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement = xl7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                        try {
                            Iterator it = hashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                ex2 ex2Var = (ex2) ((Map.Entry) it.next()).getValue();
                                ArrayList arrayList4 = ex2Var.e;
                                ArrayList arrayList5 = ex2Var.g;
                                if (!arrayList4.isEmpty() && !arrayList5.isEmpty()) {
                                    executeFast.requery();
                                    executeFast.bindString(1, ex2Var.b);
                                    executeFast.bindInteger(2, ex2Var.a);
                                    executeFast.bindString(3, ex2Var.i);
                                    executeFast.bindString(4, ex2Var.j);
                                    executeFast.bindInteger(5, ex2Var.l);
                                    executeFast.step();
                                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindString(1, ex2Var.b);
                                        sQLitePreparedStatement.bindString(2, (String) arrayList4.get(i13));
                                        sQLitePreparedStatement.bindString(3, (String) arrayList5.get(i13));
                                        sQLitePreparedStatement.bindInteger(4, ((Integer) ex2Var.h.get(i13)).intValue());
                                        sQLitePreparedStatement.step();
                                    }
                                }
                            }
                            executeFast.dispose();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement2 = executeFast;
                            try {
                                xl7Var.p(e, true);
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                sQLiteDatabase2 = xl7Var.b;
                                if (sQLiteDatabase2 == null) {
                                    return;
                                }
                                sQLiteDatabase2.commitTransaction();
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                sQLiteDatabase = xl7Var.b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.commitTransaction();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLitePreparedStatement2 = executeFast;
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = xl7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                        try {
                            sQLitePreparedStatement.dispose();
                            xl7Var.b.commitTransaction();
                            if (z) {
                                xl7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                xl7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                xl7Var.a.b(new tk7(xl7Var, false, false ? 1 : 0));
                            }
                            sQLiteDatabase2 = xl7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = null;
                            xl7Var.p(e, true);
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase2 = xl7Var.b;
                            if (sQLiteDatabase2 == null) {
                            }
                            sQLiteDatabase2.commitTransaction();
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLitePreparedStatement2 = null;
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = xl7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLitePreparedStatement2 = executeFast;
                        sQLitePreparedStatement = null;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLitePreparedStatement2 = executeFast;
                        sQLitePreparedStatement = null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    sQLitePreparedStatement = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = null;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                xl7 xl7Var2 = (xl7) obj2;
                xo6 xo6Var11 = (xo6) obj;
                xo6 xo6Var12 = new xo6();
                if (z) {
                    try {
                        xl7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        xl7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = xl7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < xo6Var11.m()) {
                    try {
                        try {
                            try {
                                long j6 = xo6Var11.j(i14);
                                ArrayList arrayList6 = (ArrayList) xo6Var11.n(i14);
                                if (arrayList6 != null) {
                                    xo6Var12.k(j6, xl7Var2.Z(arrayList6, j6));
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
                                xl7Var2.p(e, true);
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            sQLitePreparedStatement5 = sQLitePreparedStatement4;
                            if (sQLitePreparedStatement5 != null) {
                                sQLitePreparedStatement5.dispose();
                            }
                            throw th;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        sQLitePreparedStatement3 = sQLitePreparedStatement5;
                    }
                }
                int i16 = 0;
                while (i16 < xo6Var11.m()) {
                    long j7 = xo6Var11.j(i16);
                    ArrayList arrayList7 = (ArrayList) xo6Var11.n(i16);
                    sy6 mediaDataController = xl7Var2.getMediaDataController();
                    wl7 a = wl7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        nm.h3(new in6((Object) mediaDataController, (Object) sQLitePreparedStatement3, (Object) a, (byte) 11));
                        String join = TextUtils.join(",", arrayList7);
                        SQLiteDatabase sQLiteDatabase3 = xl7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        xl7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e8) {
                        e = e8;
                        xl7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z) {
                    xl7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                gb gbVar = (gb) obj2;
                String str = (String) obj;
                xa xaVar = gbVar.x;
                ArrayList arrayList8 = gbVar.y;
                arrayList8.clear();
                f4a.a().getClass();
                ArrayList arrayList9 = new ArrayList();
                try {
                    JSONArray jSONArray = twh.b(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList9.add(jSONArray.getString(i17));
                    }
                } catch (Exception e9) {
                    tg4.g(e9, false);
                    try {
                        JSONArray jSONArray2 = twh.c(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList9.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e10) {
                        tg4.g(e10, false);
                        try {
                            JSONArray b2 = twh.b(str);
                            for (int i19 = 0; i19 < b2.length(); i19++) {
                                String string = b2.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList9.add(string);
                                }
                            }
                        } catch (Exception e11) {
                            tg4.g(e11, false);
                        }
                    }
                }
                arrayList8.addAll(arrayList9);
                xaVar.j3.O(true);
                if (z != (!arrayList8.isEmpty())) {
                    xaVar.i3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                ze zeVar = (ze) obj2;
                View view = (View) obj;
                if (view instanceof yhe) {
                    yhe yheVar = (yhe) view;
                    if (yheVar.a) {
                        yheVar.a = false;
                        yheVar.invalidate();
                    }
                }
                if (z) {
                    zeVar.dismiss();
                    return;
                }
                return;
            case 5:
                int i20 = AnimatedPhoneNumberEditText.f2;
                ((AnimatedPhoneNumberEditText) obj2).C((String) obj, z);
                return;
            case 6:
                a();
                return;
            case 7:
                ((CameraController) obj2).lambda$initCamera$4(z, (Runnable) obj);
                return;
            case 8:
                ((yv1) obj2).qb(z ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((yv1) obj2).sd((xa7) obj, z);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                yv1 yv1Var = ((kv1) obj2).a;
                yv1Var.Kc.b();
                if (!(tLObject instanceof TLRPC.TL_messages_stickerSet)) {
                    u41.b0(yv1Var).Q(R.raw.error, 36, ki6.M0(z ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) yv1Var).currentAccount;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                sy6.e0(i4).N1(tL_messages_stickerSet, false);
                if (yv1Var.getParentActivity() == null || yv1Var.getParentActivity() == null) {
                    return;
                }
                f8c f8cVar = new f8c();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                f8cVar.access_hash = stickerSet.access_hash;
                f8cVar.id = stickerSet.id;
                if (!z) {
                    tcb tcbVar = new tcb(yv1Var.getParentActivity(), yv1Var, f8cVar, null, yv1Var.e0, yv1Var.Na);
                    boolean g8 = yv1Var.g8();
                    tcbVar.j0 = g8;
                    tcbVar.h = g8;
                    yv1Var.showDialog(tcbVar);
                    return;
                }
                ArrayList arrayList10 = new ArrayList(1);
                arrayList10.add(f8cVar);
                e24 e24Var = new e24(yv1Var, yv1Var.getParentActivity(), yv1Var.Na, arrayList10);
                boolean g82 = yv1Var.g8();
                e24Var.j0 = g82;
                e24Var.h = g82;
                yv1Var.showDialog(e24Var);
                return;
            case 11:
                b();
                return;
            case 12:
                ((v22) obj2).e0((EditTextBoldCursor) obj, z, 10);
                return;
            case 13:
                ((w7f) obj2).a((Bitmap) obj, Boolean.valueOf(z));
                return;
            case 14:
                lb2 lb2Var = (lb2) obj2;
                mb2 mb2Var = lb2Var.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mb2Var.r2, mb2Var.getContext());
                String M0 = ki6.M0(2131743121, null);
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = M0;
                zeVar2.X = ki6.M0(2131743122, null);
                alertDialog$Builder.j(ki6.M0(2131747396, null), new ii((Object) lb2Var, obj, z, (byte) 6));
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
                zs6 zs6Var = (zs6) obj2;
                zs6Var.getMessagesController().S1().r0(zs6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ eg7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ eg7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ eg7(boolean z, bl2 bl2Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = bl2Var;
        this.d = context;
    }
}

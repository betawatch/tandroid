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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lh7(yv1 yv1Var, ArrayList arrayList, int i) {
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
        j61 j61Var = (j61) this.c;
        cn7 cn7Var = (cn7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = cn7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
                while (sQLiteCursor.next()) {
                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                    arrayList.add(eub.a(byteBufferValue, byteBufferValue.readInt32(false), false));
                }
                sQLiteCursor.dispose();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    eub eubVar = (eub) arrayList.get(i);
                    if (!eubVar.entities.isEmpty()) {
                        for (int i2 = 0; i2 < eubVar.entities.size(); i2++) {
                            TLRPC.MessageEntity messageEntity = eubVar.entities.get(i2);
                            if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                                arrayList4.add(Long.valueOf(((TLRPC.TL_messageEntityMentionName) messageEntity).user_id));
                            } else if (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                arrayList4.add(Long.valueOf(((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id));
                            }
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    cn7Var.o0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    cn7Var.T(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
            sQLiteCursor.dispose();
            nm.h3(new li7((Object) j61Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        if (dr3.b() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        boolean z = this.b;
        cl2 cl2Var = (cl2) this.c;
        Context context = (Context) this.d;
        boolean z2 = false;
        byte b = 1;
        if (z) {
            yp3[] yp3VarArr = DictationAsr.a;
            yp3 yp3Var = (yp3) cl2Var.b;
            long currentTimeMillis = System.currentTimeMillis();
            SharedPreferences g1 = mk7.g1();
            StringBuilder sb = new StringBuilder("tinyasr_checked_");
            sb.append(yp3Var.a);
            boolean z3 = currentTimeMillis - g1.getLong(sb.toString(), 0L) > 86400000;
            if (DictationAsr.N(yp3Var)) {
                if (!yp3Var.l) {
                    yp3Var.l = true;
                    DictationAsr.e.execute(new tp3(yp3Var, b));
                }
                if (!z3) {
                    if (DictationAsr.X() && !new File(DictationAsr.D(), "tinypar.tpar").exists() && dr3.b()) {
                        DictationAsr.H(false);
                    }
                }
                DictationAsr.F(yp3Var, false);
            }
        }
        ExecutorService executorService = DictationLid.a;
        if (DictationAsr.R()) {
            yp3[] k0 = DictationAsr.k0();
            int length = k0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                yp3 yp3Var2 = k0[i];
                if (DictationAsr.N(yp3Var2) && DictationAsr.V(yp3Var2)) {
                    z2 = true;
                    break;
                }
                i++;
            }
            DictationLid.a(context, z2, true);
        }
    }

    private final void c() {
        lb2 lb2Var = (lb2) this.c;
        bxb bxbVar = (bxb) this.d;
        ec2 ec2Var = (ec2) ((n82) lb2Var.H).e;
        ec2Var.S = false;
        if (this.b || !bxbVar.join_request) {
            return;
        }
        bxbVar.join_request = false;
        ec2Var.T = true;
        ec2Var.getMessagesController().v5(bxbVar.id, 0L, false, false, false, new cc2(lb2Var, (byte) 1), new ac2(lb2Var, bxbVar, (byte) 4));
    }

    private final void d() {
        ((gp2) this.c).U0((ubf) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        rm3 rm3Var = (rm3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        an3 an3Var = rm3Var.b;
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i >= size) {
                break;
            }
            g0c g0cVar = (g0c) arrayList.get(i);
            if (g0cVar != null) {
                an3Var.getNotificationsController().T(g0cVar.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        v31 v31Var = new v31(an3Var.getParentActivity(), null);
        v31Var.b.setText(z ? fj6.G(i2, "NotificationsMutedHintChats", new Object[0]) : fj6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            v31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            v31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        o41.g(an3Var, v31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        cn7 cn7Var = (cn7) this.c;
        ubf ubfVar = (ubf) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = cn7Var.b;
            } catch (Exception e) {
                ug4.g(e, true);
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
                        pu3 pu3Var = new pu3(byteBufferValue);
                        pu3Var.a = longValue;
                        arrayList.add(pu3Var);
                    } catch (Exception e2) {
                        ug4.g(e2, true);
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
            nm.h3(new nu3(ubfVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        pg4 pg4Var = (pg4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        ii4 ii4Var = !z ? (ii4) pg4Var.h.get(str) : (ii4) pg4Var.n.get(str);
        pg4Var.y.remove(str);
        if (ii4Var != null) {
            pg4Var.n.remove(str);
            pg4Var.e.remove(ii4Var);
            pg4Var.f.remove(ii4Var);
            if (ii4Var.m != 3) {
                ii4Var.m = (byte) 2;
                Utilities.d.b(new ei4(ii4Var, (byte) 1));
                String str2 = ii4Var.l;
                if (str2 == null) {
                    Set set = v80.a;
                } else {
                    v80.a.remove(str2);
                }
                ii4Var.o.j();
                ii4Var.b();
            }
        }
    }

    private final void h() {
        ((fj4) this.c).k0((gs4) this.d, !this.b);
    }

    private final void i() {
        ((js4) this.c).V0((gs4) this.d, !this.b);
    }

    private final void j() {
        cz4 cz4Var = (cz4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = cz4Var.c;
        if (tLObject instanceof edd) {
            edd eddVar = (edd) tLObject;
            cz4Var.h = eddVar.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < eddVar.results.size(); i++) {
                ntb ntbVar = eddVar.results.get(i);
                TLRPC.Document document = ntbVar.document;
                if (document != null) {
                    arrayList.add(document);
                } else {
                    TLRPC.Photo photo = ntbVar.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (ntbVar.content != null) {
                        arrayList.add(ntbVar);
                    }
                }
            }
            cz4Var.d = false;
            cz4Var.F(false);
            cz4Var.f();
        }
    }

    private final void k() {
        kb5 kb5Var = (kb5) this.c;
        k12 k12Var = (k12) this.d;
        boolean z = this.b;
        if (kb5Var.b) {
            return;
        }
        try {
            if (k12Var.b != ((fb5) k12Var.c).l()) {
                kb5Var.c("STORAGE_CANCELED");
                return;
            }
            oqh.b = kb5Var;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.s().P()) {
                kb5Var.c("AUTH_UNAVAILABLE");
                return;
            }
            kb5Var.e = launchActivity;
            try {
                if (z) {
                    kb5Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    kb5Var.d();
                } else {
                    kb5Var.b();
                }
            } catch (Exception e) {
                ug4.g(e, true);
                kb5Var.a();
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
            kb5Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        nh5 nh5Var = (nh5) this.c;
        nh5 nh5Var2 = (nh5) this.d;
        if (this.b) {
            nh5Var.y.removeView(nh5Var2);
        }
        nh5Var2.setVisibility(8);
        nh5Var.D0 = null;
    }

    private final void m() {
        zt5 zt5Var = (zt5) this.c;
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
                    HashMap hashMap = zt5Var.l;
                    SparseArray sparseArray = zt5Var.m;
                    String str = (String) sparseArray.get(z);
                    if (str != null) {
                        xt5 xt5Var = (xt5) hashMap.get(str);
                        if (xt5Var != null) {
                            ArrayList arrayList = xt5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                xt5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(z);
                    }
                }
                nt5 nt5Var = (nt5) zt5Var.k.get(z);
                if (nt5Var != null) {
                    nt5Var.b(imageReceiver);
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
        nm.i3(new j66(languageSelectActivity, (byte) 2), 10L);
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
            if (this.b || lj0Var == null || (apa.S(lj0Var2.b, lj0Var.b) && lj0Var2.a > lj0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new g9f(launchActivity, lj0Var2).show();
                } catch (Exception e2) {
                    ug4.g(e2, true);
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
    
        r0 = new sp6();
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
        r12 = (k2c) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x034a, code lost:
    
        if (r13 == 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x034c, code lost:
    
        r14 = r10.r0;
        r15 = r12.id;
        r14 = (sp6) r14.b;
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
    
        r3 = r10.e0(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x037a, code lost:
    
        if (r3 == null) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x037c, code lost:
    
        if (r11 != 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x037e, code lost:
    
        r11 = zt6.s(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0383, code lost:
    
        r11.add(new dc7(r10.currentAccount, r3, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x038f, code lost:
    
        r2 = r2 + 1;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0397, code lost:
    
        if (r0.i() != false) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0399, code lost:
    
        nm.h3(new uk7(r10, r0, 1));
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
    
        if (qe2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x05d7, code lost:
    
        if (qe2.r0(r12) != false) goto L277;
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
        ukc ukcVar;
        int i3;
        TLRPC.Message message2;
        sp6 sp6Var;
        Integer num;
        sp6 sp6Var2;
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
                mk7 mk7Var = (mk7) obj2;
                zdd zddVar = (zdd) obj;
                ConcurrentHashMap concurrentHashMap = mk7Var.V;
                ConcurrentHashMap concurrentHashMap2 = mk7Var.U;
                Integer num2 = 0;
                boolean z2 = this.b;
                if (!z2) {
                    mk7Var.o(zddVar.dialogs);
                }
                sp6 sp6Var3 = new sp6();
                sp6 sp6Var4 = new sp6();
                sp6 sp6Var5 = new sp6(zddVar.users.size());
                sp6 sp6Var6 = new sp6(zddVar.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < zddVar.users.size(); i5++) {
                    k2d k2dVar = zddVar.users.get(i5);
                    sp6Var5.k(k2dVar.id, k2dVar);
                }
                for (int i6 = 0; i6 < zddVar.chats.size(); i6++) {
                    bxb bxbVar = zddVar.chats.get(i6);
                    sp6Var6.k(bxbVar.id, bxbVar);
                }
                ArrayList arrayList2 = new ArrayList();
                int i7 = 0;
                sp6 sp6Var7 = sp6Var5;
                sp6 sp6Var8 = sp6Var6;
                while (i7 < zddVar.messages.size()) {
                    TLRPC.Message message3 = zddVar.messages.get(i7);
                    long j2 = mk7Var.x2;
                    if ((j2 == 0 || j2 != message3.dialog_id) && (ukcVar = message3.peer_id) != null) {
                        i3 = i7;
                        message2 = message3;
                        long j3 = ukcVar.channel_id;
                        if (j3 != 0) {
                            bxb bxbVar2 = (bxb) sp6Var8.f(j3);
                            if (bxbVar2 != null) {
                                break;
                            }
                        } else {
                            long j4 = ukcVar.chat_id;
                            if (j4 != 0) {
                                bxb bxbVar3 = (bxb) sp6Var8.f(j4);
                                if (bxbVar3 != null) {
                                    if (bxbVar3.migrated_to == null) {
                                        break;
                                    }
                                    sp6Var = sp6Var7;
                                    num = num2;
                                    sp6Var2 = sp6Var8;
                                }
                            }
                        }
                        i7 = i3 + 1;
                        sp6Var8 = sp6Var2;
                        num2 = num;
                        sp6Var7 = sp6Var;
                    } else {
                        i3 = i7;
                        message2 = message3;
                    }
                    sp6Var = sp6Var7;
                    sp6 sp6Var9 = sp6Var8;
                    dc7 dc7Var = new dc7(mk7Var.currentAccount, message2, sp6Var, sp6Var9, false, false);
                    sp6Var2 = sp6Var9;
                    arrayList2.add(dc7Var);
                    long E0 = dc7.E0(dc7Var.k);
                    ArrayList arrayList3 = (ArrayList) sp6Var4.f(E0);
                    if (arrayList3 == null) {
                        num = num2;
                        arrayList3 = new ArrayList(1);
                    } else {
                        num = num2;
                    }
                    arrayList3.add(dc7Var);
                    sp6Var4.k(E0, arrayList3);
                    i7 = i3 + 1;
                    sp6Var8 = sp6Var2;
                    num2 = num;
                    sp6Var7 = sp6Var;
                }
                Integer num3 = num2;
                sp6 sp6Var10 = sp6Var8;
                mk7Var.getFileLoader().m(arrayList2);
                for (0; i < zddVar.dialogs.size(); i + 1) {
                    g0c g0cVar = zddVar.dialogs.get(i);
                    gj3.w(g0cVar);
                    long j5 = mk7Var.x2;
                    if (j5 == 0 || j5 != g0cVar.id) {
                        if (gj3.x(g0cVar)) {
                            bxb bxbVar4 = (bxb) sp6Var10.f(-g0cVar.id);
                            i = (bxbVar4 != null && qe2.r0(bxbVar4)) ? i + 1 : 0;
                        } else if (gj3.y(g0cVar.id)) {
                            bxb bxbVar5 = (bxb) sp6Var10.f(-g0cVar.id);
                            if (bxbVar5 != null) {
                                if (bxbVar5.migrated_to == null) {
                                    if (qe2.r0(bxbVar5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (g0cVar.last_message_date == 0 && (arrayList = (ArrayList) sp6Var4.f(g0cVar.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            dc7 dc7Var2 = (dc7) arrayList.get(i9);
                            if (dc7Var2 != null && (message = dc7Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            g0cVar.last_message_date = i8;
                        }
                    }
                    sp6Var3.k(g0cVar.id, g0cVar);
                    longSparseIntArray.put(g0cVar.id, g0cVar.unread_count);
                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(g0cVar.id));
                    if (num4 == null) {
                        num4 = num3;
                    }
                    int i10 = g0cVar.read_inbox_max_id;
                    int i11 = g0cVar.top_message;
                    if (i10 > i11) {
                        g0cVar.read_inbox_max_id = i11;
                    }
                    int intValue = num4.intValue();
                    int i12 = g0cVar.top_message;
                    if (intValue > i12) {
                        num4 = Integer.valueOf(i12);
                    }
                    concurrentHashMap2.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(num4.intValue(), g0cVar.read_inbox_max_id)));
                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(g0cVar.id));
                    if (num5 == null) {
                        num5 = num3;
                    }
                    concurrentHashMap.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(num5.intValue(), g0cVar.read_outbox_max_id)));
                }
                nm.h3(new jga((byte) 11, (Object) mk7Var, (Object) zddVar, (Object) sp6Var3, (Object) sp6Var4, (Object) longSparseIntArray, z2));
                return;
            case 1:
                cn7 cn7Var = (cn7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (z21.a) {
                        ug4.b(cn7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    cn7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    cn7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    cn7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = cn7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement = cn7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                        try {
                            Iterator it = hashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                gx2 gx2Var = (gx2) ((Map.Entry) it.next()).getValue();
                                ArrayList arrayList4 = gx2Var.e;
                                ArrayList arrayList5 = gx2Var.g;
                                if (!arrayList4.isEmpty() && !arrayList5.isEmpty()) {
                                    executeFast.requery();
                                    executeFast.bindString(1, gx2Var.b);
                                    executeFast.bindInteger(2, gx2Var.a);
                                    executeFast.bindString(3, gx2Var.i);
                                    executeFast.bindString(4, gx2Var.j);
                                    executeFast.bindInteger(5, gx2Var.l);
                                    executeFast.step();
                                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindString(1, gx2Var.b);
                                        sQLitePreparedStatement.bindString(2, (String) arrayList4.get(i13));
                                        sQLitePreparedStatement.bindString(3, (String) arrayList5.get(i13));
                                        sQLitePreparedStatement.bindInteger(4, ((Integer) gx2Var.h.get(i13)).intValue());
                                        sQLitePreparedStatement.step();
                                    }
                                }
                            }
                            executeFast.dispose();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement2 = executeFast;
                            try {
                                cn7Var.p(e, true);
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                sQLiteDatabase2 = cn7Var.b;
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
                                sQLiteDatabase = cn7Var.b;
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
                            sQLiteDatabase = cn7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                        try {
                            sQLitePreparedStatement.dispose();
                            cn7Var.b.commitTransaction();
                            if (z) {
                                cn7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                cn7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                cn7Var.a.b(new zl7(cn7Var, false, false ? 1 : 0));
                            }
                            sQLiteDatabase2 = cn7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = null;
                            cn7Var.p(e, true);
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase2 = cn7Var.b;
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
                            sQLiteDatabase = cn7Var.b;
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
                cn7 cn7Var2 = (cn7) obj2;
                sp6 sp6Var11 = (sp6) obj;
                sp6 sp6Var12 = new sp6();
                if (z) {
                    try {
                        cn7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        cn7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = cn7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < sp6Var11.m()) {
                    try {
                        try {
                            try {
                                long j6 = sp6Var11.j(i14);
                                ArrayList arrayList6 = (ArrayList) sp6Var11.n(i14);
                                if (arrayList6 != null) {
                                    sp6Var12.k(j6, cn7Var2.a0(arrayList6, j6));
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
                                cn7Var2.p(e, true);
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
                while (i16 < sp6Var11.m()) {
                    long j7 = sp6Var11.j(i16);
                    ArrayList arrayList7 = (ArrayList) sp6Var11.n(i16);
                    zz6 mediaDataController = cn7Var2.getMediaDataController();
                    bn7 a = bn7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        nm.h3(new un6(mediaDataController, sQLitePreparedStatement3, a, (byte) 12));
                        String join = TextUtils.join(",", arrayList7);
                        SQLiteDatabase sQLiteDatabase3 = cn7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        cn7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e8) {
                        e = e8;
                        cn7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z) {
                    cn7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                gb gbVar = (gb) obj2;
                String str = (String) obj;
                xa xaVar = gbVar.x;
                ArrayList arrayList8 = gbVar.y;
                arrayList8.clear();
                a6a.a().getClass();
                ArrayList arrayList9 = new ArrayList();
                try {
                    JSONArray jSONArray = j0i.b(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList9.add(jSONArray.getString(i17));
                    }
                } catch (Exception e9) {
                    ug4.g(e9, false);
                    try {
                        JSONArray jSONArray2 = j0i.c(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList9.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e10) {
                        ug4.g(e10, false);
                        try {
                            JSONArray b2 = j0i.b(str);
                            for (int i19 = 0; i19 < b2.length(); i19++) {
                                String string = b2.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList9.add(string);
                                }
                            }
                        } catch (Exception e11) {
                            ug4.g(e11, false);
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
                if (view instanceof wke) {
                    wke wkeVar = (wke) view;
                    if (wkeVar.a) {
                        wkeVar.a = false;
                        wkeVar.invalidate();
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
                ((yv1) obj2).ud((dc7) obj, z);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                yv1 yv1Var = ((kv1) obj2).a;
                yv1Var.Kc.b();
                if (!(tLObject instanceof TLRPC.TL_messages_stickerSet)) {
                    v41.b0(yv1Var).Q(R.raw.error, 36, fj6.M0(z ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) yv1Var).currentAccount;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                zz6.e0(i4).N1(tL_messages_stickerSet, false);
                if (yv1Var.getParentActivity() == null || yv1Var.getParentActivity() == null) {
                    return;
                }
                wac wacVar = new wac();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                wacVar.access_hash = stickerSet.access_hash;
                wacVar.id = stickerSet.id;
                if (!z) {
                    meb mebVar = new meb(yv1Var.getParentActivity(), yv1Var, wacVar, null, yv1Var.e0, yv1Var.Na);
                    boolean g8 = yv1Var.g8();
                    mebVar.j0 = g8;
                    mebVar.h = g8;
                    yv1Var.showDialog(mebVar);
                    return;
                }
                ArrayList arrayList10 = new ArrayList(1);
                arrayList10.add(wacVar);
                f24 f24Var = new f24(yv1Var, yv1Var.getParentActivity(), yv1Var.Na, arrayList10);
                boolean g82 = yv1Var.g8();
                f24Var.j0 = g82;
                f24Var.h = g82;
                yv1Var.showDialog(f24Var);
                return;
            case 11:
                b();
                return;
            case 12:
                ((w22) obj2).e0((EditTextBoldCursor) obj, z, 10);
                return;
            case 13:
                ((nbf) obj2).a((Bitmap) obj, Boolean.valueOf(z));
                return;
            case 14:
                mb2 mb2Var = (mb2) obj2;
                nb2 nb2Var = mb2Var.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nb2Var.r2, nb2Var.getContext());
                String M0 = fj6.M0(2131743087, null);
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = M0;
                zeVar2.X = fj6.M0(2131743088, null);
                alertDialog$Builder.j(fj6.M0(2131747363, null), new ii((Object) mb2Var, obj, z, (byte) 6));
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
                gu6 gu6Var = (gu6) obj2;
                gu6Var.getMessagesController().S1().r0(gu6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ lh7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ lh7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ lh7(boolean z, cl2 cl2Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = cl2Var;
        this.d = context;
    }
}

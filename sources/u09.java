// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u09(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:268:0x0507, code lost:
    
        if (r3 != null) goto L232;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03b5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        RLottieNative rLottieNative;
        h09 h09Var;
        a9c a9cVar;
        byte b = 2;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r10 = false;
        r10 = false;
        r10 = false;
        boolean z = false;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                v09 v09Var = (v09) this.b;
                File file = (File) this.c;
                int i = v09Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                    if (rLottieNative != null) {
                        try {
                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                            Bitmap createBitmap = Bitmap.createBitmap(i, i, config);
                            rLottieNative.c(0, createBitmap, true);
                            Bitmap createBitmap2 = Bitmap.createBitmap(i, i, config);
                            Paint paint = new Paint(2);
                            paint.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            new Canvas(createBitmap2).drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                            createBitmap.recycle();
                            createBitmap2.setHasMipMap(true);
                            rLottieNative.d();
                            sQLitePreparedStatement = createBitmap2;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                xc4.g(th, true);
                                break;
                            } finally {
                                if (rLottieNative != null) {
                                    rLottieNative.d();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    rLottieNative = null;
                }
                pm.h3(new u09(v09Var, sQLitePreparedStatement, b2));
                return;
            case 1:
                v09 v09Var2 = (v09) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                v09Var2.h = true;
                if (v09Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        v09Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 2:
                a19 a19Var = (a19) this.b;
                u38 u38Var = (u38) this.c;
                if (a19Var.c0) {
                    return;
                }
                a19Var.e();
                a19Var.a.v((String) u38Var.b);
                return;
            case 3:
                ci6 ci6Var = (ci6) this.b;
                u38 u38Var2 = (u38) this.c;
                a19 a19Var2 = (a19) ci6Var.b;
                if (a19Var2.p0 || a19Var2.c0 || a19Var2.b0) {
                    return;
                }
                a19Var2.p0 = true;
                a19Var2.l0 = false;
                a19Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) u38Var2.c;
                r10 = pointFArr.length >= 3 ? (byte) 1 : (byte) 0;
                if (r10 != 0) {
                    a19Var2.q0 = pointFArr;
                    a19Var2.invalidate();
                }
                pm.i3(new u09(a19Var2, u38Var2, b), r10 != 0 ? 450L : 0L);
                return;
            case 4:
                ((h19) this.b).h0((AnimatorSet) this.c);
                return;
            case 5:
                h19 h19Var = (h19) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                File file2 = new File(pm.F0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        z = bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                bitmap2.recycle();
                if (z) {
                    pm.h3(new u09(h19Var, file2, (byte) 7));
                    return;
                }
                return;
            case 6:
                final h19 h19Var2 = (h19) this.b;
                a19 a19Var3 = (a19) this.c;
                if (a19.d(h19Var2.getParentActivity())) {
                    a19Var3.e();
                    vb vbVar = new vb((byte) 9);
                    xjf xjfVar = new xjf() { // from class: d19
                        @Override // xjf
                        public final void a(Object obj) {
                            byte b3 = r2;
                            h19 h19Var3 = h19Var2;
                            switch (b3) {
                                case 0:
                                    String str = (String) obj;
                                    if (h19Var3.getParentActivity() != null) {
                                        i4h.u(h19Var3.getParentActivity(), str);
                                        break;
                                    }
                                    break;
                                default:
                                    v19 v19Var = h19Var3.d;
                                    if (v19Var != null && !h19Var3.isFinished) {
                                        v19Var.d1(R.drawable.msg_download, md6.M0(2131746002, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ja8 ja8Var = new ja8(10, false, false, null);
                    ja8Var.M = (byte) 1;
                    ja8Var.N = false;
                    ja8Var.I = false;
                    ja8Var.b0 = new lu6(vbVar, h19Var2, xjfVar, false, (byte) 11);
                    h19Var2.presentFragment(ja8Var);
                    return;
                }
                return;
            case 7:
                final h19 h19Var3 = (h19) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = h19Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.b0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new xjf() { // from class: d19
                        @Override // xjf
                        public final void a(Object obj) {
                            byte b3 = b2;
                            h19 h19Var32 = h19Var3;
                            switch (b3) {
                                case 0:
                                    String str = (String) obj;
                                    if (h19Var32.getParentActivity() != null) {
                                        i4h.u(h19Var32.getParentActivity(), str);
                                        break;
                                    }
                                    break;
                                default:
                                    v19 v19Var = h19Var32.d;
                                    if (v19Var != null && !h19Var32.isFinished) {
                                        v19Var.d1(R.drawable.msg_download, md6.M0(2131746002, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 8:
                v19 v19Var = (v19) this.b;
                h09 h09Var2 = (h09) this.c;
                i09 i09Var = v19Var.w0;
                if (i09Var.q == 2 && i09Var.o < 1.0f) {
                    i09Var.m = h09Var2;
                    v19Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                v19Var.u2 = v19.j(v19Var.s2, 0.03f, 0.005f);
                v19Var.s2 = currentAnimationTimeMillis;
                h09 h09Var3 = i09Var.m;
                if (h09Var3 == null) {
                    i09Var.m = h09Var2;
                    i09Var.n = null;
                    i09Var.o = 1.0f;
                    return;
                }
                int i2 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (i09Var.o < 1.0f && (h09Var = i09Var.n) != null) {
                    h09Var3 = h09Var;
                }
                i09Var.n = h09Var3;
                i09Var.m = h09Var2;
                i09Var.o = 0.0f;
                i09Var.q = i2;
                i09Var.p = System.currentTimeMillis();
                boolean[] zArr = i09Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i3 = i09Var.n.e;
                    if (length >= i3 * i3) {
                        Arrays.fill(zArr, false);
                        i09Var.G = i2 == 1;
                        return;
                    }
                }
                int i4 = i09Var.n.e;
                i09Var.s = new boolean[i4 * i4];
                i09Var.G = i2 == 1;
                return;
            case 9:
                ((xjf) this.b).a((h09) this.c);
                return;
            case 10:
                hg7 hg7Var = (hg7) this.b;
                o29 o29Var = (o29) this.c;
                try {
                    try {
                        sQLitePreparedStatement = hg7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, o29Var.a);
                        sQLitePreparedStatement.bindString(2, o29Var.b);
                        sQLitePreparedStatement.bindInteger(3, o29Var.c);
                        sQLitePreparedStatement.bindInteger(4, o29Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } catch (Throwable th3) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th3;
                }
            case 11:
                p29 p29Var = (p29) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = p29Var.b;
                int i5 = p29Var.a;
                if (tLObject instanceof hod) {
                    hod hodVar = (hod) tLObject;
                    rd7.w1(i5).o4(hodVar.users, false);
                    rd7.w1(i5).h4(hodVar.chats, false);
                    hg7.c0(i5).s1(hodVar.users, hodVar.chats, true, true);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < hodVar.quick_replies.size(); i6++) {
                        ypc ypcVar = hodVar.quick_replies.get(i6);
                        o29 o29Var2 = new o29();
                        o29Var2.a = ypcVar.shortcut_id;
                        o29Var2.b = ypcVar.shortcut;
                        o29Var2.f = ypcVar.count;
                        o29Var2.d = ypcVar.top_message;
                        o29Var2.c = i6;
                        int i7 = 0;
                        while (true) {
                            if (i7 < hodVar.messages.size()) {
                                a9cVar = hodVar.messages.get(i7);
                                if (a9cVar.id != ypcVar.top_message) {
                                    i7++;
                                }
                            } else {
                                a9cVar = null;
                            }
                        }
                        if (a9cVar != null) {
                            n57 n57Var = new n57(i5, a9cVar, false, true);
                            o29Var2.e = n57Var;
                            n57Var.s0(false);
                            o29Var2.e.l(ypcVar.shortcut_id, ypcVar.shortcut);
                        }
                        arrayList2.add(o29Var2);
                    }
                    sQLitePreparedStatement = arrayList2;
                }
                p29Var.e = false;
                if (sQLitePreparedStatement != null) {
                    arrayList.clear();
                    arrayList.addAll(sQLitePreparedStatement);
                }
                p29Var.f = true;
                p29Var.l();
                jq7.f(i5).k(jq7.H1, new Object[0]);
                return;
            case 12:
                p29 p29Var2 = (p29) this.b;
                hg7 hg7Var2 = (hg7) this.c;
                ArrayList arrayList3 = p29Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = hg7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            o29 o29Var3 = (o29) arrayList3.get(i8);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindInteger(1, o29Var3.a);
                            sQLitePreparedStatement.bindString(2, o29Var3.b);
                            sQLitePreparedStatement.bindInteger(3, o29Var3.c);
                            sQLitePreparedStatement.bindInteger(4, o29Var3.f);
                            sQLitePreparedStatement.step();
                        }
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        xc4.g(e3, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } catch (Throwable th4) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th4;
                }
            case 13:
                s47 s47Var = (s47) this.b;
                ((ArrayList) s47Var.b).add((String) this.c);
                s47Var.invalidate();
                return;
            case 14:
                RLottieNative rLottieNative2 = (RLottieNative) this.b;
                RLottieNative rLottieNative3 = (RLottieNative) this.c;
                if (rLottieNative2 != null) {
                    rLottieNative2.d();
                }
                if (rLottieNative3 != null) {
                    rLottieNative3.d();
                    return;
                }
                return;
            case 15:
                n49 n49Var = (n49) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = n49Var.r;
                n49Var.n.addAll(arrayList4);
                int size = arrayList4.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList4.get(i9);
                    i9++;
                    m49 m49Var = (m49) obj;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList5.size()) {
                            TLObject tLObject2 = ((m49) arrayList5.get(i10)).a;
                            long j = tLObject2 instanceof jlb ? -((jlb) tLObject2).id : tLObject2 instanceof w8d ? ((w8d) tLObject2).id : 0L;
                            TLObject tLObject3 = m49Var.a;
                            if (j != (tLObject3 instanceof jlb ? -((jlb) tLObject3).id : tLObject3 instanceof w8d ? ((w8d) tLObject3).id : 0L)) {
                                i10++;
                            } else if (m49Var.c > 0) {
                                ((m49) arrayList5.get(i10)).c = m49Var.c;
                            }
                        } else {
                            arrayList5.add(m49Var);
                        }
                    }
                }
                dt2 dt2Var = n49Var.x;
                if (dt2Var != null) {
                    dt2Var.accept(arrayList4);
                }
                n49Var.a();
                return;
            case 16:
                b69 b69Var = (b69) this.b;
                y59 y59Var = (y59) this.c;
                b69Var.getClass();
                ((am5) b69Var.w).l(y59Var.a, true, 0.0f, 0.0f);
                y59Var.X.c(false);
                b69Var.Q = null;
                b69Var.R = false;
                b69Var.S = null;
                return;
            case 17:
                jb9 jb9Var = (jb9) this.b;
                Runnable runnable = (Runnable) this.c;
                hb9 hb9Var = jb9Var.d;
                if (hb9Var == null || !hb9Var.f) {
                    return;
                }
                hb9Var.a();
                runnable.run();
                return;
            case 18:
                View[] viewArr = (View[]) this.b;
                rhd rhdVar = (rhd) this.c;
                hc9 hc9Var = (hc9) viewArr[0];
                hc9Var.b = rhdVar;
                hc9Var.c = null;
                hc9Var.d = null;
                hc9Var.f.j3.O(false);
                return;
            case 19:
                View[] viewArr2 = (View[]) this.b;
                crc crcVar = (crc) this.c;
                hc9 hc9Var2 = (hc9) viewArr2[0];
                hc9Var2.b = null;
                hc9Var2.c = crcVar;
                hc9Var2.d = null;
                hc9Var2.f.j3.O(false);
                return;
            case 20:
                ((hc9) ((View[]) this.b)[0]).b((brc) this.c);
                return;
            case 21:
                Runnable runnable2 = (Runnable) this.b;
                d41 d41Var = (d41) this.c;
                runnable2.run();
                d41Var.c(md6.M0(2131754481, null)).j();
                return;
            case 22:
                e eVar = (e) this.b;
                hf9 hf9Var = (hf9) this.c;
                d41.b0(eVar).c(md6.M0(2131754481, null)).j();
                pm.h3(hf9Var);
                return;
            case 23:
                mc9 mc9Var = (mc9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    pcf.a().d.a(mc9Var.h.a.b(uo8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 24:
                sx4 sx4Var = (sx4) this.b;
                Runnable runnable3 = (Runnable) this.c;
                if (sx4Var.isShowing()) {
                    runnable3.run();
                    return;
                }
                return;
            case 25:
                zd9 zd9Var = (zd9) this.b;
                if (zd9Var.M == ((u09) this.c)) {
                    zd9Var.M = null;
                    return;
                }
                return;
            case 26:
                zd9 zd9Var2 = (zd9) this.b;
                zd9Var2.d.x((od9) this.c);
                zd9Var2.E0();
                return;
            case 27:
                ((qz4) this.c).a(u45.c(((ed9) this.b).a) ? new szf() : new epe());
                return;
            case 28:
                ((wr) this.b).m((Typeface) this.c);
                return;
            default:
                ((l13) this.b).onResult((kw4) this.c);
                return;
        }
    }
}

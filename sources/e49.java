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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e49(Object obj, Object obj2, byte b) {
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
        q39 q39Var;
        fac facVar;
        byte b = 2;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r10 = false;
        r10 = false;
        r10 = false;
        boolean z = false;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                f49 f49Var = (f49) this.b;
                File file = (File) this.c;
                int i = f49Var.c;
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
                                qe4.g(th, true);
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
                pm.h3(new e49(f49Var, sQLitePreparedStatement, b2));
                return;
            case 1:
                f49 f49Var2 = (f49) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                f49Var2.h = true;
                if (f49Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        f49Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 2:
                l49 l49Var = (l49) this.b;
                k49 k49Var = (k49) this.c;
                if (l49Var.c0) {
                    return;
                }
                l49Var.e();
                l49Var.a.c((String) k49Var.b);
                return;
            case 3:
                js6 js6Var = (js6) this.b;
                k49 k49Var2 = (k49) this.c;
                l49 l49Var2 = (l49) js6Var.b;
                if (l49Var2.p0 || l49Var2.c0 || l49Var2.b0) {
                    return;
                }
                l49Var2.p0 = true;
                l49Var2.l0 = false;
                l49Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) k49Var2.c;
                r10 = pointFArr.length >= 3 ? (byte) 1 : (byte) 0;
                if (r10 != 0) {
                    l49Var2.q0 = pointFArr;
                    l49Var2.invalidate();
                }
                pm.i3(new e49(l49Var2, k49Var2, b), r10 != 0 ? 450L : 0L);
                return;
            case 4:
                ((t49) this.b).i0((AnimatorSet) this.c);
                return;
            case 5:
                t49 t49Var = (t49) this.b;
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
                    qe4.g(e, true);
                }
                bitmap2.recycle();
                if (z) {
                    pm.h3(new e49(t49Var, file2, (byte) 7));
                    return;
                }
                return;
            case 6:
                final t49 t49Var2 = (t49) this.b;
                l49 l49Var3 = (l49) this.c;
                if (l49.d(t49Var2.getParentActivity())) {
                    l49Var3.e();
                    vb vbVar = new vb((byte) 9);
                    yjf yjfVar = new yjf() { // from class: o49
                        @Override // yjf
                        public final void a(Object obj) {
                            byte b3 = r2;
                            t49 t49Var3 = t49Var2;
                            switch (b3) {
                                case 0:
                                    String str = (String) obj;
                                    if (t49Var3.getParentActivity() != null) {
                                        j4h.u(t49Var3.getParentActivity(), str);
                                        break;
                                    }
                                    break;
                                default:
                                    h59 h59Var = t49Var3.d;
                                    if (h59Var != null && !t49Var3.isFinished) {
                                        h59Var.d1(R.drawable.msg_download, rf6.M0(2131746002, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ad8 ad8Var = new ad8(10, false, false, null);
                    ad8Var.M = (byte) 1;
                    ad8Var.N = false;
                    ad8Var.I = false;
                    ad8Var.b0 = new c27(vbVar, t49Var2, yjfVar, false, (byte) 9);
                    t49Var2.presentFragment(ad8Var);
                    return;
                }
                return;
            case 7:
                final t49 t49Var3 = (t49) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = t49Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.b0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new yjf() { // from class: o49
                        @Override // yjf
                        public final void a(Object obj) {
                            byte b3 = b2;
                            t49 t49Var32 = t49Var3;
                            switch (b3) {
                                case 0:
                                    String str = (String) obj;
                                    if (t49Var32.getParentActivity() != null) {
                                        j4h.u(t49Var32.getParentActivity(), str);
                                        break;
                                    }
                                    break;
                                default:
                                    h59 h59Var = t49Var32.d;
                                    if (h59Var != null && !t49Var32.isFinished) {
                                        h59Var.d1(R.drawable.msg_download, rf6.M0(2131746002, null), null);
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
                h59 h59Var = (h59) this.b;
                q39 q39Var2 = (q39) this.c;
                r39 r39Var = h59Var.w0;
                if (r39Var.q == 2 && r39Var.o < 1.0f) {
                    r39Var.m = q39Var2;
                    h59Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                h59Var.u2 = h59.j(h59Var.s2, 0.03f, 0.005f);
                h59Var.s2 = currentAnimationTimeMillis;
                q39 q39Var3 = r39Var.m;
                if (q39Var3 == null) {
                    r39Var.m = q39Var2;
                    r39Var.n = null;
                    r39Var.o = 1.0f;
                    return;
                }
                int i2 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (r39Var.o < 1.0f && (q39Var = r39Var.n) != null) {
                    q39Var3 = q39Var;
                }
                r39Var.n = q39Var3;
                r39Var.m = q39Var2;
                r39Var.o = 0.0f;
                r39Var.q = i2;
                r39Var.p = System.currentTimeMillis();
                boolean[] zArr = r39Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i3 = r39Var.n.e;
                    if (length >= i3 * i3) {
                        Arrays.fill(zArr, false);
                        r39Var.G = i2 == 1;
                        return;
                    }
                }
                int i4 = r39Var.n.e;
                r39Var.s = new boolean[i4 * i4];
                r39Var.G = i2 == 1;
                return;
            case 9:
                ((yjf) this.b).a((q39) this.c);
                return;
            case 10:
                wi7 wi7Var = (wi7) this.b;
                b69 b69Var = (b69) this.c;
                try {
                    try {
                        sQLitePreparedStatement = wi7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, b69Var.a);
                        sQLitePreparedStatement.bindString(2, b69Var.b);
                        sQLitePreparedStatement.bindInteger(3, b69Var.c);
                        sQLitePreparedStatement.bindInteger(4, b69Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Exception e2) {
                        qe4.g(e2, true);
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
                c69 c69Var = (c69) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = c69Var.b;
                int i5 = c69Var.a;
                if (tLObject instanceof cod) {
                    cod codVar = (cod) tLObject;
                    gg7.w1(i5).o4(codVar.users, false);
                    gg7.w1(i5).h4(codVar.chats, false);
                    wi7.c0(i5).s1(codVar.users, codVar.chats, true, true);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < codVar.quick_replies.size(); i6++) {
                        pqc pqcVar = codVar.quick_replies.get(i6);
                        b69 b69Var2 = new b69();
                        b69Var2.a = pqcVar.shortcut_id;
                        b69Var2.b = pqcVar.shortcut;
                        b69Var2.f = pqcVar.count;
                        b69Var2.d = pqcVar.top_message;
                        b69Var2.c = i6;
                        int i7 = 0;
                        while (true) {
                            if (i7 < codVar.messages.size()) {
                                facVar = codVar.messages.get(i7);
                                if (facVar.id != pqcVar.top_message) {
                                    i7++;
                                }
                            } else {
                                facVar = null;
                            }
                        }
                        if (facVar != null) {
                            z77 z77Var = new z77(i5, facVar, false, true);
                            b69Var2.e = z77Var;
                            z77Var.s0(false);
                            b69Var2.e.l(pqcVar.shortcut_id, pqcVar.shortcut);
                        }
                        arrayList2.add(b69Var2);
                    }
                    sQLitePreparedStatement = arrayList2;
                }
                c69Var.e = false;
                if (sQLitePreparedStatement != null) {
                    arrayList.clear();
                    arrayList.addAll(sQLitePreparedStatement);
                }
                c69Var.f = true;
                c69Var.l();
                ws7.f(i5).k(ws7.H1, new Object[0]);
                return;
            case 12:
                c69 c69Var2 = (c69) this.b;
                wi7 wi7Var2 = (wi7) this.c;
                ArrayList arrayList3 = c69Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = wi7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            b69 b69Var3 = (b69) arrayList3.get(i8);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindInteger(1, b69Var3.a);
                            sQLitePreparedStatement.bindString(2, b69Var3.b);
                            sQLitePreparedStatement.bindInteger(3, b69Var3.c);
                            sQLitePreparedStatement.bindInteger(4, b69Var3.f);
                            sQLitePreparedStatement.step();
                        }
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        qe4.g(e3, true);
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
                e77 e77Var = (e77) this.b;
                ((ArrayList) e77Var.b).add((String) this.c);
                e77Var.invalidate();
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
                b89 b89Var = (b89) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = b89Var.r;
                b89Var.n.addAll(arrayList4);
                int size = arrayList4.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList4.get(i9);
                    i9++;
                    a89 a89Var = (a89) obj;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList5.size()) {
                            TLObject tLObject2 = ((a89) arrayList5.get(i10)).a;
                            long j = tLObject2 instanceof iqb ? -((iqb) tLObject2).id : tLObject2 instanceof s8d ? ((s8d) tLObject2).id : 0L;
                            TLObject tLObject3 = a89Var.a;
                            if (j != (tLObject3 instanceof iqb ? -((iqb) tLObject3).id : tLObject3 instanceof s8d ? ((s8d) tLObject3).id : 0L)) {
                                i10++;
                            } else if (a89Var.c > 0) {
                                ((a89) arrayList5.get(i10)).c = a89Var.c;
                            }
                        } else {
                            arrayList5.add(a89Var);
                        }
                    }
                }
                au2 au2Var = b89Var.x;
                if (au2Var != null) {
                    au2Var.accept(arrayList4);
                }
                b89Var.a();
                return;
            case 16:
                q99 q99Var = (q99) this.b;
                n99 n99Var = (n99) this.c;
                q99Var.getClass();
                ((yn5) q99Var.w).l(n99Var.a, true, 0.0f, 0.0f);
                n99Var.X.c(false);
                q99Var.Q = null;
                q99Var.R = false;
                q99Var.S = null;
                return;
            case 17:
                cf9 cf9Var = (cf9) this.b;
                Runnable runnable = (Runnable) this.c;
                af9 af9Var = cf9Var.d;
                if (af9Var == null || !af9Var.f) {
                    return;
                }
                af9Var.a();
                runnable.run();
                return;
            case 18:
                View[] viewArr = (View[]) this.b;
                nhd nhdVar = (nhd) this.c;
                ag9 ag9Var = (ag9) viewArr[0];
                ag9Var.b = nhdVar;
                ag9Var.c = null;
                ag9Var.d = null;
                ag9Var.f.j3.O(false);
                return;
            case 19:
                View[] viewArr2 = (View[]) this.b;
                lrc lrcVar = (lrc) this.c;
                ag9 ag9Var2 = (ag9) viewArr2[0];
                ag9Var2.b = null;
                ag9Var2.c = lrcVar;
                ag9Var2.d = null;
                ag9Var2.f.j3.O(false);
                return;
            case 20:
                ((ag9) ((View[]) this.b)[0]).b((krc) this.c);
                return;
            case 21:
                Runnable runnable2 = (Runnable) this.b;
                j41 j41Var = (j41) this.c;
                runnable2.run();
                j41Var.c(rf6.M0(2131754481, null)).j();
                return;
            case 22:
                e eVar = (e) this.b;
                cj9 cj9Var = (cj9) this.c;
                j41.b0(eVar).c(rf6.M0(2131754481, null)).j();
                pm.h3(cj9Var);
                return;
            case 23:
                fg9 fg9Var = (fg9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    ocf.a().d.a(fg9Var.h.a.b(xr8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 24:
                nz4 nz4Var = (nz4) this.b;
                Runnable runnable3 = (Runnable) this.c;
                if (nz4Var.isShowing()) {
                    runnable3.run();
                    return;
                }
                return;
            case 25:
                uh9 uh9Var = (uh9) this.b;
                if (uh9Var.M == ((e49) this.c)) {
                    uh9Var.M = null;
                    return;
                }
                return;
            case 26:
                uh9 uh9Var2 = (uh9) this.b;
                uh9Var2.d.x((jh9) this.c);
                uh9Var2.D0();
                return;
            case 27:
                ((m15) this.c).a(q65.c(((xg9) this.b).a) ? new wzf() : new zoe());
                return;
            case 28:
                ((wr) this.b).l((Typeface) this.c);
                return;
            default:
                ((p23) this.b).onResult((ey4) this.c);
                return;
        }
    }
}

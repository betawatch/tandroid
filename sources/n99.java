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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class n99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n99(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:267:0x0502, code lost:
    
        if (r3 != null) goto L232;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03b3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        RLottieNative rLottieNative;
        FileOutputStream fileOutputStream;
        z89 z89Var;
        TLRPC.Message message;
        byte b = 2;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r10 = false;
        r10 = false;
        r10 = false;
        boolean z = false;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                o99 o99Var = (o99) this.b;
                File file = (File) this.c;
                int i = o99Var.c;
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
                                ug4.g(th, true);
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
                nm.h3(new n99(o99Var, sQLitePreparedStatement, b2));
                return;
            case 1:
                o99 o99Var2 = (o99) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                o99Var2.h = true;
                if (o99Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        o99Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 2:
                t99 t99Var = (t99) this.b;
                kf4 kf4Var = (kf4) this.c;
                if (t99Var.c0) {
                    return;
                }
                t99Var.e();
                t99Var.a.M((String) kf4Var.b);
                return;
            case 3:
                hw6 hw6Var = (hw6) this.b;
                kf4 kf4Var2 = (kf4) this.c;
                t99 t99Var2 = (t99) hw6Var.b;
                if (t99Var2.p0 || t99Var2.c0 || t99Var2.b0) {
                    return;
                }
                t99Var2.p0 = true;
                t99Var2.l0 = false;
                t99Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) kf4Var2.c;
                r10 = pointFArr.length >= 3 ? (byte) 1 : (byte) 0;
                if (r10 != 0) {
                    t99Var2.q0 = pointFArr;
                    t99Var2.invalidate();
                }
                nm.i3(new n99(t99Var2, kf4Var2, b), r10 != 0 ? 450L : 0L);
                return;
            case 4:
                ((ba9) this.b).j0((AnimatorSet) this.c);
                return;
            case 5:
                ba9 ba9Var = (ba9) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                File file2 = new File(nm.F0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                try {
                    z = bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    bitmap2.recycle();
                    if (z) {
                        nm.h3(new n99(ba9Var, file2, (byte) 7));
                        return;
                    }
                    return;
                } finally {
                }
            case 6:
                final ba9 ba9Var2 = (ba9) this.b;
                t99 t99Var3 = (t99) this.c;
                if (t99.d(ba9Var2.getParentActivity())) {
                    t99Var3.e();
                    tb tbVar = new tb((byte) 9);
                    ubf ubfVar = new ubf() { // from class: w99
                        @Override // ubf
                        public final void a(Object obj) {
                            byte b3 = r2;
                            ba9 ba9Var3 = ba9Var2;
                            switch (b3) {
                                case 0:
                                    String str = (String) obj;
                                    if (ba9Var3.getParentActivity() != null) {
                                        f21.u(ba9Var3.getParentActivity(), str);
                                        break;
                                    }
                                    break;
                                default:
                                    pa9 pa9Var = ba9Var3.d;
                                    if (pa9Var != null && !ba9Var3.isFinished) {
                                        pa9Var.d1(R.drawable.msg_download, fj6.M0(2131746002, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    wh8 wh8Var = new wh8(10, false, false, null);
                    wh8Var.M = (byte) 1;
                    wh8Var.N = false;
                    wh8Var.I = false;
                    wh8Var.b0 = new cc7((Object) tbVar, (Object) ba9Var2, (Object) ubfVar, (byte) 6);
                    ba9Var2.presentFragment(wh8Var);
                    return;
                }
                return;
            case 7:
                final ba9 ba9Var3 = (ba9) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = ba9Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.b0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new ubf() { // from class: w99
                        @Override // ubf
                        public final void a(Object obj) {
                            byte b3 = b2;
                            ba9 ba9Var32 = ba9Var3;
                            switch (b3) {
                                case 0:
                                    String str = (String) obj;
                                    if (ba9Var32.getParentActivity() != null) {
                                        f21.u(ba9Var32.getParentActivity(), str);
                                        break;
                                    }
                                    break;
                                default:
                                    pa9 pa9Var = ba9Var32.d;
                                    if (pa9Var != null && !ba9Var32.isFinished) {
                                        pa9Var.d1(R.drawable.msg_download, fj6.M0(2131746002, null), null);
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
                pa9 pa9Var = (pa9) this.b;
                z89 z89Var2 = (z89) this.c;
                a99 a99Var = pa9Var.w0;
                if (a99Var.q == 2 && a99Var.o < 1.0f) {
                    a99Var.m = z89Var2;
                    pa9Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                pa9Var.u2 = pa9.j(pa9Var.s2, 0.03f, 0.005f);
                pa9Var.s2 = currentAnimationTimeMillis;
                z89 z89Var3 = a99Var.m;
                if (z89Var3 == null) {
                    a99Var.m = z89Var2;
                    a99Var.n = null;
                    a99Var.o = 1.0f;
                    return;
                }
                int i2 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (a99Var.o < 1.0f && (z89Var = a99Var.n) != null) {
                    z89Var3 = z89Var;
                }
                a99Var.n = z89Var3;
                a99Var.m = z89Var2;
                a99Var.o = 0.0f;
                a99Var.q = i2;
                a99Var.p = System.currentTimeMillis();
                boolean[] zArr = a99Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i3 = a99Var.n.e;
                    if (length >= i3 * i3) {
                        Arrays.fill(zArr, false);
                        a99Var.G = i2 == 1;
                        return;
                    }
                }
                int i4 = a99Var.n.e;
                a99Var.s = new boolean[i4 * i4];
                a99Var.G = i2 == 1;
                return;
            case 9:
                ((ubf) this.b).a((z89) this.c);
                return;
            case 10:
                cn7 cn7Var = (cn7) this.b;
                ib9 ib9Var = (ib9) this.c;
                try {
                    try {
                        sQLitePreparedStatement = cn7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, ib9Var.a);
                        sQLitePreparedStatement.bindString(2, ib9Var.b);
                        sQLitePreparedStatement.bindInteger(3, ib9Var.c);
                        sQLitePreparedStatement.bindInteger(4, ib9Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Exception e2) {
                        ug4.g(e2, true);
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
                jb9 jb9Var = (jb9) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = jb9Var.b;
                int i5 = jb9Var.a;
                if (tLObject instanceof sfd) {
                    sfd sfdVar = (sfd) tLObject;
                    mk7.w1(i5).o4(sfdVar.users, false);
                    mk7.w1(i5).h4(sfdVar.chats, false);
                    cn7.c0(i5).s1(sfdVar.users, sfdVar.chats, true, true);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < sfdVar.quick_replies.size(); i6++) {
                        tnc tncVar = sfdVar.quick_replies.get(i6);
                        ib9 ib9Var2 = new ib9();
                        ib9Var2.a = tncVar.shortcut_id;
                        ib9Var2.b = tncVar.shortcut;
                        ib9Var2.f = tncVar.count;
                        ib9Var2.d = tncVar.top_message;
                        ib9Var2.c = i6;
                        int i7 = 0;
                        while (true) {
                            if (i7 < sfdVar.messages.size()) {
                                message = sfdVar.messages.get(i7);
                                if (message.id != tncVar.top_message) {
                                    i7++;
                                }
                            } else {
                                message = null;
                            }
                        }
                        if (message != null) {
                            dc7 dc7Var = new dc7(i5, message, false, true);
                            ib9Var2.e = dc7Var;
                            dc7Var.s0(false);
                            ib9Var2.e.l(tncVar.shortcut_id, tncVar.shortcut);
                        }
                        arrayList2.add(ib9Var2);
                    }
                    sQLitePreparedStatement = arrayList2;
                }
                jb9Var.e = false;
                if (sQLitePreparedStatement != null) {
                    arrayList.clear();
                    arrayList.addAll(sQLitePreparedStatement);
                }
                jb9Var.f = true;
                jb9Var.l();
                ex7.f(i5).k(ex7.H1, new Object[0]);
                return;
            case 12:
                jb9 jb9Var2 = (jb9) this.b;
                cn7 cn7Var2 = (cn7) this.c;
                ArrayList arrayList3 = jb9Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = cn7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            ib9 ib9Var3 = (ib9) arrayList3.get(i8);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindInteger(1, ib9Var3.a);
                            sQLitePreparedStatement.bindString(2, ib9Var3.b);
                            sQLitePreparedStatement.bindInteger(3, ib9Var3.c);
                            sQLitePreparedStatement.bindInteger(4, ib9Var3.f);
                            sQLitePreparedStatement.step();
                        }
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        ug4.g(e3, true);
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
                qb9 qb9Var = (qb9) this.b;
                qb9Var.b.add((String) this.c);
                qb9Var.invalidate();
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
                jd9 jd9Var = (jd9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = jd9Var.r;
                jd9Var.n.addAll(arrayList4);
                int size = arrayList4.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList4.get(i9);
                    i9++;
                    id9 id9Var = (id9) obj;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList5.size()) {
                            TLObject tLObject2 = ((id9) arrayList5.get(i10)).a;
                            long j = tLObject2 instanceof bxb ? -((bxb) tLObject2).id : tLObject2 instanceof k2d ? ((k2d) tLObject2).id : 0L;
                            TLObject tLObject3 = id9Var.a;
                            if (j != (tLObject3 instanceof bxb ? -((bxb) tLObject3).id : tLObject3 instanceof k2d ? ((k2d) tLObject3).id : 0L)) {
                                i10++;
                            } else if (id9Var.c > 0) {
                                ((id9) arrayList5.get(i10)).c = id9Var.c;
                            }
                        } else {
                            arrayList5.add(id9Var);
                        }
                    }
                }
                pv2 pv2Var = jd9Var.x;
                if (pv2Var != null) {
                    pv2Var.accept(arrayList4);
                }
                jd9Var.a();
                return;
            case 16:
                bf9 bf9Var = (bf9) this.b;
                ye9 ye9Var = (ye9) this.c;
                bf9Var.getClass();
                ((er5) bf9Var.w).c(ye9Var.a, true, 0.0f, 0.0f);
                ye9Var.X.c(false);
                bf9Var.Q = null;
                bf9Var.R = false;
                bf9Var.S = null;
                return;
            case 17:
                mk9 mk9Var = (mk9) this.b;
                Runnable runnable = (Runnable) this.c;
                kk9 kk9Var = mk9Var.d;
                if (kk9Var == null || !kk9Var.f) {
                    return;
                }
                kk9Var.a();
                runnable.run();
                return;
            case 18:
                View[] viewArr = (View[]) this.b;
                l9d l9dVar = (l9d) this.c;
                ll9 ll9Var = (ll9) viewArr[0];
                ll9Var.b = l9dVar;
                ll9Var.c = null;
                ll9Var.d = null;
                ll9Var.f.j3.O(false);
                return;
            case 19:
                View[] viewArr2 = (View[]) this.b;
                ioc iocVar = (ioc) this.c;
                ll9 ll9Var2 = (ll9) viewArr2[0];
                ll9Var2.b = null;
                ll9Var2.c = iocVar;
                ll9Var2.d = null;
                ll9Var2.f.j3.O(false);
                return;
            case 20:
                ((ll9) ((View[]) this.b)[0]).b((hoc) this.c);
                return;
            case 21:
                Runnable runnable2 = (Runnable) this.b;
                v41 v41Var = (v41) this.c;
                runnable2.run();
                v41Var.c(fj6.M0(2131754481, null)).j();
                return;
            case 22:
                e eVar = (e) this.b;
                po9 po9Var = (po9) this.c;
                v41.b0(eVar).c(fj6.M0(2131754481, null)).j();
                nm.h3(po9Var);
                return;
            case 23:
                ql9 ql9Var = (ql9) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    h4f.a().d.a(ql9Var.h.a.b(ww8.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 24:
                c25 c25Var = (c25) this.b;
                Runnable runnable3 = (Runnable) this.c;
                if (c25Var.isShowing()) {
                    runnable3.run();
                    return;
                }
                return;
            case 25:
                hn9 hn9Var = (hn9) this.b;
                if (hn9Var.M == ((n99) this.c)) {
                    hn9Var.M = null;
                    return;
                }
                return;
            case 26:
                hn9 hn9Var2 = (hn9) this.b;
                hn9Var2.d.x((wm9) this.c);
                hn9Var2.E0();
                return;
            case 27:
                ((e45) this.c).a(l95.c(((jm9) this.b).a) ? new wrf() : new wfe());
                return;
            case 28:
                ((ur) this.b).l((Typeface) this.c);
                return;
            default:
                ((d43) this.b).onResult((u05) this.c);
                return;
        }
    }
}

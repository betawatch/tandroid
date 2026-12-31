// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.Uri;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class g82 {
    public static volatile int c;
    public static boolean d;
    public static long e;
    public static TextPaint f;
    public static Paint g;
    public static final ArrayList a = new ArrayList(2);
    public static final WeakHashMap b = new WeakHashMap();
    public static final RectF h = new RectF();
    private static final Path i = new Path();

    public static int a(StaticLayout staticLayout) {
        return staticLayout.getLineBottom(Math.min(staticLayout.getLineCount(), 3) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(View view, Canvas canvas, int i2, z77 z77Var, tn tnVar, ImageReceiver imageReceiver, int i3) {
        ArrayList arrayList;
        f82 f82Var;
        mab mabVar;
        float f2;
        StaticLayout staticLayout;
        nab nabVar;
        File file;
        byte b2;
        Uri g2;
        nab xc9Var;
        if (canvas == null || z77Var == null || imageReceiver == null) {
            g(view);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int o = oia.o();
        int i4 = o == 0 ? 0 : o == 2 ? 2 : 1;
        if (i4 > 0) {
            if (uptimeMillis - e >= 2000) {
                e = uptimeMillis;
                try {
                    PowerManager powerManager = (PowerManager) a.b.getSystemService("power");
                    d = powerManager != null && powerManager.isPowerSaveMode();
                } catch (Throwable unused) {
                    d = false;
                }
            }
            if (!d && dof.f() && DictationAsr.U(i2) && DictationAsr.s() && imageReceiver.Q0 >= pm.M(140.0f) && imageReceiver.R0 >= pm.M(100.0f)) {
                if (tnVar.s()) {
                    TLRPC.Document I0 = z77Var.I0();
                    long j = I0 != null ? I0.id : 0L;
                    String str = i2 + "|" + z77.E0(z77Var.k) + "|" + z77Var.j1() + "|" + j;
                    int i5 = 0;
                    while (true) {
                        arrayList = a;
                        if (i5 >= arrayList.size()) {
                            f82Var = null;
                            break;
                        }
                        f82Var = (f82) arrayList.get(i5);
                        if (f82Var.a == view) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (f82Var != null && !str.equals(f82Var.b)) {
                        g(view);
                        f82Var = null;
                    }
                    if (f82Var == null) {
                        if (!tnVar.f0 || c > 0) {
                            return;
                        }
                        WeakHashMap weakHashMap = b;
                        e82 e82Var = (e82) weakHashMap.get(view);
                        if (e82Var != null && str.equals(e82Var.a)) {
                            long j2 = j;
                            if (uptimeMillis - e82Var.c <= 350) {
                                e82Var.c = uptimeMillis;
                                if (uptimeMillis - e82Var.b < 350) {
                                    return;
                                }
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    f82 f82Var2 = (f82) arrayList.get(size);
                                    if (!f82Var2.a.isAttachedToWindow() || uptimeMillis - f82Var2.h > 1500) {
                                        ((f82) arrayList.remove(size)).a();
                                    }
                                }
                                if (a.size() >= i4) {
                                    return;
                                }
                                try {
                                    file = tnVar.K;
                                    b2 = 11;
                                } catch (Throwable unused2) {
                                }
                                if (d(file)) {
                                    long[] jArr = qab.S;
                                    xc9Var = new xc9(file.getAbsolutePath(), file, b2);
                                } else {
                                    le4.I(i2);
                                    File P = le4.P(z77Var.k, false, true);
                                    if (d(P)) {
                                        long[] jArr2 = qab.S;
                                        xc9Var = new xc9(P.getAbsolutePath(), P, b2);
                                    } else {
                                        if (I0 != null && z77Var.B() && (g2 = yf4.g(i2, z77Var, I0)) != null) {
                                            nabVar = qab.k(g2);
                                            if (nabVar == null) {
                                                return;
                                            }
                                            b.remove(view);
                                            long max = Math.max(0, tnVar.o());
                                            f82Var = new f82(view, str);
                                            f82Var.g = max;
                                            StringBuilder p = qp8.p("Dictation: captions: autoplay bind ", str, " (");
                                            p.append(nabVar.j() ? "tg" : "file");
                                            p.append("), active=");
                                            ArrayList arrayList2 = a;
                                            p.append(arrayList2.size() + 1);
                                            qe4.b(p.toString());
                                            qab qabVar = new qab(nabVar, new xc1((Object) f82Var, (byte) 22), dof.e(z77Var, j2), new d82(i2, z77Var, j2, (byte) 0), new qo1((Object) f82Var, (Object) new qab[]{qabVar}, (Object) view, (byte) 14));
                                            f82Var.c = qabVar;
                                            qabVar.d = 0;
                                            qabVar.g = DictationAsr.y(i2, z77.E0(z77Var.k), z77Var);
                                            cof cofVar = !dof.g(z77Var, j2) ? null : new cof(wi7.c0(i2), z77.E0(z77Var.k), z77Var.j1(), j2);
                                            if (cofVar != null) {
                                                f82Var.c.x(cofVar);
                                            }
                                            arrayList2.add(f82Var);
                                        }
                                        nabVar = null;
                                        if (nabVar == null) {
                                        }
                                    }
                                }
                                nabVar = xc9Var;
                                if (nabVar == null) {
                                }
                            }
                        }
                        e82 e82Var2 = new e82();
                        e82Var2.a = str;
                        e82Var2.b = uptimeMillis;
                        e82Var2.c = uptimeMillis;
                        weakHashMap.put(view, e82Var2);
                        return;
                    }
                    f82Var.h = uptimeMillis;
                    f82Var.g = Math.max(0, tnVar.o());
                    if (f == null) {
                        TextPaint textPaint = new TextPaint(1);
                        f = textPaint;
                        textPaint.setColor(-1);
                        f.setTextSize(pm.M(12.5f));
                        f.setTypeface(pm.o());
                    }
                    if (g == null) {
                        Paint paint = new Paint(1);
                        g = paint;
                        paint.setColor(-2013265920);
                    }
                    float max2 = Math.max(pm.M(60.0f), imageReceiver.Q0 - pm.M(32.0f));
                    if (f82Var.c != null) {
                        if (Math.abs(max2 - f82Var.i) > pm.M(4.0f)) {
                            f82Var.i = max2;
                            f82Var.c.w(new fd1(new TextPaint(f), (byte) 1), 0.96f * max2, 2);
                        }
                        if (f82Var.e) {
                            f82Var.c.o(f82Var.g);
                        }
                    }
                    ArrayList arrayList3 = f82Var.d;
                    if (arrayList3 != null) {
                        long j3 = f82Var.g;
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            mabVar = (mab) arrayList3.get(i6);
                            if (j3 >= mabVar.a && j3 < mabVar.b) {
                                break;
                            }
                        }
                    }
                    mabVar = null;
                    String trim = (mabVar == null || TextUtils.isEmpty(mabVar.c)) ? null : mabVar.c.toString().trim();
                    long j4 = f82Var.g;
                    if (TextUtils.isEmpty(trim)) {
                        String str2 = f82Var.j;
                        if (str2 != null && f82Var.m > 0.01f && j4 >= f82Var.q && j4 - f82Var.r < 3000) {
                            trim = str2;
                        }
                    } else {
                        f82Var.q = mabVar.a;
                        f82Var.r = mabVar.b;
                    }
                    boolean isEmpty = TextUtils.isEmpty(trim);
                    boolean z = f82Var.s;
                    f82Var.s = !isEmpty;
                    if (!isEmpty && !f82Var.f) {
                        f82Var.f = true;
                        String b3 = dof.b(i2, z77Var);
                        if (b3 != null) {
                            LinkedHashSet linkedHashSet = dof.o;
                            synchronized (linkedHashSet) {
                                linkedHashSet.remove(b3);
                                linkedHashSet.add(b3);
                                while (true) {
                                    LinkedHashSet linkedHashSet2 = dof.o;
                                    if (linkedHashSet2.size() <= 16) {
                                        break;
                                    }
                                    Iterator it = linkedHashSet2.iterator();
                                    it.next();
                                    it.remove();
                                }
                            }
                        }
                    }
                    float min = Math.min(50L, Math.max(0L, uptimeMillis - f82Var.n));
                    f82Var.n = uptimeMillis;
                    float f3 = f82Var.m;
                    float f4 = 0.0f;
                    if (isEmpty) {
                        f82Var.m = vp1.v(min, 180.0f, f3, 0.0f);
                    } else {
                        f82Var.m = dd8.d(min, 120.0f, f3, 1.0f);
                        if (!TextUtils.equals(trim, f82Var.j) || Math.abs(max2 - f82Var.k) > pm.M(2.0f)) {
                            if (!TextUtils.equals(trim, f82Var.j) && (staticLayout = f82Var.l) != null && z) {
                                f82Var.o = staticLayout;
                                f82Var.p = uptimeMillis;
                            }
                            f82Var.j = trim;
                            f82Var.k = max2;
                            f82Var.l = StaticLayout.Builder.obtain(trim, 0, trim.length(), f, (int) Math.ceil(max2)).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(false).setMaxLines(3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(2).setHyphenationFrequency(0).build();
                        }
                    }
                    if (f82Var.m <= 0.01f || f82Var.l == null) {
                        f82Var.o = null;
                        return;
                    }
                    if (f82Var.o != null) {
                        f2 = Utilities.i((uptimeMillis - f82Var.p) / 380.0f, 1.0f, 0.0f);
                        if (f2 >= 1.0f) {
                            f82Var.o = null;
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    float interpolation = t43.h.getInterpolation(f2);
                    StaticLayout staticLayout2 = f82Var.l;
                    StaticLayout staticLayout3 = f82Var.o;
                    float M = pm.M(8.0f);
                    float M2 = pm.M(4.0f);
                    float M3 = imageReceiver.Q0 - pm.M(16.0f);
                    int min2 = Math.min(staticLayout2.getLineCount(), 3);
                    float f5 = 0.0f;
                    for (int i7 = 0; i7 < min2; i7++) {
                        f5 = Math.max(f5, staticLayout2.getLineWidth(i7));
                    }
                    float f6 = M * 2.0f;
                    float min3 = Math.min(M3, f5 + f6);
                    float f7 = 2.0f * M2;
                    float a2 = a(staticLayout2) + f7;
                    if (staticLayout3 != null) {
                        int min4 = Math.min(staticLayout3.getLineCount(), 3);
                        for (int i8 = 0; i8 < min4; i8++) {
                            f4 = Math.max(f4, staticLayout3.getLineWidth(i8));
                        }
                        min3 = pm.V1(Math.min(M3, f4 + f6), min3, interpolation);
                        a2 = pm.V1(a(staticLayout3) + f7, a2, interpolation);
                    }
                    float f8 = (imageReceiver.Q0 * 0.5f) + imageReceiver.O0;
                    float M4 = (imageReceiver.P0 + imageReceiver.R0) - pm.M(i3);
                    float f9 = M4 - a2;
                    if (f9 < imageReceiver.P0 + pm.M(4.0f)) {
                        return;
                    }
                    RectF rectF = h;
                    float f10 = min3 * 0.5f;
                    rectF.set(f8 - f10, f9, f10 + f8, M4);
                    int save = canvas.save();
                    float f11 = imageReceiver.O0;
                    float f12 = imageReceiver.P0;
                    canvas.clipRect(f11, f12, imageReceiver.Q0 + f11, imageReceiver.R0 + f12);
                    int alpha = g.getAlpha();
                    int alpha2 = f.getAlpha();
                    g.setAlpha(Utilities.j((int) (f82Var.m * 136.0f), ws7.d4, 0));
                    canvas.drawRoundRect(rectF, pm.M(7.0f), pm.M(7.0f), g);
                    Path path = i;
                    path.rewind();
                    path.addRoundRect(rectF, pm.M(7.0f), pm.M(7.0f), Path.Direction.CW);
                    canvas.clipPath(path);
                    float f13 = M4 - M2;
                    float a3 = f13 - a(staticLayout2);
                    if (staticLayout3 != null) {
                        float a4 = a(staticLayout3);
                        float f14 = 1.0f - interpolation;
                        c(canvas, staticLayout3, f8, (f13 - a4) - ((a4 + f7) * interpolation), f82Var.m * f14);
                        c(canvas, staticLayout2, f8, loa.w(a(staticLayout2), f7, f14, a3), f82Var.m * interpolation);
                        f82Var.a.invalidate();
                    } else {
                        c(canvas, staticLayout2, f8, a3, f82Var.m);
                    }
                    g.setAlpha(alpha);
                    f.setAlpha(alpha2);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            }
        }
        g(view);
    }

    public static void c(Canvas canvas, StaticLayout staticLayout, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        f.setAlpha(Utilities.j((int) (f4 * 255.0f), ws7.d4, 0));
        canvas.save();
        canvas.translate(f2 - (staticLayout.getWidth() * 0.5f), f3);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static boolean d(File file) {
        if (file != null && file.exists() && file.length() > 0) {
            String name = file.getName();
            if (!name.endsWith(".temp") && !name.endsWith(".preload")) {
                return true;
            }
        }
        return false;
    }

    public static void e(boolean z) {
        int i2 = c;
        if (z) {
            c = i2 + 1;
        } else {
            c = Math.max(0, i2 - 1);
        }
    }

    public static void f() {
        b.clear();
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f82 f82Var = (f82) arrayList.remove(size);
            f82Var.a();
            View view = f82Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void g(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((f82) arrayList.get(size)).a == view) {
                ((f82) arrayList.remove(size)).a();
            }
        }
    }

    public static void h() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = a;
            if (i2 >= arrayList.size()) {
                return;
            }
            f82 f82Var = (f82) arrayList.get(i2);
            qab qabVar = f82Var.c;
            View view = f82Var.a;
            if (qabVar != null && qabVar.f != null) {
                qabVar.y(dof.o(qabVar), false);
                if (view.isAttachedToWindow()) {
                    view.invalidate();
                }
            }
            i2++;
        }
    }
}

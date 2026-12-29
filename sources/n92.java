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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class n92 {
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
    public static void b(View view, Canvas canvas, int i2, dc7 dc7Var, rn rnVar, ImageReceiver imageReceiver, int i3) {
        ArrayList arrayList;
        m92 m92Var;
        qhb qhbVar;
        float f2;
        StaticLayout staticLayout;
        rhb rhbVar;
        File file;
        byte b2;
        Uri d2;
        rhb ul9Var;
        if (canvas == null || dc7Var == null || imageReceiver == null) {
            g(view);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int o = apa.o();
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
            if (!d && bgf.f() && DictationAsr.U(i2) && DictationAsr.s() && imageReceiver.Q0 >= nm.M(140.0f) && imageReceiver.R0 >= nm.M(100.0f)) {
                if (rnVar.s()) {
                    TLRPC.Document I0 = dc7Var.I0();
                    long j = I0 != null ? I0.id : 0L;
                    String str = i2 + "|" + dc7.E0(dc7Var.k) + "|" + dc7Var.j1() + "|" + j;
                    int i5 = 0;
                    while (true) {
                        arrayList = a;
                        if (i5 >= arrayList.size()) {
                            m92Var = null;
                            break;
                        }
                        m92Var = (m92) arrayList.get(i5);
                        if (m92Var.a == view) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (m92Var != null && !str.equals(m92Var.b)) {
                        g(view);
                        m92Var = null;
                    }
                    if (m92Var == null) {
                        if (!rnVar.f0 || c > 0) {
                            return;
                        }
                        WeakHashMap weakHashMap = b;
                        l92 l92Var = (l92) weakHashMap.get(view);
                        if (l92Var != null && str.equals(l92Var.a)) {
                            long j2 = j;
                            if (uptimeMillis - l92Var.c <= 350) {
                                l92Var.c = uptimeMillis;
                                if (uptimeMillis - l92Var.b < 350) {
                                    return;
                                }
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    m92 m92Var2 = (m92) arrayList.get(size);
                                    if (!m92Var2.a.isAttachedToWindow() || uptimeMillis - m92Var2.h > 1500) {
                                        ((m92) arrayList.remove(size)).a();
                                    }
                                }
                                if (a.size() >= i4) {
                                    return;
                                }
                                try {
                                    file = rnVar.K;
                                    b2 = 7;
                                } catch (Throwable unused2) {
                                }
                                if (d(file)) {
                                    long[] jArr = uhb.S;
                                    ul9Var = new ul9(file.getAbsolutePath(), file, false, b2);
                                } else {
                                    pg4.I(i2);
                                    boolean z = false;
                                    File P = pg4.P(dc7Var.k, false, true);
                                    if (d(P)) {
                                        long[] jArr2 = uhb.S;
                                        ul9Var = new ul9(P.getAbsolutePath(), P, z, b2);
                                    } else {
                                        if (I0 != null && dc7Var.B() && (d2 = ci4.d(i2, dc7Var, I0)) != null) {
                                            rhbVar = uhb.k(d2);
                                            if (rhbVar == null) {
                                                return;
                                            }
                                            b.remove(view);
                                            long max = Math.max(0, rnVar.o());
                                            m92Var = new m92(view, str);
                                            m92Var.g = max;
                                            StringBuilder p = nu8.p("Dictation: captions: autoplay bind ", str, " (");
                                            p.append(rhbVar.d() ? "tg" : "file");
                                            p.append("), active=");
                                            ArrayList arrayList2 = a;
                                            p.append(arrayList2.size() + 1);
                                            ug4.b(p.toString());
                                            uhb uhbVar = new uhb(rhbVar, new md1((Object) m92Var, (byte) 22), bgf.e(dc7Var, j2), new k92(i2, dc7Var, j2, (byte) 0), new ip1((Object) m92Var, (Object) new uhb[]{uhbVar}, (Object) view, (byte) 14));
                                            m92Var.c = uhbVar;
                                            uhbVar.d = 0;
                                            uhbVar.g = DictationAsr.y(i2, dc7.E0(dc7Var.k), dc7Var);
                                            agf agfVar = !bgf.g(dc7Var, j2) ? null : new agf(cn7.c0(i2), dc7.E0(dc7Var.k), dc7Var.j1(), j2);
                                            if (agfVar != null) {
                                                m92Var.c.x(agfVar);
                                            }
                                            arrayList2.add(m92Var);
                                        }
                                        rhbVar = null;
                                        if (rhbVar == null) {
                                        }
                                    }
                                }
                                rhbVar = ul9Var;
                                if (rhbVar == null) {
                                }
                            }
                        }
                        l92 l92Var2 = new l92();
                        l92Var2.a = str;
                        l92Var2.b = uptimeMillis;
                        l92Var2.c = uptimeMillis;
                        weakHashMap.put(view, l92Var2);
                        return;
                    }
                    m92Var.h = uptimeMillis;
                    m92Var.g = Math.max(0, rnVar.o());
                    if (f == null) {
                        TextPaint textPaint = new TextPaint(1);
                        f = textPaint;
                        textPaint.setColor(-1);
                        f.setTextSize(nm.M(12.5f));
                        f.setTypeface(nm.o());
                    }
                    if (g == null) {
                        Paint paint = new Paint(1);
                        g = paint;
                        paint.setColor(-2013265920);
                    }
                    float max2 = Math.max(nm.M(60.0f), imageReceiver.Q0 - nm.M(32.0f));
                    if (m92Var.c != null) {
                        if (Math.abs(max2 - m92Var.i) > nm.M(4.0f)) {
                            m92Var.i = max2;
                            m92Var.c.w(new ud1(new TextPaint(f), (byte) 1), 0.96f * max2, 2);
                        }
                        if (m92Var.e) {
                            m92Var.c.o(m92Var.g);
                        }
                    }
                    ArrayList arrayList3 = m92Var.d;
                    if (arrayList3 != null) {
                        long j3 = m92Var.g;
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            qhbVar = (qhb) arrayList3.get(i6);
                            if (j3 >= qhbVar.a && j3 < qhbVar.b) {
                                break;
                            }
                        }
                    }
                    qhbVar = null;
                    String trim = (qhbVar == null || TextUtils.isEmpty(qhbVar.c)) ? null : qhbVar.c.toString().trim();
                    long j4 = m92Var.g;
                    if (TextUtils.isEmpty(trim)) {
                        String str2 = m92Var.j;
                        if (str2 != null && m92Var.m > 0.01f && j4 >= m92Var.q && j4 - m92Var.r < 3000) {
                            trim = str2;
                        }
                    } else {
                        m92Var.q = qhbVar.a;
                        m92Var.r = qhbVar.b;
                    }
                    boolean isEmpty = TextUtils.isEmpty(trim);
                    boolean z2 = m92Var.s;
                    m92Var.s = !isEmpty;
                    if (!isEmpty && !m92Var.f) {
                        m92Var.f = true;
                        String b3 = bgf.b(i2, dc7Var);
                        if (b3 != null) {
                            LinkedHashSet linkedHashSet = bgf.o;
                            synchronized (linkedHashSet) {
                                linkedHashSet.remove(b3);
                                linkedHashSet.add(b3);
                                while (true) {
                                    LinkedHashSet linkedHashSet2 = bgf.o;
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
                    float min = Math.min(50L, Math.max(0L, uptimeMillis - m92Var.n));
                    m92Var.n = uptimeMillis;
                    float f3 = m92Var.m;
                    float f4 = 0.0f;
                    if (isEmpty) {
                        m92Var.m = oq1.v(min, 180.0f, f3, 0.0f);
                    } else {
                        m92Var.m = zt6.B(min, 120.0f, f3, 1.0f);
                        if (!TextUtils.equals(trim, m92Var.j) || Math.abs(max2 - m92Var.k) > nm.M(2.0f)) {
                            if (!TextUtils.equals(trim, m92Var.j) && (staticLayout = m92Var.l) != null && z2) {
                                m92Var.o = staticLayout;
                                m92Var.p = uptimeMillis;
                            }
                            m92Var.j = trim;
                            m92Var.k = max2;
                            m92Var.l = StaticLayout.Builder.obtain(trim, 0, trim.length(), f, (int) Math.ceil(max2)).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(false).setMaxLines(3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(2).setHyphenationFrequency(0).build();
                        }
                    }
                    if (m92Var.m <= 0.01f || m92Var.l == null) {
                        m92Var.o = null;
                        return;
                    }
                    if (m92Var.o != null) {
                        f2 = Utilities.i((uptimeMillis - m92Var.p) / 380.0f, 1.0f, 0.0f);
                        if (f2 >= 1.0f) {
                            m92Var.o = null;
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    float interpolation = i63.h.getInterpolation(f2);
                    StaticLayout staticLayout2 = m92Var.l;
                    StaticLayout staticLayout3 = m92Var.o;
                    float M = nm.M(8.0f);
                    float M2 = nm.M(4.0f);
                    float M3 = imageReceiver.Q0 - nm.M(16.0f);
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
                        min3 = nm.V1(Math.min(M3, f4 + f6), min3, interpolation);
                        a2 = nm.V1(a(staticLayout3) + f7, a2, interpolation);
                    }
                    float f8 = (imageReceiver.Q0 * 0.5f) + imageReceiver.O0;
                    float M4 = (imageReceiver.P0 + imageReceiver.R0) - nm.M(i3);
                    float f9 = M4 - a2;
                    if (f9 < imageReceiver.P0 + nm.M(4.0f)) {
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
                    g.setAlpha(Utilities.j((int) (m92Var.m * 136.0f), ex7.d4, 0));
                    canvas.drawRoundRect(rectF, nm.M(7.0f), nm.M(7.0f), g);
                    Path path = i;
                    path.rewind();
                    path.addRoundRect(rectF, nm.M(7.0f), nm.M(7.0f), Path.Direction.CW);
                    canvas.clipPath(path);
                    float f13 = M4 - M2;
                    float a3 = f13 - a(staticLayout2);
                    if (staticLayout3 != null) {
                        float a4 = a(staticLayout3);
                        float f14 = 1.0f - interpolation;
                        c(canvas, staticLayout3, f8, (f13 - a4) - ((a4 + f7) * interpolation), m92Var.m * f14);
                        c(canvas, staticLayout2, f8, mob.g(a(staticLayout2), f7, f14, a3), m92Var.m * interpolation);
                        m92Var.a.invalidate();
                    } else {
                        c(canvas, staticLayout2, f8, a3, m92Var.m);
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
        f.setAlpha(Utilities.j((int) (f4 * 255.0f), ex7.d4, 0));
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
            m92 m92Var = (m92) arrayList.remove(size);
            m92Var.a();
            View view = m92Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void g(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((m92) arrayList.get(size)).a == view) {
                ((m92) arrayList.remove(size)).a();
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
            m92 m92Var = (m92) arrayList.get(i2);
            uhb uhbVar = m92Var.c;
            View view = m92Var.a;
            if (uhbVar != null && uhbVar.f != null) {
                uhbVar.y(bgf.o(uhbVar), false);
                if (view.isAttachedToWindow()) {
                    view.invalidate();
                }
            }
            i2++;
        }
    }
}

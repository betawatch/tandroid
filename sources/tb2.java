// default package

import android.graphics.Canvas;
import android.graphics.Paint;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class tb2 {
    public static volatile int c;
    public static boolean d;
    public static long e;
    public static TextPaint f;
    public static Paint g;
    public static final ArrayList a = new ArrayList(2);
    public static final WeakHashMap b = new WeakHashMap();
    public static final RectF h = new RectF();

    /* JADX WARN: Removed duplicated region for block: B:82:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(View view, Canvas canvas, int i, qh7 qh7Var, ho hoVar, ImageReceiver imageReceiver, int i2) {
        ArrayList arrayList;
        String str;
        sb2 sb2Var;
        oqb oqbVar;
        StaticLayout staticLayout;
        pqb pqbVar;
        File file;
        Uri d2;
        pqb i3;
        if (canvas == null || qh7Var == null || imageReceiver == null) {
            e(view);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int o = xwa.o();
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
            if (!d && c1d.c() && DictationAsr.U(i) && DictationAsr.s() && imageReceiver.Q0 >= cn.M(140.0f) && imageReceiver.R0 >= cn.M(100.0f)) {
                if (hoVar.s()) {
                    TLRPC.Document I0 = qh7Var.I0();
                    long j = I0 != null ? I0.id : 0L;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    sb.append("|");
                    byte b2 = 1;
                    sb.append(qh7.E0(qh7Var.k));
                    sb.append("|");
                    sb.append(qh7Var.i1());
                    sb.append("|");
                    sb.append(j);
                    String sb2 = sb.toString();
                    int i5 = 0;
                    while (true) {
                        arrayList = a;
                        str = null;
                        if (i5 >= arrayList.size()) {
                            sb2Var = null;
                            break;
                        }
                        sb2Var = (sb2) arrayList.get(i5);
                        int i6 = i5;
                        if (sb2Var.a == view) {
                            break;
                        } else {
                            i5 = i6 + 1;
                        }
                    }
                    if (sb2Var != null && !sb2.equals(sb2Var.b)) {
                        e(view);
                        sb2Var = null;
                    }
                    if (sb2Var == null) {
                        if (!hoVar.f0 || c > 0) {
                            return;
                        }
                        WeakHashMap weakHashMap = b;
                        rb2 rb2Var = (rb2) weakHashMap.get(view);
                        if (rb2Var != null && sb2.equals(rb2Var.a)) {
                            long j2 = j;
                            if (uptimeMillis - rb2Var.c <= 350) {
                                rb2Var.c = uptimeMillis;
                                if (uptimeMillis - rb2Var.b < 350) {
                                    return;
                                }
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    sb2 sb2Var2 = (sb2) arrayList.get(size);
                                    if (!sb2Var2.a.isAttachedToWindow() || uptimeMillis - sb2Var2.h > 1500) {
                                        ((sb2) arrayList.remove(size)).a();
                                    }
                                }
                                if (a.size() >= i4) {
                                    return;
                                }
                                try {
                                    file = hoVar.K;
                                } catch (Throwable unused2) {
                                }
                                if (b(file)) {
                                    long[] jArr = rqb.L;
                                    i3 = new t7b(file.getAbsolutePath(), file, b2);
                                } else {
                                    mk4.I(i);
                                    byte b3 = 1;
                                    File P = mk4.P(qh7Var.k, false, true);
                                    if (b(P)) {
                                        long[] jArr2 = rqb.L;
                                        i3 = new t7b(P.getAbsolutePath(), P, b3);
                                    } else {
                                        if (I0 != null && qh7Var.B() && (d2 = zl4.d(i, qh7Var, I0)) != null) {
                                            i3 = rqb.i(d2);
                                        }
                                        pqbVar = null;
                                        if (pqbVar != null) {
                                            return;
                                        }
                                        b.remove(view);
                                        long max = Math.max(0, hoVar.o());
                                        sb2Var = new sb2(view, sb2);
                                        sb2Var.g = max;
                                        StringBuilder p = k09.p("Dictation: captions: autoplay bind ", sb2, " (");
                                        p.append(pqbVar.d() ? "tg" : "file");
                                        p.append("), active=");
                                        ArrayList arrayList2 = a;
                                        p.append(arrayList2.size() + 1);
                                        rk4.b(p.toString());
                                        rqb rqbVar = new rqb(pqbVar, new ye1((Object) sb2Var, (byte) 22), c1d.b(qh7Var, j2), new qb2(i, qh7Var, j2, (byte) 0), new hr1(sb2Var, r1, view, (byte) 13));
                                        sb2Var.c = rqbVar;
                                        rqb[] rqbVarArr = {rqbVar};
                                        rqbVar.d = 0;
                                        rqbVar.g = DictationAsr.y(i, qh7.E0(qh7Var.k), qh7Var);
                                        b1d b1dVar = !c1d.d(qh7Var, j2) ? null : new b1d(qs7.a0(i), qh7.E0(qh7Var.k), qh7Var.i1(), j2);
                                        if (b1dVar != null) {
                                            sb2Var.c.s(b1dVar);
                                        }
                                        arrayList2.add(sb2Var);
                                    }
                                }
                                pqbVar = i3;
                                if (pqbVar != null) {
                                }
                            }
                        }
                        rb2 rb2Var2 = new rb2();
                        rb2Var2.a = sb2;
                        rb2Var2.b = uptimeMillis;
                        rb2Var2.c = uptimeMillis;
                        weakHashMap.put(view, rb2Var2);
                        return;
                    }
                    sb2Var.h = uptimeMillis;
                    sb2Var.g = Math.max(0, hoVar.o());
                    if (f == null) {
                        TextPaint textPaint = new TextPaint(1);
                        f = textPaint;
                        textPaint.setColor(-1);
                        f.setTextSize(cn.M(12.5f));
                        f.setTypeface(cn.o());
                    }
                    if (g == null) {
                        Paint paint = new Paint(1);
                        g = paint;
                        paint.setColor(-2013265920);
                    }
                    float max2 = Math.max(cn.M(60.0f), imageReceiver.Q0 - cn.M(32.0f));
                    if (sb2Var.c != null) {
                        if (Math.abs(max2 - sb2Var.i) > cn.M(4.0f)) {
                            sb2Var.i = max2;
                            sb2Var.c.r(new gf1(new TextPaint(f), (byte) 1), 0.96f * max2, 2);
                        }
                        if (sb2Var.e) {
                            sb2Var.c.m(sb2Var.g);
                        }
                    }
                    ArrayList arrayList3 = sb2Var.d;
                    if (arrayList3 != null) {
                        long j3 = sb2Var.g;
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            oqbVar = (oqb) arrayList3.get(i7);
                            if (j3 >= oqbVar.a && j3 < oqbVar.b) {
                                break;
                            }
                        }
                    }
                    oqbVar = null;
                    if (oqbVar != null && !TextUtils.isEmpty(oqbVar.c)) {
                        str = oqbVar.c.toString().trim();
                    }
                    String str2 = str;
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    if (!isEmpty && !sb2Var.f) {
                        sb2Var.f = true;
                        String a2 = c1d.a(i, qh7Var);
                        if (a2 != null) {
                            LinkedHashSet linkedHashSet = c1d.l;
                            synchronized (linkedHashSet) {
                                linkedHashSet.remove(a2);
                                linkedHashSet.add(a2);
                                while (true) {
                                    LinkedHashSet linkedHashSet2 = c1d.l;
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
                    float min = Math.min(50L, Math.max(0L, uptimeMillis - sb2Var.n));
                    sb2Var.n = uptimeMillis;
                    float f2 = sb2Var.m;
                    float f3 = 0.0f;
                    if (isEmpty) {
                        sb2Var.m = bs1.v(min, 180.0f, f2, 0.0f);
                    } else {
                        sb2Var.m = jz6.A(min, 120.0f, f2, 1.0f);
                        if (!TextUtils.equals(str2, sb2Var.j) || Math.abs(max2 - sb2Var.k) > cn.M(2.0f)) {
                            sb2Var.j = str2;
                            sb2Var.k = max2;
                            sb2Var.l = StaticLayout.Builder.obtain(str2, 0, str2.length(), f, (int) Math.ceil(max2)).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(false).setMaxLines(3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(2).setHyphenationFrequency(0).build();
                        }
                    }
                    if (sb2Var.m <= 0.01f || (staticLayout = sb2Var.l) == null) {
                        return;
                    }
                    int min2 = Math.min(staticLayout.getLineCount(), 3);
                    for (int i8 = 0; i8 < min2; i8++) {
                        f3 = Math.max(f3, staticLayout.getLineWidth(i8));
                    }
                    int lineBottom = staticLayout.getLineBottom(min2 - 1);
                    float M = cn.M(8.0f);
                    float M2 = cn.M(4.0f);
                    float min3 = Math.min(imageReceiver.Q0 - cn.M(16.0f), (M * 2.0f) + f3);
                    float f4 = (2.0f * M2) + lineBottom;
                    float f5 = (imageReceiver.Q0 * 0.5f) + imageReceiver.O0;
                    float M3 = (imageReceiver.P0 + imageReceiver.R0) - cn.M(i2);
                    float f6 = M3 - f4;
                    if (f6 >= imageReceiver.P0 + cn.M(4.0f)) {
                        RectF rectF = h;
                        float f7 = min3 * 0.5f;
                        rectF.set(f5 - f7, f6, f7 + f5, M3);
                        int save = canvas.save();
                        float f8 = imageReceiver.O0;
                        float f9 = imageReceiver.P0;
                        canvas.clipRect(f8, f9, imageReceiver.Q0 + f8, imageReceiver.R0 + f9);
                        int alpha = g.getAlpha();
                        int alpha2 = f.getAlpha();
                        g.setAlpha(Utilities.j((int) (sb2Var.m * 136.0f), v28.d4, 0));
                        f.setAlpha(Utilities.j((int) (sb2Var.m * 255.0f), v28.d4, 0));
                        canvas.drawRoundRect(rectF, cn.M(7.0f), cn.M(7.0f), g);
                        canvas.translate(f5 - (staticLayout.getWidth() * 0.5f), f6 + M2);
                        staticLayout.draw(canvas);
                        g.setAlpha(alpha);
                        f.setAlpha(alpha2);
                        canvas.restoreToCount(save);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        e(view);
    }

    public static boolean b(File file) {
        if (file != null && file.exists() && file.length() > 0) {
            String name = file.getName();
            if (!name.endsWith(".temp") && !name.endsWith(".preload")) {
                return true;
            }
        }
        return false;
    }

    public static void c(boolean z) {
        int i = c;
        if (z) {
            c = i + 1;
        } else {
            c = Math.max(0, i - 1);
        }
    }

    public static void d() {
        b.clear();
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            sb2 sb2Var = (sb2) arrayList.remove(size);
            sb2Var.a();
            View view = sb2Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void e(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((sb2) arrayList.get(size)).a == view) {
                ((sb2) arrayList.remove(size)).a();
            }
        }
    }
}

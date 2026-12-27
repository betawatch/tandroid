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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class nb2 {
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
    public static void a(View view, Canvas canvas, int i, vh7 vh7Var, fo foVar, ImageReceiver imageReceiver, int i2) {
        ArrayList arrayList;
        String str;
        mb2 mb2Var;
        grb grbVar;
        StaticLayout staticLayout;
        hrb hrbVar;
        File file;
        Uri g2;
        hrb i3;
        if (canvas == null || vh7Var == null || imageReceiver == null) {
            e(view);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int o = pxa.o();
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
            if (!d && tle.c() && DictationAsr.U(i) && DictationAsr.s() && imageReceiver.Q0 >= an.M(140.0f) && imageReceiver.R0 >= an.M(100.0f)) {
                if (foVar.s()) {
                    TLRPC.Document I0 = vh7Var.I0();
                    long j = I0 != null ? I0.id : 0L;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    sb.append("|");
                    byte b2 = 1;
                    sb.append(vh7.E0(vh7Var.k));
                    sb.append("|");
                    sb.append(vh7Var.i1());
                    sb.append("|");
                    sb.append(j);
                    String sb2 = sb.toString();
                    int i5 = 0;
                    while (true) {
                        arrayList = a;
                        str = null;
                        if (i5 >= arrayList.size()) {
                            mb2Var = null;
                            break;
                        }
                        mb2Var = (mb2) arrayList.get(i5);
                        int i6 = i5;
                        if (mb2Var.a == view) {
                            break;
                        } else {
                            i5 = i6 + 1;
                        }
                    }
                    if (mb2Var != null && !sb2.equals(mb2Var.b)) {
                        e(view);
                        mb2Var = null;
                    }
                    if (mb2Var == null) {
                        if (!foVar.f0 || c > 0) {
                            return;
                        }
                        WeakHashMap weakHashMap = b;
                        lb2 lb2Var = (lb2) weakHashMap.get(view);
                        if (lb2Var != null && sb2.equals(lb2Var.a)) {
                            long j2 = j;
                            if (uptimeMillis - lb2Var.c <= 350) {
                                lb2Var.c = uptimeMillis;
                                if (uptimeMillis - lb2Var.b < 350) {
                                    return;
                                }
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    mb2 mb2Var2 = (mb2) arrayList.get(size);
                                    if (!mb2Var2.a.isAttachedToWindow() || uptimeMillis - mb2Var2.h > 1500) {
                                        ((mb2) arrayList.remove(size)).a();
                                    }
                                }
                                if (a.size() >= i4) {
                                    return;
                                }
                                try {
                                    file = foVar.K;
                                } catch (Throwable unused2) {
                                }
                                if (b(file)) {
                                    long[] jArr = jrb.L;
                                    i3 = new l8b(file.getAbsolutePath(), file, b2);
                                } else {
                                    hk4.I(i);
                                    byte b3 = 1;
                                    File P = hk4.P(vh7Var.k, false, true);
                                    if (b(P)) {
                                        long[] jArr2 = jrb.L;
                                        i3 = new l8b(P.getAbsolutePath(), P, b3);
                                    } else {
                                        if (I0 != null && vh7Var.B() && (g2 = ul4.g(i, vh7Var, I0)) != null) {
                                            i3 = jrb.i(g2);
                                        }
                                        hrbVar = null;
                                        if (hrbVar != null) {
                                            return;
                                        }
                                        b.remove(view);
                                        long max = Math.max(0, foVar.o());
                                        mb2Var = new mb2(view, sb2);
                                        mb2Var.g = max;
                                        StringBuilder p = g19.p("Dictation: captions: autoplay bind ", sb2, " (");
                                        p.append(hrbVar.d() ? "tg" : "file");
                                        p.append("), active=");
                                        ArrayList arrayList2 = a;
                                        p.append(arrayList2.size() + 1);
                                        mk4.b(p.toString());
                                        jrb jrbVar = new jrb(hrbVar, new ue1((Object) mb2Var, (byte) 22), tle.b(vh7Var, j2), new kb2(i, vh7Var, j2, (byte) 0), new dr1(mb2Var, r1, view, (byte) 13));
                                        mb2Var.c = jrbVar;
                                        jrb[] jrbVarArr = {jrbVar};
                                        jrbVar.d = 0;
                                        jrbVar.g = DictationAsr.y(i, vh7.E0(vh7Var.k), vh7Var);
                                        sle sleVar = !tle.d(vh7Var, j2) ? null : new sle(at7.b0(i), vh7.E0(vh7Var.k), vh7Var.i1(), j2);
                                        if (sleVar != null) {
                                            mb2Var.c.s(sleVar);
                                        }
                                        arrayList2.add(mb2Var);
                                    }
                                }
                                hrbVar = i3;
                                if (hrbVar != null) {
                                }
                            }
                        }
                        lb2 lb2Var2 = new lb2();
                        lb2Var2.a = sb2;
                        lb2Var2.b = uptimeMillis;
                        lb2Var2.c = uptimeMillis;
                        weakHashMap.put(view, lb2Var2);
                        return;
                    }
                    mb2Var.h = uptimeMillis;
                    mb2Var.g = Math.max(0, foVar.o());
                    if (f == null) {
                        TextPaint textPaint = new TextPaint(1);
                        f = textPaint;
                        textPaint.setColor(-1);
                        f.setTextSize(an.M(12.5f));
                        f.setTypeface(an.o());
                    }
                    if (g == null) {
                        Paint paint = new Paint(1);
                        g = paint;
                        paint.setColor(-2013265920);
                    }
                    float max2 = Math.max(an.M(60.0f), imageReceiver.Q0 - an.M(32.0f));
                    if (mb2Var.c != null) {
                        if (Math.abs(max2 - mb2Var.i) > an.M(4.0f)) {
                            mb2Var.i = max2;
                            mb2Var.c.r(new cf1(new TextPaint(f), (byte) 1), 0.96f * max2, 2);
                        }
                        if (mb2Var.e) {
                            mb2Var.c.m(mb2Var.g);
                        }
                    }
                    ArrayList arrayList3 = mb2Var.d;
                    if (arrayList3 != null) {
                        long j3 = mb2Var.g;
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            grbVar = (grb) arrayList3.get(i7);
                            if (j3 >= grbVar.a && j3 < grbVar.b) {
                                break;
                            }
                        }
                    }
                    grbVar = null;
                    if (grbVar != null && !TextUtils.isEmpty(grbVar.c)) {
                        str = grbVar.c.toString().trim();
                    }
                    String str2 = str;
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    if (!isEmpty && !mb2Var.f) {
                        mb2Var.f = true;
                        String a2 = tle.a(i, vh7Var);
                        if (a2 != null) {
                            LinkedHashSet linkedHashSet = tle.l;
                            synchronized (linkedHashSet) {
                                linkedHashSet.remove(a2);
                                linkedHashSet.add(a2);
                                while (true) {
                                    LinkedHashSet linkedHashSet2 = tle.l;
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
                    float min = Math.min(50L, Math.max(0L, uptimeMillis - mb2Var.n));
                    mb2Var.n = uptimeMillis;
                    float f2 = mb2Var.m;
                    float f3 = 0.0f;
                    if (isEmpty) {
                        mb2Var.m = xr1.v(min, 180.0f, f2, 0.0f);
                    } else {
                        mb2Var.m = qz6.A(min, 120.0f, f2, 1.0f);
                        if (!TextUtils.equals(str2, mb2Var.j) || Math.abs(max2 - mb2Var.k) > an.M(2.0f)) {
                            mb2Var.j = str2;
                            mb2Var.k = max2;
                            mb2Var.l = StaticLayout.Builder.obtain(str2, 0, str2.length(), f, (int) Math.ceil(max2)).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(false).setMaxLines(3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(2).setHyphenationFrequency(0).build();
                        }
                    }
                    if (mb2Var.m <= 0.01f || (staticLayout = mb2Var.l) == null) {
                        return;
                    }
                    int min2 = Math.min(staticLayout.getLineCount(), 3);
                    for (int i8 = 0; i8 < min2; i8++) {
                        f3 = Math.max(f3, staticLayout.getLineWidth(i8));
                    }
                    int lineBottom = staticLayout.getLineBottom(min2 - 1);
                    float M = an.M(8.0f);
                    float M2 = an.M(4.0f);
                    float min3 = Math.min(imageReceiver.Q0 - an.M(16.0f), (M * 2.0f) + f3);
                    float f4 = (2.0f * M2) + lineBottom;
                    float f5 = (imageReceiver.Q0 * 0.5f) + imageReceiver.O0;
                    float M3 = (imageReceiver.P0 + imageReceiver.R0) - an.M(i2);
                    float f6 = M3 - f4;
                    if (f6 >= imageReceiver.P0 + an.M(4.0f)) {
                        RectF rectF = h;
                        float f7 = min3 * 0.5f;
                        rectF.set(f5 - f7, f6, f7 + f5, M3);
                        int save = canvas.save();
                        float f8 = imageReceiver.O0;
                        float f9 = imageReceiver.P0;
                        canvas.clipRect(f8, f9, imageReceiver.Q0 + f8, imageReceiver.R0 + f9);
                        int alpha = g.getAlpha();
                        int alpha2 = f.getAlpha();
                        g.setAlpha(Utilities.j((int) (mb2Var.m * 136.0f), e38.d4, 0));
                        f.setAlpha(Utilities.j((int) (mb2Var.m * 255.0f), e38.d4, 0));
                        canvas.drawRoundRect(rectF, an.M(7.0f), an.M(7.0f), g);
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
            mb2 mb2Var = (mb2) arrayList.remove(size);
            mb2Var.a();
            View view = mb2Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void e(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((mb2) arrayList.get(size)).a == view) {
                ((mb2) arrayList.remove(size)).a();
            }
        }
    }
}

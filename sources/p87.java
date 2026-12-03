// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p87 implements tm7 {
    public float E;
    public s87 F;
    public int G;
    public t51 H;
    public boolean I;
    public boolean J;
    public boolean K;
    public String L;
    public mqb M;
    public int N;
    public boolean O;
    public int P;
    public Drawable Q;
    public mqb R;
    public int S;
    public eg0 T;
    public Paint U;
    public boolean V;
    public Paint W;
    public boolean a;
    public boolean b;
    public int c;
    public StaticLayout e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public byte x;
    public final AtomicReference d = new AtomicReference();
    public final ArrayList y = new ArrayList();

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        String replaceAll = str.toLowerCase().replaceAll("\\W|lang$", "");
        replaceAll.getClass();
        switch (replaceAll) {
            case "actionscript":
                return "ActionScript";
            case "aspnet":
                return "ASP.NET";
            case "bbcode":
                return "BBCode";
            case "csharp":
            case "cs":
                return "C#";
            case "fsharp":
                return "F#";
            case "matlab":
            case "r":
            case "tl":
            case "asm":
            case "css":
            case "csv":
            case "ini":
            case "jsx":
            case "php":
            case "qml":
            case "sql":
            case "tsx":
            case "xml":
            case "yml":
            case "glsl":
            case "hlsl":
            case "html":
            case "http":
            case "json":
            case "less":
            case "nasm":
            case "sass":
            case "scss":
            case "wasm":
            case "yaml":
            case "cobol":
            case "json5":
            case "jsonp":
                return str.toUpperCase();
            case "python":
            case "py":
                return "Python";
            case "typescript":
            case "ts":
                return "TypeScript";
            case "js":
            case "javascript":
                return "JavaScript";
            case "md":
            case "markdown":
                return "Markdown";
            case "rb":
            case "ruby":
                return "Ruby";
            case "cpp":
                return "C++";
            case "tlb":
            case "tl-b":
                return "TL-B";
            case "func":
                return "FunC";
            case "objc":
            case "objectivec":
                return "Objective-C";
            case "vbnet":
                return "VB.NET";
            case "autohotkey":
                return "AutoHotKey";
            case "visual-basic":
                return "Visual Basic";
            case "gdscript":
                return "GDScript";
            default:
                return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
        }
    }

    @Override // tm7
    public final Layout a() {
        return this.e;
    }

    public final int c() {
        return ol.M(this.V ? 28.0f : 15.0f);
    }

    public final float d(sd2 sd2Var) {
        boolean h;
        if (sd2Var.f3) {
            HashSet hashSet = sd2Var.e3;
            h = true;
            if (hashSet != null && hashSet.contains(Integer.valueOf(this.c))) {
                h = false;
            }
        } else {
            h = h();
        }
        return ol.S1(h ? 1.0f : 0.0f, h() ? 1.0f : 0.0f, sd2Var.L1);
    }

    @Override // tm7
    public final boolean e() {
        return false;
    }

    @Override // tm7
    public final View f() {
        return null;
    }

    @Override // tm7
    public final String g() {
        return null;
    }

    public final boolean h() {
        HashSet hashSet;
        s87 s87Var = this.F;
        return s87Var == null || (hashSet = s87Var.K0) == null || !hashSet.contains(Integer.valueOf(this.c));
    }

    public final int i() {
        return ol.M(this.M != null ? 32.0f : 12.0f);
    }

    public final int j() {
        StaticLayout staticLayout;
        return (this.M != null || (staticLayout = this.e) == null || staticLayout.getLineCount() == 0) ? ol.M(8.0f) + (-i()) : Math.round(((this.e.getLineBottom(0) + this.e.getLineTop(0)) / 2.0f) - (ol.M(18.0f) / 2.0f));
    }

    public final void k(Canvas canvas, float f, int i, int i2, boolean z, float f2) {
        Canvas canvas2;
        int i3;
        float f3;
        Paint paint = this.W;
        if (paint == null) {
            paint = new Paint(1);
            this.W = paint;
        }
        paint.setColor(wtb.p1(f2, i));
        RectF rectF = ol.P;
        rectF.set(0.0f, -i(), f, ol.M(12.0f) + this.w);
        canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), this.W);
        int M = this.O ? ol.M(28.0f) : 0;
        mqb mqbVar = this.M;
        if (mqbVar != null) {
            mqbVar.p = my6.x(26.0f, (int) f, M);
            canvas2 = canvas;
            i3 = i2;
            f3 = f2;
            mqbVar.c(ol.M(14.0f), ol.M(17.0f) + (-i()), f3, i3, canvas2);
        } else {
            canvas2 = canvas;
            i3 = i2;
            f3 = f2;
        }
        if (this.O) {
            if (this.P != i3) {
                Drawable drawable = this.Q;
                this.P = i3;
                drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
            }
            this.Q.setAlpha((int) (f3 * 255.0f * (z ? 0.5f : 1.0f)));
            int M2 = ((int) f) - ol.M(10.0f);
            int j = j();
            this.Q.setBounds(M2 - ol.M(18.0f), j, M2, ol.M(18.0f) + j);
            this.Q.draw(canvas2);
        }
    }

    public final int l(sd2 sd2Var) {
        boolean z = this.K;
        int i = this.w;
        if (!z) {
            return i;
        }
        return ol.V1(d(sd2Var), i, this.G);
    }

    public final boolean m(float f, float f2, float f3) {
        if (!this.O || f < f3 - ol.M(38.0f) || f > f3 || f2 < (-i())) {
            return false;
        }
        return f2 <= ((float) (ol.M(26.0f) + j()));
    }

    public final boolean n() {
        byte b = this.x;
        return (b & 1) != 0 && (b & 2) == 0;
    }

    public final void o(int i, String str, boolean z) {
        boolean z2 = i >= 75 && !z;
        this.O = z2;
        if (z2) {
            this.R = new mqb(of6.M0(2131751722, null).toUpperCase(), lka.R0 - 3, ol.o());
            Drawable e = z00.e(a.b, R.drawable.msg_copy);
            this.Q = e;
            e.setColorFilter(new PorterDuffColorFilter(this.P, PorterDuff.Mode.SRC_IN));
            this.T = wtb.a0(this.S, 0, 0, Math.min(5, lka.T0), 0);
            this.U = new Paint(1);
        }
        if (TextUtils.isEmpty(str)) {
            this.L = null;
            this.M = null;
            return;
        }
        this.L = str;
        String b = b(str);
        int i2 = lka.R0 - 1;
        cs8 cs8Var = cm2.a;
        mqb mqbVar = new mqb(b, i2 - ((i <= 120 ? i > 50 ? 3 : 2 : 5) / 2), ol.o());
        this.M = mqbVar;
        this.N = ol.M(4.0f) + ((int) (mqbVar.a.getTextSize() * 1.714f));
    }

    public final void p(String str, boolean z) {
        this.V = true;
        this.O = !z;
        if (!z) {
            Drawable e = z00.e(a.b, R.drawable.msg_copy);
            this.Q = e;
            e.setColorFilter(new PorterDuffColorFilter(this.P, PorterDuff.Mode.SRC_IN));
            this.T = wtb.a0(this.S, 0, 0, Math.min(5, lka.T0), 0);
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.L = str;
        this.M = str != null ? new mqb(str, Math.max(8, lka.R0 - 4), null) : null;
        this.N = 0;
    }

    public final float q(ArrayList arrayList) {
        p87 p87Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (p87Var = (p87) arrayList.get(i2)) != this; i2++) {
            i += ((p87Var.K && p87Var.h()) ? p87Var.G : p87Var.w) + p87Var.f + p87Var.h;
        }
        return i;
    }

    public final float r(ArrayList arrayList, sd2 sd2Var) {
        p87 p87Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (p87Var = (p87) arrayList.get(i2)) != this; i2++) {
            i += p87Var.l(sd2Var) + p87Var.f + p87Var.h;
        }
        return i;
    }
}

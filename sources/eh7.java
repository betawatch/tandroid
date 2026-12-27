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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eh7 implements vv7 {
    public float H;
    public hh7 I;
    public int J;
    public o71 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public String O;
    public vmd P;
    public int Q;
    public boolean R;
    public int S;
    public Drawable T;
    public vmd U;
    public int V;
    public f3a W;
    public Paint X;
    public boolean Y;
    public Paint Z;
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

    @Override // vv7
    public final Layout a() {
        return this.e;
    }

    public final int c() {
        return an.M(this.Y ? 28.0f : 15.0f);
    }

    public final float d(cg2 cg2Var) {
        boolean h;
        if (cg2Var.h3) {
            HashSet hashSet = cg2Var.g3;
            h = true;
            if (hashSet != null && hashSet.contains(Integer.valueOf(this.c))) {
                h = false;
            }
        } else {
            h = h();
        }
        return an.V1(h ? 1.0f : 0.0f, h() ? 1.0f : 0.0f, cg2Var.N1);
    }

    @Override // vv7
    public final boolean e() {
        return false;
    }

    @Override // vv7
    public final View f() {
        return null;
    }

    @Override // vv7
    public final String g() {
        return null;
    }

    public final boolean h() {
        HashSet hashSet;
        hh7 hh7Var = this.I;
        return hh7Var == null || (hashSet = hh7Var.K0) == null || !hashSet.contains(Integer.valueOf(this.c));
    }

    public final int i() {
        return an.M(this.P != null ? 32.0f : 12.0f);
    }

    public final int j() {
        StaticLayout staticLayout;
        return (this.P != null || (staticLayout = this.e) == null || staticLayout.getLineCount() == 0) ? an.M(8.0f) + (-i()) : Math.round(((this.e.getLineBottom(0) + this.e.getLineTop(0)) / 2.0f) - (an.M(18.0f) / 2.0f));
    }

    public final void k(Canvas canvas, float f, int i, int i2, boolean z, float f2) {
        Canvas canvas2;
        int i3;
        float f3;
        Paint paint = this.Z;
        if (paint == null) {
            paint = new Paint(1);
            this.Z = paint;
        }
        paint.setColor(fqd.q1(f2, i));
        RectF rectF = an.P;
        rectF.set(0.0f, -i(), f, an.M(12.0f) + this.w);
        canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), this.Z);
        int M = this.R ? an.M(28.0f) : 0;
        vmd vmdVar = this.P;
        if (vmdVar != null) {
            vmdVar.p = cz6.z(26.0f, (int) f, M);
            canvas2 = canvas;
            i3 = i2;
            f3 = f2;
            vmdVar.c(an.M(14.0f), an.M(17.0f) + (-i()), f3, i3, canvas2);
        } else {
            canvas2 = canvas;
            i3 = i2;
            f3 = f2;
        }
        if (this.R) {
            if (this.S != i3) {
                Drawable drawable = this.T;
                this.S = i3;
                drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
            }
            this.T.setAlpha((int) (f3 * 255.0f * (z ? 0.5f : 1.0f)));
            int M2 = ((int) f) - an.M(10.0f);
            int j = j();
            this.T.setBounds(M2 - an.M(18.0f), j, M2, an.M(18.0f) + j);
            this.T.draw(canvas2);
        }
    }

    public final int l(cg2 cg2Var) {
        boolean z = this.N;
        int i = this.w;
        if (!z) {
            return i;
        }
        return an.Y1(d(cg2Var), i, this.J);
    }

    public final boolean m(float f, float f2, float f3) {
        if (!this.R || f < f3 - an.M(38.0f) || f > f3 || f2 < (-i())) {
            return false;
        }
        return f2 <= ((float) (an.M(26.0f) + j()));
    }

    public final boolean n() {
        byte b = this.x;
        return (b & 1) != 0 && (b & 2) == 0;
    }

    public final void o(int i, String str, boolean z) {
        boolean z2 = i >= 75 && !z;
        this.R = z2;
        if (z2) {
            this.U = new vmd(oo6.M0(2131751688, null).toUpperCase(), pwa.S0 - 3, an.o());
            Drawable e = w50.e(a.b, R.drawable.msg_copy);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = fqd.Y(this.V, 0, 0, Math.min(5, pwa.U0), 0);
            this.X = new Paint(1);
        }
        if (TextUtils.isEmpty(str)) {
            this.O = null;
            this.P = null;
            return;
        }
        this.O = str;
        String b = b(str);
        int i2 = pwa.S0 - 1;
        x29 x29Var = to2.a;
        vmd vmdVar = new vmd(b, i2 - ((i <= 120 ? i > 50 ? 3 : 2 : 5) / 2), an.o());
        this.P = vmdVar;
        this.Q = an.M(4.0f) + ((int) (vmdVar.a.getTextSize() * 1.714f));
    }

    public final void p(String str, boolean z) {
        this.Y = true;
        this.R = !z;
        if (!z) {
            Drawable e = w50.e(a.b, R.drawable.msg_copy);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = fqd.Y(this.V, 0, 0, Math.min(5, pwa.U0), 0);
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.O = str;
        this.P = str != null ? new vmd(str, Math.max(8, pwa.S0 - 4), null) : null;
        this.Q = 0;
    }

    public final float q(ArrayList arrayList) {
        eh7 eh7Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (eh7Var = (eh7) arrayList.get(i2)) != this; i2++) {
            i += ((eh7Var.N && eh7Var.h()) ? eh7Var.J : eh7Var.w) + eh7Var.f + eh7Var.h;
        }
        return i;
    }

    public final float r(ArrayList arrayList, cg2 cg2Var) {
        eh7 eh7Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (eh7Var = (eh7) arrayList.get(i2)) != this; i2++) {
            i += eh7Var.l(cg2Var) + eh7Var.f + eh7Var.h;
        }
        return i;
    }
}

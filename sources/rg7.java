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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rg7 implements cv7 {
    public float H;
    public ug7 I;
    public int J;
    public v61 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public String O;
    public y2c P;
    public int Q;
    public boolean R;
    public int S;
    public Drawable T;
    public y2c U;
    public int V;
    public w2a W;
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

    @Override // cv7
    public final Layout a() {
        return this.e;
    }

    public final int c() {
        return cm.M(this.Y ? 28.0f : 15.0f);
    }

    public final float d(if2 if2Var) {
        boolean h;
        if (if2Var.f3) {
            HashSet hashSet = if2Var.e3;
            h = true;
            if (hashSet != null && hashSet.contains(Integer.valueOf(this.c))) {
                h = false;
            }
        } else {
            h = h();
        }
        return cm.U1(h ? 1.0f : 0.0f, h() ? 1.0f : 0.0f, if2Var.L1);
    }

    @Override // cv7
    public final boolean e() {
        return false;
    }

    @Override // cv7
    public final View f() {
        return null;
    }

    @Override // cv7
    public final String g() {
        return null;
    }

    public final boolean h() {
        HashSet hashSet;
        ug7 ug7Var = this.I;
        return ug7Var == null || (hashSet = ug7Var.K0) == null || !hashSet.contains(Integer.valueOf(this.c));
    }

    public final int i() {
        return cm.M(this.P != null ? 32.0f : 12.0f);
    }

    public final int j() {
        StaticLayout staticLayout;
        return (this.P != null || (staticLayout = this.e) == null || staticLayout.getLineCount() == 0) ? cm.M(8.0f) + (-i()) : Math.round(((this.e.getLineBottom(0) + this.e.getLineTop(0)) / 2.0f) - (cm.M(18.0f) / 2.0f));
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
        paint.setColor(j6c.p1(f2, i));
        RectF rectF = cm.P;
        rectF.set(0.0f, -i(), f, cm.M(12.0f) + this.w);
        canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), this.Z);
        int M = this.R ? cm.M(28.0f) : 0;
        y2c y2cVar = this.P;
        if (y2cVar != null) {
            y2cVar.p = ny6.y(26.0f, (int) f, M);
            canvas2 = canvas;
            i3 = i2;
            f3 = f2;
            y2cVar.c(cm.M(14.0f), cm.M(17.0f) + (-i()), f3, i3, canvas2);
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
            int M2 = ((int) f) - cm.M(10.0f);
            int j = j();
            this.T.setBounds(M2 - cm.M(18.0f), j, M2, cm.M(18.0f) + j);
            this.T.draw(canvas2);
        }
    }

    public final int l(if2 if2Var) {
        boolean z = this.N;
        int i = this.w;
        if (!z) {
            return i;
        }
        return cm.X1(d(if2Var), i, this.J);
    }

    public final boolean m(float f, float f2, float f3) {
        if (!this.R || f < f3 - cm.M(38.0f) || f > f3 || f2 < (-i())) {
            return false;
        }
        return f2 <= ((float) (cm.M(26.0f) + j()));
    }

    public final boolean n() {
        byte b = this.x;
        return (b & 1) != 0 && (b & 2) == 0;
    }

    public final void o(int i, String str, boolean z) {
        boolean z2 = i >= 75 && !z;
        this.R = z2;
        if (z2) {
            this.U = new y2c(on6.M0(2131751724, null).toUpperCase(), hwa.S0 - 3, cm.o());
            Drawable e = y40.e(a.b, R.drawable.msg_copy);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = j6c.X(this.V, 0, 0, Math.min(5, hwa.U0), 0);
            this.X = new Paint(1);
        }
        if (TextUtils.isEmpty(str)) {
            this.O = null;
            this.P = null;
            return;
        }
        this.O = str;
        String b = b(str);
        int i2 = hwa.S0 - 1;
        p29 p29Var = ao2.a;
        y2c y2cVar = new y2c(b, i2 - ((i <= 120 ? i > 50 ? 3 : 2 : 5) / 2), cm.o());
        this.P = y2cVar;
        this.Q = cm.M(4.0f) + ((int) (y2cVar.a.getTextSize() * 1.714f));
    }

    public final void p(String str, boolean z) {
        this.Y = true;
        this.R = !z;
        if (!z) {
            Drawable e = y40.e(a.b, R.drawable.msg_copy);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = j6c.X(this.V, 0, 0, Math.min(5, hwa.U0), 0);
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.O = str;
        this.P = str != null ? new y2c(str, Math.max(8, hwa.S0 - 4), null) : null;
        this.Q = 0;
    }

    public final float q(ArrayList arrayList) {
        rg7 rg7Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (rg7Var = (rg7) arrayList.get(i2)) != this; i2++) {
            i += ((rg7Var.N && rg7Var.h()) ? rg7Var.J : rg7Var.w) + rg7Var.f + rg7Var.h;
        }
        return i;
    }

    public final float r(ArrayList arrayList, if2 if2Var) {
        rg7 rg7Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (rg7Var = (rg7) arrayList.get(i2)) != this; i2++) {
            i += rg7Var.l(if2Var) + rg7Var.f + rg7Var.h;
        }
        return i;
    }
}

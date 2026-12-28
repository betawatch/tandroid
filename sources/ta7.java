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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ta7 implements fp7 {
    public float H;
    public xa7 I;
    public int J;
    public l61 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public String O;
    public qfe P;
    public int Q;
    public boolean R;
    public int S;
    public Drawable T;
    public qfe U;
    public int V;
    public wu9 W;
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

    @Override // fp7
    public final Layout a() {
        return this.e;
    }

    public final int c() {
        return nm.M(this.Y ? 28.0f : 15.0f);
    }

    public final float d(vd2 vd2Var) {
        boolean h;
        if (vd2Var.h3) {
            HashSet hashSet = vd2Var.g3;
            h = true;
            if (hashSet != null && hashSet.contains(Integer.valueOf(this.c))) {
                h = false;
            }
        } else {
            h = h();
        }
        return nm.V1(h ? 1.0f : 0.0f, h() ? 1.0f : 0.0f, vd2Var.N1);
    }

    @Override // fp7
    public final boolean e() {
        return false;
    }

    @Override // fp7
    public final View f() {
        return null;
    }

    @Override // fp7
    public final String g() {
        return null;
    }

    public final boolean h() {
        HashSet hashSet;
        xa7 xa7Var = this.I;
        return xa7Var == null || (hashSet = xa7Var.K0) == null || !hashSet.contains(Integer.valueOf(this.c));
    }

    public final int i() {
        return nm.M(this.P != null ? 32.0f : 12.0f);
    }

    public final int j() {
        StaticLayout staticLayout;
        return (this.P != null || (staticLayout = this.e) == null || staticLayout.getLineCount() == 0) ? nm.M(8.0f) + (-i()) : Math.round(((this.e.getLineBottom(0) + this.e.getLineTop(0)) / 2.0f) - (nm.M(18.0f) / 2.0f));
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
        paint.setColor(aje.q1(f2, i));
        RectF rectF = nm.P;
        rectF.set(0.0f, -i(), f, nm.M(12.0f) + this.w);
        canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), this.Z);
        int M = this.R ? nm.M(28.0f) : 0;
        qfe qfeVar = this.P;
        if (qfeVar != null) {
            qfeVar.p = ss6.A(26.0f, (int) f, M);
            canvas2 = canvas;
            i3 = i2;
            f3 = f2;
            qfeVar.c(nm.M(14.0f), nm.M(17.0f) + (-i()), f3, i3, canvas2);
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
            int M2 = ((int) f) - nm.M(10.0f);
            int j = j();
            this.T.setBounds(M2 - nm.M(18.0f), j, M2, nm.M(18.0f) + j);
            this.T.draw(canvas2);
        }
    }

    public final int l(vd2 vd2Var) {
        boolean z = this.N;
        int i = this.w;
        if (!z) {
            return i;
        }
        return nm.Y1(d(vd2Var), i, this.J);
    }

    public final boolean m(float f, float f2, float f3) {
        if (!this.R || f < f3 - nm.M(38.0f) || f > f3 || f2 < (-i())) {
            return false;
        }
        return f2 <= ((float) (nm.M(26.0f) + j()));
    }

    public final boolean n() {
        byte b = this.x;
        return (b & 1) != 0 && (b & 2) == 0;
    }

    public final void o(int i, String str, boolean z) {
        boolean z2 = i >= 75 && !z;
        this.R = z2;
        if (z2) {
            this.U = new qfe(ki6.M0(2131751688, null).toUpperCase(), fna.S0 - 3, nm.o());
            Drawable e = h50.e(a.b, R.drawable.msg_copy);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = aje.Y(this.V, 0, 0, Math.min(5, fna.U0), 0);
            this.X = new Paint(1);
        }
        if (TextUtils.isEmpty(str)) {
            this.O = null;
            this.P = null;
            return;
        }
        this.O = str;
        String b = b(str);
        int i2 = fna.S0 - 1;
        kv8 kv8Var = fm2.a;
        qfe qfeVar = new qfe(b, i2 - ((i <= 120 ? i > 50 ? 3 : 2 : 5) / 2), nm.o());
        this.P = qfeVar;
        this.Q = nm.M(4.0f) + ((int) (qfeVar.a.getTextSize() * 1.714f));
    }

    public final void p(String str, boolean z) {
        this.Y = true;
        this.R = !z;
        if (!z) {
            Drawable e = h50.e(a.b, R.drawable.msg_copy);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = aje.Y(this.V, 0, 0, Math.min(5, fna.U0), 0);
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.O = str;
        this.P = str != null ? new qfe(str, Math.max(8, fna.S0 - 4), null) : null;
        this.Q = 0;
    }

    public final float q(ArrayList arrayList) {
        ta7 ta7Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (ta7Var = (ta7) arrayList.get(i2)) != this; i2++) {
            i += ((ta7Var.N && ta7Var.h()) ? ta7Var.J : ta7Var.w) + ta7Var.f + ta7Var.h;
        }
        return i;
    }

    public final float r(ArrayList arrayList, vd2 vd2Var) {
        ta7 ta7Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (ta7Var = (ta7) arrayList.get(i2)) != this; i2++) {
            i += ta7Var.l(vd2Var) + ta7Var.f + ta7Var.h;
        }
        return i;
    }
}

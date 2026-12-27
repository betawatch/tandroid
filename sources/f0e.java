// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.opengl.Matrix;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class f0e {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public f0e(Context context) {
        this.a = (byte) 0;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.e = layoutParams;
        this.f = new Rect();
        this.g = new int[2];
        this.h = new int[2];
        this.b = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.c = inflate;
        this.d = (TextView) inflate.findViewById(R.id.message);
        layoutParams.setTitle(f0e.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public final void a(long j) {
        long max = Math.max(0L, j);
        long j2 = max / 60000;
        long j3 = (max / 1000) % 60;
        long j4 = (max / 10) % 100;
        StringBuilder sb = (StringBuilder) this.f;
        sb.append(j2);
        sb.append(':');
        if (j3 < 10) {
            sb.append('0');
        }
        sb.append(j3);
        sb.append('.');
        if (j4 < 10) {
            sb.append('0');
        }
        sb.append(j4);
    }

    public final void b() {
        switch (this.a) {
            case 1:
                g(null);
                w66 w66Var = (w66) this.d;
                if (w66Var != null) {
                    w66Var.v();
                    this.d = null;
                }
                this.e = null;
                this.f = null;
                this.g = null;
                break;
            default:
                ls5 ls5Var = (ls5) this.d;
                if (ls5Var != null && ls5Var.c0) {
                    ls5Var.f(true);
                    break;
                }
                break;
        }
    }

    public final void c() {
        ls5 ls5Var = (ls5) this.e;
        if (ls5Var == null || !ls5Var.c0) {
            return;
        }
        ls5Var.f(true);
    }

    public final void d(q2a q2aVar, ArrayList arrayList) {
        bqd bqdVar = (bqd) this.c;
        LinearLayout linearLayout = (LinearLayout) this.e;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                rv9 rv9Var = (rv9) obj;
                sh9 sh9Var = new sh9(q2aVar.getContext(), rv9Var, bqdVar);
                sh9Var.setPadding(an.M(8.0f), 0, an.M(12.0f), 0);
                sh9Var.setBackground(fqd.W(fqd.u0(fqd.c6, bqdVar), 0, 0));
                sh9Var.setOnClickListener(new k75(this, q2aVar, rv9Var, (byte) 18));
                ((LinearLayout) this.e).addView(sh9Var, hyg.o(-1, 48));
            }
        }
    }

    public final void e(int i, int i2, float f, float f2, boolean z, float[] fArr) {
        float f3;
        float f4;
        float[] fArr2 = (float[]) this.e;
        float[] fArr3 = (float[]) this.d;
        float[] fArr4 = (float[]) this.c;
        float[] fArr5 = (float[]) this.b;
        float f5 = (i - i2) / 0.3902439f;
        if (f5 <= 0.0f || f5 > i) {
            f5 = i;
        }
        Matrix.perspectiveM(fArr5, 0, (float) Math.toDegrees(Math.atan(0.09100712590841677d * (i2 / Math.max(1.0f, f5 / 1.64f))) * 2.0d), i / Math.max(1, i2), 0.1f, 20.0f);
        Matrix.setLookAtM(fArr4, 0, 0.0f, 0.0f, 6.7f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.setIdentityM(fArr3, 0);
        Matrix.rotateM(fArr3, 0, -f, 1.0f, 0.0f, 0.0f);
        Matrix.rotateM(fArr3, 0, -f2, 0.0f, 1.0f, 0.0f);
        Matrix.rotateM(fArr3, 0, 90.0f, 0.0f, 1.0f, 0.0f);
        Matrix.translateM(fArr3, 0, -0.02f, 0.0f, 0.0f);
        Matrix.scaleM(fArr3, 0, 0.965f, 0.965f, 0.965f);
        Matrix.multiplyMM(fArr2, 0, fArr4, 0, fArr3, 0);
        Matrix.multiplyMM((float[]) this.f, 0, fArr5, 0, fArr2, 0);
        if (z) {
            f3 = 0.0125f;
            f4 = 1.0f;
        } else {
            f3 = -0.0125f;
            f4 = -1.0f;
        }
        float f6 = -f4;
        f(f3, 0.618561f, f4, i, i2, fArr, 0);
        f(f3, 0.618561f, f6, i, i2, fArr, 2);
        f(f3, -0.593561f, f6, i, i2, fArr, 4);
        f(f3, -0.593561f, f4, i, i2, fArr, 6);
    }

    public final float f(float f, float f2, float f3, int i, int i2, float[] fArr, int i3) {
        float[] fArr2 = (float[]) this.g;
        fArr2[0] = f;
        fArr2[1] = f2;
        fArr2[2] = f3;
        fArr2[3] = 1.0f;
        float[] fArr3 = (float[]) this.h;
        Matrix.multiplyMV(fArr3, 0, (float[]) this.f, 0, fArr2, 0);
        float f4 = 1.0f / fArr3[3];
        fArr[i3] = w50.y(fArr3[0], f4, 0.5f, 0.5f) * i;
        fArr[i3 + 1] = wr1.f(fArr3[1], f4, 0.5f, 0.5f) * i2;
        return fArr3[2] * f4;
    }

    public final void g(q2a q2aVar) {
        q2a q2aVar2 = (q2a) this.h;
        if (q2aVar2 != q2aVar) {
            if (q2aVar2 != null) {
                q2aVar2.setShowCommandBackground(false);
            }
            this.h = q2aVar;
            if (q2aVar != null) {
                q2aVar.setShowCommandBackground(true);
            }
        }
    }

    public final void h(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = (ViewGroup) this.b;
        if (viewGroup2 == viewGroup) {
            return;
        }
        if (viewGroup2 != null) {
            ls5 ls5Var = (ls5) this.d;
            if (ls5Var != null) {
                viewGroup2.removeView(ls5Var);
                this.d = null;
            }
            ls5 ls5Var2 = (ls5) this.e;
            if (ls5Var2 != null) {
                ((ViewGroup) this.b).removeView(ls5Var2);
                this.e = null;
            }
        }
        this.b = viewGroup;
    }

    public final void i(float f, float f2, long j, long j2) {
        int[] iArr = (int[]) this.h;
        int[] iArr2 = (int[]) this.g;
        View view = (View) this.c;
        StringBuilder sb = (StringBuilder) this.f;
        if (((ViewGroup) this.b) == null) {
            return;
        }
        if (((ls5) this.d) == null) {
            ls5 ls5Var = new ls5(view.getContext(), 3);
            ls5Var.s(8.0f);
            ls5Var.x(13.0f);
            Typeface o = an.o();
            ls5Var.L.x(o);
            ls5Var.N.setTypeface(o);
            ls5Var.d = -1L;
            ls5Var.a0 = false;
            ls5Var.e = true;
            ls5Var.o(9.0f, 5.0f, 9.0f, 6.0f);
            this.d = ls5Var;
            ls5Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            ((ViewGroup) this.b).addView((ls5) this.d, hyg.e(-1, 48, 55));
        }
        sb.setLength(0);
        a(j);
        if (j2 >= 0) {
            sb.append(" · ");
            if (j2 < 60000) {
                long j3 = (j2 / 10) % 100;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(j2 / 1000);
                sb2.append(".");
                sb2.append(j3 < 10 ? "0" : "");
                sb2.append(j3);
                sb.append(oo6.a0(null, null, 2131743584, sb2.toString()));
            } else {
                a(j2);
            }
        }
        ((ls5) this.d).w(sb.toString(), false);
        view.getLocationInWindow(iArr2);
        ((ViewGroup) this.b).getLocationInWindow(iArr);
        ((ls5) this.d).z((iArr2[0] - iArr[0]) + f, (iArr2[1] - iArr[1]) + f2, true);
    }

    public final void j(float f, float f2, String str) {
        int[] iArr = (int[]) this.h;
        int[] iArr2 = (int[]) this.g;
        View view = (View) this.c;
        if (((ViewGroup) this.b) == null) {
            return;
        }
        if (((ls5) this.e) == null) {
            ls5 ls5Var = new ls5(view.getContext(), 3);
            ls5Var.s(8.0f);
            ls5Var.x(13.0f);
            ls5Var.d = 3500L;
            ls5Var.a0 = true;
            ls5Var.e = true;
            ls5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
            this.e = ls5Var;
            ls5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
            ((ViewGroup) this.b).addView((ls5) this.e, hyg.e(-1, 48, 55));
        }
        ((ls5) this.e).w(str, false);
        view.getLocationInWindow(iArr2);
        ((ViewGroup) this.b).getLocationInWindow(iArr);
        ((ls5) this.e).z((iArr2[0] - iArr[0]) + f, (iArr2[1] - iArr[1]) + f2, true);
    }

    public final void k(q2a q2aVar, String str) {
        w66 w66Var;
        w66 w66Var2;
        if (str == null) {
            b();
            return;
        }
        ArrayList a = rv9.a(str);
        if (a.isEmpty()) {
            b();
            return;
        }
        g(q2aVar);
        if (((q2a) this.g) == q2aVar && a.equals((ArrayList) this.f) && (w66Var2 = (w66) this.d) != null && w66Var2.G()) {
            return;
        }
        if (((q2a) this.g) == q2aVar && (w66Var = (w66) this.d) != null && w66Var.G() && ((LinearLayout) this.e) != null) {
            this.f = a;
            d(q2aVar, a);
            ((w66) this.d).R();
            return;
        }
        b();
        g(q2aVar);
        this.g = q2aVar;
        this.f = a;
        LinearLayout linearLayout = new LinearLayout(q2aVar.getContext());
        this.e = linearLayout;
        linearLayout.setOrientation(1);
        d(q2aVar, a);
        w66 c = ((sv9) this.b).c(q2aVar.getEditText());
        c.h0 = true;
        c.s = (short) 0;
        c.t = false;
        c.r((LinearLayout) this.e, hyg.o(q28.w3, -2));
        c.p0 = an.M(240.0f);
        c.i = (byte) 3;
        c.d0(-an.M(12.0f), 0.0f);
        c.p = new e89(this, (byte) 29);
        c.w0 = true;
        if (c.G()) {
            c.F();
        }
        c.c0();
        this.d = c;
    }

    public f0e(View view) {
        this.a = (byte) 2;
        this.g = new int[2];
        this.h = new int[2];
        this.f = new StringBuilder();
        this.c = view;
    }

    public f0e(sv9 sv9Var, bqd bqdVar) {
        this.a = (byte) 1;
        this.b = sv9Var;
        this.c = bqdVar;
    }

    public f0e(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                break;
            default:
                this.b = new float[16];
                this.c = new float[16];
                this.d = new float[16];
                this.e = new float[16];
                this.f = new float[16];
                this.g = new float[4];
                this.h = new float[4];
                break;
        }
    }
}

// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ca3 extends ViewGroup {
    public final aa3 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final z93 h;
    public boolean n;
    public final z93 r;
    public int s;
    public int w;

    /* JADX WARN: Multi-variable type inference failed */
    public ca3(Context context) {
        super(context);
        String str;
        this.c = new View[12];
        int i = 0;
        Object[] objArr = 0;
        this.h = new z93(this, (byte) 0);
        byte b = 1;
        this.r = new z93(this, (byte) 1);
        int i2 = 0;
        while (i2 < 11) {
            if (i2 != 9) {
                switch (i2) {
                    case 1:
                        str = "ABC";
                        break;
                    case 2:
                        str = "DEF";
                        break;
                    case 3:
                        str = "GHI";
                        break;
                    case 4:
                        str = "JKL";
                        break;
                    case 5:
                        str = "MNO";
                        break;
                    case 6:
                        str = "PQRS";
                        break;
                    case 7:
                        str = "TUV";
                        break;
                    case 8:
                        str = "WXYZ";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "+";
                        break;
                }
                String valueOf = String.valueOf(i2 != 10 ? i2 + 1 : 0);
                this.c[i2] = new ba3(context, valueOf, str);
                this.c[i2].setOnClickListener(new oe1((Object) this, (Object) valueOf, (byte) 28));
                addView(this.c[i2]);
            }
            i2++;
        }
        aa3 aa3Var = new aa3(this, context, new gk3(context, new j52(this, ViewConfiguration.get(context).getScaledTouchSlop(), b)), objArr == true ? 1 : 0);
        this.a = aa3Var;
        aa3Var.setImageResource(R.drawable.msg_clear_input);
        hrd.s(aa3Var, fqd.A6, null, PorterDuff.Mode.SRC_ATOP);
        int M = an.M(11.0f);
        aa3Var.setPadding(M, M, M, M);
        aa3Var.setOnClickListener(new o30(b));
        this.c[11] = aa3Var;
        addView(aa3Var);
        while (true) {
            View[] viewArr = this.c;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                y4h.b(view, 0.02f, 1.2f);
                a(i, view);
            }
            i++;
        }
    }

    public static void a(int i, View view) {
        boolean z = i < 3;
        int i2 = i % 3;
        boolean z2 = i2 == 0;
        boolean z3 = i2 == 2;
        boolean z4 = i > 8;
        int i3 = fqd.c6;
        int v0 = fqd.v0(null, i3, false);
        int p = fr2.p(fqd.v0(null, i3, false), 30);
        float f = 12.0f;
        int M = an.M((z2 && z) ? 24.0f : 12.0f);
        int M2 = an.M((z3 && z) ? 24.0f : 12.0f);
        int M3 = an.M((z3 && z4) ? 24.0f : 12.0f);
        if (z2 && z4) {
            f = 24.0f;
        }
        f3a h0 = fqd.h0(M, M2, M3, an.M(f), v0, p, p);
        drd M4 = hrd.M(i3);
        drd g = hrd.g(i3, 30);
        view.setBackground(h0);
        hrd.j(view, h0, M4, g, null);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int E = g09.E(32.0f, getWidth(), 3);
        int E2 = g09.E(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 >= viewArr.length) {
                return;
            }
            int M = an.M(6.0f) + E;
            int M2 = an.M(10.0f) + (M * (i5 % 3));
            int M3 = an.M(6.0f) + E2;
            int M4 = an.M(10.0f) + (M3 * (i5 / 3));
            View view = viewArr[i5];
            if (view != null) {
                view.layout(M2, M4, M2 + E, M4 + E2);
            }
            i5++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int E = g09.E(32.0f, getWidth(), 3);
        int E2 = g09.E(42.0f, getHeight(), 4);
        for (View view : this.c) {
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(E, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(E2, TLObject.FLAG_30));
            }
        }
    }

    public void setDispatchBackWhenEmpty(boolean z) {
        this.e = z;
    }

    public void setEditText(EditText editText) {
        this.b = editText;
        this.e = false;
    }

    public void setViewToFindFocus(View view) {
        this.d = view;
    }
}

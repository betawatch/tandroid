// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t53 extends ViewGroup {
    public final r53 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final q53 h;
    public boolean n;
    public final q53 r;
    public int s;
    public int w;

    public t53(Context context) {
        super(context);
        String str;
        this.c = new View[12];
        int i = 0;
        this.h = new q53(this, (byte) 0);
        byte b = 1;
        this.r = new q53(this, (byte) 1);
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
                this.c[i2] = new s53(context, valueOf, str);
                this.c[i2].setOnClickListener(new ub1((Object) this, (Object) valueOf, (byte) 28));
                addView(this.c[i2]);
            }
            i2++;
        }
        r53 r53Var = new r53(this, context, new hk4(context, new l22(this, ViewConfiguration.get(context).getScaledTouchSlop(), b)));
        this.a = r53Var;
        r53Var.setImageResource(R.drawable.msg_clear_input);
        nrb.s(r53Var, pqb.G6, null, PorterDuff.Mode.SRC_ATOP);
        int M = gl.M(11.0f);
        r53Var.setPadding(M, M, M, M);
        r53Var.setOnClickListener(new x00(b));
        this.c[11] = r53Var;
        addView(r53Var);
        while (true) {
            View[] viewArr = this.c;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                g1f.b(view, 0.02f, 1.2f);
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
        int i3 = pqb.i6;
        int w0 = pqb.w0(null, i3, false);
        int o = en2.o(pqb.w0(null, i3, false), 30);
        float f = 12.0f;
        int M = gl.M((z2 && z) ? 24.0f : 12.0f);
        int M2 = gl.M((z3 && z) ? 24.0f : 12.0f);
        int M3 = gl.M((z3 && z4) ? 24.0f : 12.0f);
        if (z2 && z4) {
            f = 24.0f;
        }
        hf0 i0 = pqb.i0(M, M2, M3, gl.M(f), w0, o, o);
        jrb M4 = nrb.M(i3);
        jrb g = nrb.g(i3, 30);
        view.setBackground(i0);
        nrb.j(view, i0, M4, g, null);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int D = km8.D(32.0f, getWidth(), 3);
        int D2 = km8.D(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 >= viewArr.length) {
                return;
            }
            int M = gl.M(6.0f) + D;
            int M2 = gl.M(10.0f) + (M * (i5 % 3));
            int M3 = gl.M(6.0f) + D2;
            int M4 = gl.M(10.0f) + (M3 * (i5 / 3));
            View view = viewArr[i5];
            if (view != null) {
                view.layout(M2, M4, M2 + D, M4 + D2);
            }
            i5++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int D = km8.D(32.0f, getWidth(), 3);
        int D2 = km8.D(42.0f, getHeight(), 4);
        for (View view : this.c) {
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(D, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(D2, TLObject.FLAG_30));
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

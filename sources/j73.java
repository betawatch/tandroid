// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j73 extends ViewGroup {
    public final h73 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final g73 h;
    public boolean n;
    public final g73 r;
    public int s;
    public int w;

    public j73(Context context) {
        super(context);
        String str;
        this.c = new View[12];
        int i = 0;
        this.h = new g73(this, (byte) 0);
        byte b = 1;
        this.r = new g73(this, (byte) 1);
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
                this.c[i2] = new i73(context, valueOf, str);
                this.c[i2].setOnClickListener(new rc1((Object) this, (Object) valueOf, (byte) 28));
                addView(this.c[i2]);
            }
            i2++;
        }
        h73 h73Var = new h73(this, context, new nz3(context, new o32(this, ViewConfiguration.get(context).getScaledTouchSlop(), b)));
        this.a = h73Var;
        h73Var.setImageResource(R.drawable.msg_clear_input);
        vub.s(h73Var, xtb.G6, null, PorterDuff.Mode.SRC_ATOP);
        int M = ol.M(11.0f);
        h73Var.setPadding(M, M, M, M);
        h73Var.setOnClickListener(new v10(b));
        this.c[11] = h73Var;
        addView(h73Var);
        while (true) {
            View[] viewArr = this.c;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                e5f.b(view, 0.02f, 1.2f);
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
        int i3 = xtb.i6;
        int w0 = xtb.w0(null, i3, false);
        int o = lo2.o(xtb.w0(null, i3, false), 30);
        float f = 12.0f;
        int M = ol.M((z2 && z) ? 24.0f : 12.0f);
        int M2 = ol.M((z3 && z) ? 24.0f : 12.0f);
        int M3 = ol.M((z3 && z4) ? 24.0f : 12.0f);
        if (z2 && z4) {
            f = 24.0f;
        }
        eg0 i0 = xtb.i0(M, M2, M3, ol.M(f), w0, o, o);
        rub M4 = vub.M(i3);
        rub g = vub.g(i3, 30);
        view.setBackground(i0);
        vub.j(view, i0, M4, g, null);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int D = op8.D(32.0f, getWidth(), 3);
        int D2 = op8.D(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 >= viewArr.length) {
                return;
            }
            int M = ol.M(6.0f) + D;
            int M2 = ol.M(10.0f) + (M * (i5 % 3));
            int M3 = ol.M(6.0f) + D2;
            int M4 = ol.M(10.0f) + (M3 * (i5 / 3));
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
        int D = op8.D(32.0f, getWidth(), 3);
        int D2 = op8.D(42.0f, getHeight(), 4);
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

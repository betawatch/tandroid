// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r73 extends ViewGroup {
    public final p73 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final o73 h;
    public boolean n;
    public final o73 r;
    public int s;
    public int w;

    /* JADX WARN: Multi-variable type inference failed */
    public r73(Context context) {
        super(context);
        String str;
        this.c = new View[12];
        int i = 0;
        Object[] objArr = 0;
        this.h = new o73(this, (byte) 0);
        byte b = 1;
        this.r = new o73(this, (byte) 1);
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
                this.c[i2] = new q73(context, valueOf, str);
                this.c[i2].setOnClickListener(new cd1((Object) this, (Object) valueOf, (byte) 28));
                addView(this.c[i2]);
            }
            i2++;
        }
        p73 p73Var = new p73(this, context, new dd3(context, new t32(this, ViewConfiguration.get(context).getScaledTouchSlop(), b)), objArr == true ? 1 : 0);
        this.a = p73Var;
        p73Var.setImageResource(R.drawable.msg_clear_input);
        hxb.s(p73Var, jwb.G6, null, PorterDuff.Mode.SRC_ATOP);
        int M = am.M(11.0f);
        p73Var.setPadding(M, M, M, M);
        p73Var.setOnClickListener(new f20(b));
        this.c[11] = p73Var;
        addView(p73Var);
        while (true) {
            View[] viewArr = this.c;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                n7f.b(view, 0.02f, 1.2f);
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
        int i3 = jwb.i6;
        int x0 = jwb.x0(null, i3, false);
        int o = vo2.o(jwb.x0(null, i3, false), 30);
        float f = 12.0f;
        int M = am.M((z2 && z) ? 24.0f : 12.0f);
        int M2 = am.M((z3 && z) ? 24.0f : 12.0f);
        int M3 = am.M((z3 && z4) ? 24.0f : 12.0f);
        if (z2 && z4) {
            f = 24.0f;
        }
        pg0 i0 = jwb.i0(M, M2, M3, am.M(f), x0, o, o);
        dxb M4 = hxb.M(i3);
        dxb g = hxb.g(i3, 30);
        view.setBackground(i0);
        hxb.j(view, i0, M4, g, null);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int E = zr8.E(32.0f, getWidth(), 3);
        int E2 = zr8.E(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 >= viewArr.length) {
                return;
            }
            int M = am.M(6.0f) + E;
            int M2 = am.M(10.0f) + (M * (i5 % 3));
            int M3 = am.M(6.0f) + E2;
            int M4 = am.M(10.0f) + (M3 * (i5 / 3));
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
        int E = zr8.E(32.0f, getWidth(), 3);
        int E2 = zr8.E(42.0f, getHeight(), 4);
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

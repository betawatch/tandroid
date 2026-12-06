// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n73 extends ViewGroup {
    public final l73 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final k73 h;
    public boolean n;
    public final k73 r;
    public int s;
    public int w;

    public n73(Context context) {
        super(context);
        String str;
        this.c = new View[12];
        int i = 0;
        this.h = new k73(this, (byte) 0);
        byte b = 1;
        this.r = new k73(this, (byte) 1);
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
                this.c[i2] = new m73(context, valueOf, str);
                this.c[i2].setOnClickListener(new xc1((Object) this, (Object) valueOf, (byte) 28));
                addView(this.c[i2]);
            }
            i2++;
        }
        l73 l73Var = new l73(this, context, new ad3(context, new t32(this, ViewConfiguration.get(context).getScaledTouchSlop(), b)));
        this.a = l73Var;
        l73Var.setImageResource(R.drawable.msg_clear_input);
        qwb.s(l73Var, svb.G6, null, PorterDuff.Mode.SRC_ATOP);
        int M = ul.M(11.0f);
        l73Var.setPadding(M, M, M, M);
        l73Var.setOnClickListener(new b20(b));
        this.c[11] = l73Var;
        addView(l73Var);
        while (true) {
            View[] viewArr = this.c;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                b7f.b(view, 0.02f, 1.2f);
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
        int i3 = svb.i6;
        int x0 = svb.x0(null, i3, false);
        int o = qo2.o(svb.x0(null, i3, false), 30);
        float f = 12.0f;
        int M = ul.M((z2 && z) ? 24.0f : 12.0f);
        int M2 = ul.M((z3 && z) ? 24.0f : 12.0f);
        int M3 = ul.M((z3 && z4) ? 24.0f : 12.0f);
        if (z2 && z4) {
            f = 24.0f;
        }
        kg0 i0 = svb.i0(M, M2, M3, ul.M(f), x0, o, o);
        mwb M4 = qwb.M(i3);
        mwb g = qwb.g(i3, 30);
        view.setBackground(i0);
        qwb.j(view, i0, M4, g, null);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int E = er8.E(32.0f, getWidth(), 3);
        int E2 = er8.E(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 >= viewArr.length) {
                return;
            }
            int M = ul.M(6.0f) + E;
            int M2 = ul.M(10.0f) + (M * (i5 % 3));
            int M3 = ul.M(6.0f) + E2;
            int M4 = ul.M(10.0f) + (M3 * (i5 / 3));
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
        int E = er8.E(32.0f, getWidth(), 3);
        int E2 = er8.E(42.0f, getHeight(), 4);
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

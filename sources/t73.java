// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t73 extends ViewGroup {
    public final r73 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final q73 h;
    public boolean n;
    public final q73 r;
    public int s;
    public int w;

    public t73(Context context) {
        super(context);
        String str;
        this.c = new View[12];
        int i = 0;
        this.h = new q73(this, (byte) 0);
        byte b = 1;
        this.r = new q73(this, (byte) 1);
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
                this.c[i2] = new s73(context, valueOf, str);
                this.c[i2].setOnClickListener(new cd1((Object) this, (Object) valueOf, (byte) 28));
                addView(this.c[i2]);
            }
            i2++;
        }
        r73 r73Var = new r73(this, context, new wr3(context, new x32(this, ViewConfiguration.get(context).getScaledTouchSlop(), b)));
        this.a = r73Var;
        r73Var.setImageResource(R.drawable.msg_clear_input);
        lxb.s(r73Var, nwb.G6, null, PorterDuff.Mode.SRC_ATOP);
        int M = bm.M(11.0f);
        r73Var.setPadding(M, M, M, M);
        r73Var.setOnClickListener(new g20(b));
        this.c[11] = r73Var;
        addView(r73Var);
        while (true) {
            View[] viewArr = this.c;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                w7f.b(view, 0.02f, 1.2f);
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
        int i3 = nwb.i6;
        int x0 = nwb.x0(null, i3, false);
        int o = vo2.o(nwb.x0(null, i3, false), 30);
        float f = 12.0f;
        int M = bm.M((z2 && z) ? 24.0f : 12.0f);
        int M2 = bm.M((z3 && z) ? 24.0f : 12.0f);
        int M3 = bm.M((z3 && z4) ? 24.0f : 12.0f);
        if (z2 && z4) {
            f = 24.0f;
        }
        pg0 i0 = nwb.i0(M, M2, M3, bm.M(f), x0, o, o);
        hxb M4 = lxb.M(i3);
        hxb g = lxb.g(i3, 30);
        view.setBackground(i0);
        lxb.j(view, i0, M4, g, null);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int E = js8.E(32.0f, getWidth(), 3);
        int E2 = js8.E(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 >= viewArr.length) {
                return;
            }
            int M = bm.M(6.0f) + E;
            int M2 = bm.M(10.0f) + (M * (i5 % 3));
            int M3 = bm.M(6.0f) + E2;
            int M4 = bm.M(10.0f) + (M3 * (i5 / 3));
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
        int E = js8.E(32.0f, getWidth(), 3);
        int E2 = js8.E(42.0f, getHeight(), 4);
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

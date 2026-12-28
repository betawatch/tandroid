// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h73 extends ViewGroup {
    public final f73 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final e73 h;
    public boolean n;
    public final e73 r;
    public int s;
    public int w;

    /* JADX WARN: Multi-variable type inference failed */
    public h73(Context context) {
        super(context);
        String str;
        this.c = new View[12];
        int i = 0;
        Object[] objArr = 0;
        this.h = new e73(this, (byte) 0);
        byte b = 1;
        this.r = new e73(this, (byte) 1);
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
                this.c[i2] = new g73(context, valueOf, str);
                this.c[i2].setOnClickListener(new gd1((Object) this, (Object) valueOf, (byte) 28));
                addView(this.c[i2]);
            }
            i2++;
        }
        f73 f73Var = new f73(this, context, new bf3(context, new m32(this, ViewConfiguration.get(context).getScaledTouchSlop(), b)), objArr == true ? 1 : 0);
        this.a = f73Var;
        f73Var.setImageResource(R.drawable.msg_clear_input);
        cke.s(f73Var, aje.A6, null, PorterDuff.Mode.SRC_ATOP);
        int M = nm.M(11.0f);
        f73Var.setPadding(M, M, M, M);
        f73Var.setOnClickListener(new z20(b));
        this.c[11] = f73Var;
        addView(f73Var);
        while (true) {
            View[] viewArr = this.c;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                cxh.b(view, 0.02f, 1.2f);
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
        int i3 = aje.c6;
        int v0 = aje.v0(null, i3, false);
        int p = ro2.p(aje.v0(null, i3, false), 30);
        float f = 12.0f;
        int M = nm.M((z2 && z) ? 24.0f : 12.0f);
        int M2 = nm.M((z3 && z) ? 24.0f : 12.0f);
        int M3 = nm.M((z3 && z4) ? 24.0f : 12.0f);
        if (z2 && z4) {
            f = 24.0f;
        }
        wu9 h0 = aje.h0(M, M2, M3, nm.M(f), v0, p, p);
        yje M4 = cke.M(i3);
        yje g = cke.g(i3, 30);
        view.setBackground(h0);
        cke.j(view, h0, M4, g, null);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int E = vs8.E(32.0f, getWidth(), 3);
        int E2 = vs8.E(42.0f, getHeight(), 4);
        int i5 = 0;
        while (true) {
            View[] viewArr = this.c;
            if (i5 >= viewArr.length) {
                return;
            }
            int M = nm.M(6.0f) + E;
            int M2 = nm.M(10.0f) + (M * (i5 % 3));
            int M3 = nm.M(6.0f) + E2;
            int M4 = nm.M(10.0f) + (M3 * (i5 / 3));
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
        int E = vs8.E(32.0f, getWidth(), 3);
        int E2 = vs8.E(42.0f, getHeight(), 4);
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

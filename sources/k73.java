// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k73 extends ViewGroup {
    public final i73 a;
    public EditText b;
    public final View[] c;
    public View d;
    public boolean e;
    public boolean f;
    public final h73 h;
    public boolean n;
    public final h73 r;
    public int s;
    public int w;

    public k73(Context context) {
        super(context);
        String str;
        this.c = new View[12];
        int i = 0;
        this.h = new h73(this, (byte) 0);
        byte b = 1;
        this.r = new h73(this, (byte) 1);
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
                this.c[i2] = new j73(context, valueOf, str);
                this.c[i2].setOnClickListener(new sc1((Object) this, (Object) valueOf, (byte) 28));
                addView(this.c[i2]);
            }
            i2++;
        }
        i73 i73Var = new i73(this, context, new oz3(context, new p32(this, ViewConfiguration.get(context).getScaledTouchSlop(), b)));
        this.a = i73Var;
        i73Var.setImageResource(R.drawable.msg_clear_input);
        uub.s(i73Var, wtb.G6, null, PorterDuff.Mode.SRC_ATOP);
        int M = pl.M(11.0f);
        i73Var.setPadding(M, M, M, M);
        i73Var.setOnClickListener(new w10(b));
        this.c[11] = i73Var;
        addView(i73Var);
        while (true) {
            View[] viewArr = this.c;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                d5f.b(view, 0.02f, 1.2f);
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
        int i3 = wtb.i6;
        int w0 = wtb.w0(null, i3, false);
        int o = mo2.o(wtb.w0(null, i3, false), 30);
        float f = 12.0f;
        int M = pl.M((z2 && z) ? 24.0f : 12.0f);
        int M2 = pl.M((z3 && z) ? 24.0f : 12.0f);
        int M3 = pl.M((z3 && z4) ? 24.0f : 12.0f);
        if (z2 && z4) {
            f = 24.0f;
        }
        fg0 i0 = wtb.i0(M, M2, M3, pl.M(f), w0, o, o);
        qub M4 = uub.M(i3);
        qub g = uub.g(i3, 30);
        view.setBackground(i0);
        uub.j(view, i0, M4, g, null);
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
            int M = pl.M(6.0f) + D;
            int M2 = pl.M(10.0f) + (M * (i5 % 3));
            int M3 = pl.M(6.0f) + D2;
            int M4 = pl.M(10.0f) + (M3 * (i5 / 3));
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

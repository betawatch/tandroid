// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tl4 extends bh9 {
    public final Context c;
    public final /* synthetic */ vl4 d;

    public tl4(vl4 vl4Var, Context context) {
        this.d = vl4Var;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override // gh9
    public final int b() {
        vl4 vl4Var = this.d;
        if (vl4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / vl4Var.s)) + (!vl4Var.R ? 1 : 0);
    }

    @Override // gh9
    public final int d(int i) {
        vl4 vl4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) vl4Var.f.size()) / ((float) vl4Var.s)))) ? 0 : 1;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        vl4 vl4Var = this.d;
        ol4 ol4Var = vl4Var.W;
        ArrayList arrayList = vl4Var.f;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / vl4Var.s);
                    byte b = vl4Var.s;
                    ((lp4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            yi3 yi3Var = (yi3) view;
            yi3Var.w2 = i != b() - 1;
            dc7 dc7Var = (dc7) arrayList.get(i);
            boolean z = yi3Var.getMessage() != null && yi3Var.getMessage().j1() == dc7Var.j1();
            yi3Var.R = vl4Var.t0;
            yi3Var.d0(dc7.E0(dc7Var.k), dc7Var, dc7Var.k.date, false, false);
            if (!vl4Var.s0.q()) {
                yi3Var.c0(false, z);
                return;
            }
            int j1 = dc7Var.j1();
            ol4Var.a = dc7.E0(dc7Var.k);
            ol4Var.b = j1;
            yi3Var.c0(vl4Var.s0.b(ol4Var), z);
            return;
        }
        rsa rsaVar = (rsa) view;
        rsaVar.setItemsCount(vl4Var.s);
        rsaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = vl4Var.s;
            if (i3 >= b2) {
                rsaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                dc7 dc7Var2 = (dc7) arrayList.get(i4);
                rsaVar.c(i3, arrayList.indexOf(dc7Var2), dc7Var2);
                if (vl4Var.s0.q()) {
                    int j12 = dc7Var2.j1();
                    ol4Var.a = dc7.E0(dc7Var2.k);
                    ol4Var.b = j12;
                    rsaVar.b(i3, vl4Var.s0.b(ol4Var), true);
                } else {
                    rsaVar.b(i3, false, true);
                }
            } else {
                rsaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [jl4, lp4] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            rsa rsaVar = new rsa(context);
            Paint paint = new Paint();
            rsaVar.n = paint;
            rsaVar.s = t9f.w0;
            rsaVar.r = true;
            paint.setColor(yle.v0(null, yle.ui, false));
            rsaVar.b = new dc7[6];
            rsaVar.a = new osa[6];
            rsaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                rsaVar.a[i2] = new osa(rsaVar, context);
                rsaVar.addView(rsaVar.a[i2]);
                rsaVar.a[i2].setVisibility(4);
                rsaVar.a[i2].setTag(Integer.valueOf(i2));
                rsaVar.a[i2].setOnClickListener(new yka(rsaVar, (byte) 4));
                rsaVar.a[i2].setOnLongClickListener(new ku(rsaVar, (byte) 18));
            }
            rsaVar.setDelegate(new nk4(this));
            frameLayout = rsaVar;
        } else if (i != 2) {
            ?? jl4Var = new jl4((byte) 1, context, this);
            jl4Var.setIsSingleCell(true);
            jl4Var.setViewType(2);
            frameLayout = jl4Var;
        } else {
            FrameLayout kd5Var = new kd5(context, null);
            kd5Var.setBackgroundColor(yle.v0(null, yle.Y6, false) & (-218103809));
            frameLayout = kd5Var;
        }
        return zt6.i(frameLayout, frameLayout, -1, -2);
    }
}

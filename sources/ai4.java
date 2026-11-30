// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ai4 extends qa9 {
    public final Context c;
    public final /* synthetic */ ci4 d;

    public ai4(ci4 ci4Var, Context context) {
        this.d = ci4Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override // xa9
    public final int b() {
        ci4 ci4Var = this.d;
        if (ci4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / ci4Var.s)) + (!ci4Var.O ? 1 : 0);
    }

    @Override // xa9
    public final int d(int i) {
        ci4 ci4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) ci4Var.f.size()) / ((float) ci4Var.s)))) ? 0 : 1;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        ci4 ci4Var = this.d;
        th4 th4Var = ci4Var.T;
        ArrayList arrayList = ci4Var.f;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / ci4Var.s);
                    byte b = ci4Var.s;
                    ((ul4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            ag3 ag3Var = (ag3) view;
            ag3Var.t2 = i != b() - 1;
            a77 a77Var = (a77) arrayList.get(i);
            boolean z = ag3Var.getMessage() != null && ag3Var.getMessage().e1() == a77Var.e1();
            ag3Var.P = ci4Var.q0;
            ag3Var.f0(a77.B0(a77Var.k), a77Var, a77Var.k.date, false, false);
            if (!ci4Var.p0.u()) {
                ag3Var.e0(false, z);
                return;
            }
            int e1 = a77Var.e1();
            th4Var.a = a77.B0(a77Var.k);
            th4Var.b = e1;
            ag3Var.e0(ci4Var.p0.d(th4Var), z);
            return;
        }
        dna dnaVar = (dna) view;
        dnaVar.setItemsCount(ci4Var.s);
        dnaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = ci4Var.s;
            if (i3 >= b2) {
                dnaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                a77 a77Var2 = (a77) arrayList.get(i4);
                dnaVar.c(i3, arrayList.indexOf(a77Var2), a77Var2);
                if (ci4Var.p0.u()) {
                    int e12 = a77Var2.e1();
                    th4Var.a = a77.B0(a77Var2.k);
                    th4Var.b = e12;
                    dnaVar.b(i3, ci4Var.p0.d(th4Var), true);
                } else {
                    dnaVar.b(i3, false, true);
                }
            } else {
                dnaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [oh4, ul4] */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        byte b = 0;
        Context context = this.c;
        if (i == 0) {
            dna dnaVar = new dna(context);
            Paint paint = new Paint();
            dnaVar.n = paint;
            dnaVar.s = wec.t0;
            dnaVar.r = true;
            paint.setColor(xrb.w0(null, xrb.Ci, false));
            dnaVar.b = new a77[6];
            dnaVar.a = new zma[6];
            dnaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                dnaVar.a[i2] = new zma(dnaVar, context);
                dnaVar.addView(dnaVar.a[i2]);
                dnaVar.a[i2].setVisibility(4);
                dnaVar.a[i2].setTag(Integer.valueOf(i2));
                dnaVar.a[i2].setOnClickListener(new cr8(dnaVar, (byte) 27));
                dnaVar.a[i2].setOnLongClickListener(new ys(dnaVar, (byte) 17));
            }
            dnaVar.setDelegate(new zh4(this, b));
            frameLayout = dnaVar;
        } else if (i != 2) {
            ?? oh4Var = new oh4((byte) 1, context, this);
            oh4Var.setIsSingleCell(true);
            oh4Var.setViewType(2);
            frameLayout = oh4Var;
        } else {
            FrameLayout p75Var = new p75(context, null);
            p75Var.setBackgroundColor(xrb.w0(null, xrb.e7, false) & (-218103809));
            frameLayout = p75Var;
        }
        return uv6.h(frameLayout, frameLayout, -1, -2);
    }
}

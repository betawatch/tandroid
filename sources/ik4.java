// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ik4 extends gf9 {
    public final Context c;
    public final /* synthetic */ kk4 d;

    public ik4(kk4 kk4Var, Context context) {
        this.d = kk4Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override // mf9
    public final int b() {
        kk4 kk4Var = this.d;
        if (kk4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / kk4Var.s)) + (!kk4Var.O ? 1 : 0);
    }

    @Override // mf9
    public final int d(int i) {
        kk4 kk4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) kk4Var.f.size()) / ((float) kk4Var.s)))) ? 0 : 1;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        kk4 kk4Var = this.d;
        ck4 ck4Var = kk4Var.T;
        ArrayList arrayList = kk4Var.f;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / kk4Var.s);
                    byte b = kk4Var.s;
                    ((bo4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            yh3 yh3Var = (yh3) view;
            yh3Var.s2 = i != b() - 1;
            pa7 pa7Var = (pa7) arrayList.get(i);
            boolean z = yh3Var.getMessage() != null && yh3Var.getMessage().f1() == pa7Var.f1();
            yh3Var.O = kk4Var.q0;
            yh3Var.d0(pa7.B0(pa7Var.k), pa7Var, pa7Var.k.date, false, false);
            if (!kk4Var.p0.x()) {
                yh3Var.c0(false, z);
                return;
            }
            int f1 = pa7Var.f1();
            ck4Var.a = pa7.B0(pa7Var.k);
            ck4Var.b = f1;
            yh3Var.c0(kk4Var.p0.e(ck4Var), z);
            return;
        }
        pra praVar = (pra) view;
        praVar.setItemsCount(kk4Var.s);
        praVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = kk4Var.s;
            if (i3 >= b2) {
                praVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                pa7 pa7Var2 = (pa7) arrayList.get(i4);
                praVar.c(i3, arrayList.indexOf(pa7Var2), pa7Var2);
                if (kk4Var.p0.x()) {
                    int f12 = pa7Var2.f1();
                    ck4Var.a = pa7.B0(pa7Var2.k);
                    ck4Var.b = f12;
                    praVar.b(i3, kk4Var.p0.e(ck4Var), true);
                } else {
                    praVar.b(i3, false, true);
                }
            } else {
                praVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [bo4, xj4] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        byte b = 0;
        Context context = this.c;
        if (i == 0) {
            pra praVar = new pra(context);
            Paint paint = new Paint();
            praVar.n = paint;
            praVar.s = njc.t0;
            praVar.r = true;
            paint.setColor(nwb.x0(null, nwb.Ai, false));
            praVar.b = new pa7[6];
            praVar.a = new mra[6];
            praVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                praVar.a[i2] = new mra(praVar, context);
                praVar.addView(praVar.a[i2]);
                praVar.a[i2].setVisibility(4);
                praVar.a[i2].setTag(Integer.valueOf(i2));
                praVar.a[i2].setOnClickListener(new lra(praVar, b));
                praVar.a[i2].setOnLongClickListener(new xt(praVar, (byte) 17));
            }
            praVar.setDelegate(new oo6(this));
            frameLayout = praVar;
        } else if (i != 2) {
            ?? xj4Var = new xj4((byte) 1, context, this);
            xj4Var.setIsSingleCell(true);
            xj4Var.setViewType(2);
            frameLayout = xj4Var;
        } else {
            FrameLayout bb5Var = new bb5(context, null);
            bb5Var.setBackgroundColor(nwb.x0(null, nwb.e7, false) & (-218103809));
            frameLayout = bb5Var;
        }
        return j07.h(frameLayout, frameLayout, -1, -2);
    }
}

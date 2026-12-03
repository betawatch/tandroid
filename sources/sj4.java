// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class sj4 extends lc9 {
    public final Context c;
    public final /* synthetic */ uj4 d;

    public sj4(uj4 uj4Var, Context context) {
        this.d = uj4Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // sc9
    public final int b() {
        uj4 uj4Var = this.d;
        if (uj4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / uj4Var.s)) + (!uj4Var.O ? 1 : 0);
    }

    @Override // sc9
    public final int d(int i) {
        uj4 uj4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) uj4Var.f.size()) / ((float) uj4Var.s)))) ? 0 : 1;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        uj4 uj4Var = this.d;
        mj4 mj4Var = uj4Var.T;
        ArrayList arrayList = uj4Var.f;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / uj4Var.s);
                    byte b = uj4Var.s;
                    ((ln4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            mh3 mh3Var = (mh3) view;
            mh3Var.t2 = i != b() - 1;
            t87 t87Var = (t87) arrayList.get(i);
            boolean z = mh3Var.getMessage() != null && mh3Var.getMessage().e1() == t87Var.e1();
            mh3Var.P = uj4Var.q0;
            mh3Var.f0(t87.B0(t87Var.k), t87Var, t87Var.k.date, false, false);
            if (!uj4Var.p0.x0()) {
                mh3Var.e0(false, z);
                return;
            }
            int e1 = t87Var.e1();
            mj4Var.a = t87.B0(t87Var.k);
            mj4Var.b = e1;
            mh3Var.e0(uj4Var.p0.f(mj4Var), z);
            return;
        }
        zoa zoaVar = (zoa) view;
        zoaVar.setItemsCount(uj4Var.s);
        zoaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = uj4Var.s;
            if (i3 >= b2) {
                zoaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                t87 t87Var2 = (t87) arrayList.get(i4);
                zoaVar.c(i3, arrayList.indexOf(t87Var2), t87Var2);
                if (uj4Var.p0.x0()) {
                    int e12 = t87Var2.e1();
                    mj4Var.a = t87.B0(t87Var2.k);
                    mj4Var.b = e12;
                    zoaVar.b(i3, uj4Var.p0.f(mj4Var), true);
                } else {
                    zoaVar.b(i3, false, true);
                }
            } else {
                zoaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [hj4, ln4] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            zoa zoaVar = new zoa(context);
            Paint paint = new Paint();
            zoaVar.n = paint;
            zoaVar.s = ygc.t0;
            zoaVar.r = true;
            paint.setColor(xtb.w0(null, xtb.Ci, false));
            zoaVar.b = new t87[6];
            zoaVar.a = new voa[6];
            zoaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                zoaVar.a[i2] = new voa(zoaVar, context);
                zoaVar.addView(zoaVar.a[i2]);
                zoaVar.a[i2].setVisibility(4);
                zoaVar.a[i2].setTag(Integer.valueOf(i2));
                zoaVar.a[i2].setOnClickListener(new xs8(zoaVar, (byte) 27));
                zoaVar.a[i2].setOnLongClickListener(new lt(zoaVar, (byte) 17));
            }
            zoaVar.setDelegate(new zo3(this, (byte) 2));
            frameLayout = zoaVar;
        } else if (i != 2) {
            ?? hj4Var = new hj4((byte) 1, context, this);
            hj4Var.setIsSingleCell(true);
            hj4Var.setViewType(2);
            frameLayout = hj4Var;
        } else {
            FrameLayout h95Var = new h95(context, null);
            h95Var.setBackgroundColor(xtb.w0(null, xtb.e7, false) & (-218103809));
            frameLayout = h95Var;
        }
        return ny6.h(frameLayout, frameLayout, -1, -2);
    }
}

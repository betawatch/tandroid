// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                    ((mn4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            nh3 nh3Var = (nh3) view;
            nh3Var.t2 = i != b() - 1;
            u87 u87Var = (u87) arrayList.get(i);
            boolean z = nh3Var.getMessage() != null && nh3Var.getMessage().f1() == u87Var.f1();
            nh3Var.P = uj4Var.q0;
            nh3Var.f0(u87.B0(u87Var.k), u87Var, u87Var.k.date, false, false);
            if (!uj4Var.p0.x0()) {
                nh3Var.e0(false, z);
                return;
            }
            int f1 = u87Var.f1();
            mj4Var.a = u87.B0(u87Var.k);
            mj4Var.b = f1;
            nh3Var.e0(uj4Var.p0.f(mj4Var), z);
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
                u87 u87Var2 = (u87) arrayList.get(i4);
                zoaVar.c(i3, arrayList.indexOf(u87Var2), u87Var2);
                if (uj4Var.p0.x0()) {
                    int f12 = u87Var2.f1();
                    mj4Var.a = u87.B0(u87Var2.k);
                    mj4Var.b = f12;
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
    /* JADX WARN: Type inference failed for: r7v10, types: [hj4, mn4] */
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
            paint.setColor(wtb.w0(null, wtb.Ci, false));
            zoaVar.b = new u87[6];
            zoaVar.a = new voa[6];
            zoaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                zoaVar.a[i2] = new voa(zoaVar, context);
                zoaVar.addView(zoaVar.a[i2]);
                zoaVar.a[i2].setVisibility(4);
                zoaVar.a[i2].setTag(Integer.valueOf(i2));
                zoaVar.a[i2].setOnClickListener(new xs8(zoaVar, (byte) 27));
                zoaVar.a[i2].setOnLongClickListener(new mt(zoaVar, (byte) 17));
            }
            zoaVar.setDelegate(new ap3(this, (byte) 2));
            frameLayout = zoaVar;
        } else if (i != 2) {
            ?? hj4Var = new hj4((byte) 1, context, this);
            hj4Var.setIsSingleCell(true);
            hj4Var.setViewType(2);
            frameLayout = hj4Var;
        } else {
            FrameLayout i95Var = new i95(context, null);
            i95Var.setBackgroundColor(wtb.w0(null, wtb.e7, false) & (-218103809));
            frameLayout = i95Var;
        }
        return x07.h(frameLayout, frameLayout, -1, -2);
    }
}

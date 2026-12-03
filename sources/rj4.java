// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rj4 extends kc9 {
    public final Context c;
    public final /* synthetic */ tj4 d;

    public rj4(tj4 tj4Var, Context context) {
        this.d = tj4Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override // rc9
    public final int b() {
        tj4 tj4Var = this.d;
        if (tj4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / tj4Var.s)) + (!tj4Var.O ? 1 : 0);
    }

    @Override // rc9
    public final int d(int i) {
        tj4 tj4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) tj4Var.f.size()) / ((float) tj4Var.s)))) ? 0 : 1;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        tj4 tj4Var = this.d;
        lj4 lj4Var = tj4Var.T;
        ArrayList arrayList = tj4Var.f;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / tj4Var.s);
                    byte b = tj4Var.s;
                    ((kn4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            mh3 mh3Var = (mh3) view;
            mh3Var.t2 = i != b() - 1;
            s87 s87Var = (s87) arrayList.get(i);
            boolean z = mh3Var.getMessage() != null && mh3Var.getMessage().e1() == s87Var.e1();
            mh3Var.P = tj4Var.q0;
            mh3Var.f0(s87.B0(s87Var.k), s87Var, s87Var.k.date, false, false);
            if (!tj4Var.p0.x0()) {
                mh3Var.e0(false, z);
                return;
            }
            int e1 = s87Var.e1();
            lj4Var.a = s87.B0(s87Var.k);
            lj4Var.b = e1;
            mh3Var.e0(tj4Var.p0.f(lj4Var), z);
            return;
        }
        yoa yoaVar = (yoa) view;
        yoaVar.setItemsCount(tj4Var.s);
        yoaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = tj4Var.s;
            if (i3 >= b2) {
                yoaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                s87 s87Var2 = (s87) arrayList.get(i4);
                yoaVar.c(i3, arrayList.indexOf(s87Var2), s87Var2);
                if (tj4Var.p0.x0()) {
                    int e12 = s87Var2.e1();
                    lj4Var.a = s87.B0(s87Var2.k);
                    lj4Var.b = e12;
                    yoaVar.b(i3, tj4Var.p0.f(lj4Var), true);
                } else {
                    yoaVar.b(i3, false, true);
                }
            } else {
                yoaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [gj4, kn4] */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            yoa yoaVar = new yoa(context);
            Paint paint = new Paint();
            yoaVar.n = paint;
            yoaVar.s = xgc.t0;
            yoaVar.r = true;
            paint.setColor(wtb.w0(null, wtb.Ci, false));
            yoaVar.b = new s87[6];
            yoaVar.a = new uoa[6];
            yoaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                yoaVar.a[i2] = new uoa(yoaVar, context);
                yoaVar.addView(yoaVar.a[i2]);
                yoaVar.a[i2].setVisibility(4);
                yoaVar.a[i2].setTag(Integer.valueOf(i2));
                yoaVar.a[i2].setOnClickListener(new ws8(yoaVar, (byte) 27));
                yoaVar.a[i2].setOnLongClickListener(new lt(yoaVar, (byte) 17));
            }
            yoaVar.setDelegate(new zo3(this, (byte) 2));
            frameLayout = yoaVar;
        } else if (i != 2) {
            ?? gj4Var = new gj4((byte) 1, context, this);
            gj4Var.setIsSingleCell(true);
            gj4Var.setViewType(2);
            frameLayout = gj4Var;
        } else {
            FrameLayout g95Var = new g95(context, null);
            g95Var.setBackgroundColor(wtb.w0(null, wtb.e7, false) & (-218103809));
            frameLayout = g95Var;
        }
        return my6.h(frameLayout, frameLayout, -1, -2);
    }
}

// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uk4 extends zf9 {
    public final Context c;
    public final /* synthetic */ wk4 d;

    public uk4(wk4 wk4Var, Context context) {
        this.d = wk4Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override // fg9
    public final int b() {
        wk4 wk4Var = this.d;
        if (wk4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / wk4Var.s)) + (!wk4Var.O ? 1 : 0);
    }

    @Override // fg9
    public final int d(int i) {
        wk4 wk4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) wk4Var.f.size()) / ((float) wk4Var.s)))) ? 0 : 1;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        wk4 wk4Var = this.d;
        ok4 ok4Var = wk4Var.T;
        ArrayList arrayList = wk4Var.f;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / wk4Var.s);
                    byte b = wk4Var.s;
                    ((oo4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            ji3 ji3Var = (ji3) view;
            ji3Var.s2 = i != b() - 1;
            xa7 xa7Var = (xa7) arrayList.get(i);
            boolean z = ji3Var.getMessage() != null && ji3Var.getMessage().f1() == xa7Var.f1();
            ji3Var.O = wk4Var.q0;
            ji3Var.d0(xa7.B0(xa7Var.k), xa7Var, xa7Var.k.date, false, false);
            if (!wk4Var.p0.u()) {
                ji3Var.c0(false, z);
                return;
            }
            int f1 = xa7Var.f1();
            ok4Var.a = xa7.B0(xa7Var.k);
            ok4Var.b = f1;
            ji3Var.c0(wk4Var.p0.b(ok4Var), z);
            return;
        }
        rsa rsaVar = (rsa) view;
        rsaVar.setItemsCount(wk4Var.s);
        rsaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = wk4Var.s;
            if (i3 >= b2) {
                rsaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                xa7 xa7Var2 = (xa7) arrayList.get(i4);
                rsaVar.c(i3, arrayList.indexOf(xa7Var2), xa7Var2);
                if (wk4Var.p0.u()) {
                    int f12 = xa7Var2.f1();
                    ok4Var.a = xa7.B0(xa7Var2.k);
                    ok4Var.b = f12;
                    rsaVar.b(i3, wk4Var.p0.b(ok4Var), true);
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
    /* JADX WARN: Type inference failed for: r7v10, types: [jk4, oo4] */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        byte b = 1;
        Context context = this.c;
        if (i == 0) {
            rsa rsaVar = new rsa(context);
            Paint paint = new Paint();
            rsaVar.n = paint;
            rsaVar.s = wkc.t0;
            rsaVar.r = true;
            paint.setColor(vxb.v0(null, vxb.ui, false));
            rsaVar.b = new xa7[6];
            rsaVar.a = new osa[6];
            rsaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                rsaVar.a[i2] = new osa(rsaVar, context);
                rsaVar.addView(rsaVar.a[i2]);
                rsaVar.a[i2].setVisibility(4);
                rsaVar.a[i2].setTag(Integer.valueOf(i2));
                rsaVar.a[i2].setOnClickListener(new jra(rsaVar, b));
                rsaVar.a[i2].setOnLongClickListener(new yt(rsaVar, (byte) 17));
            }
            rsaVar.setDelegate(new pd3(this, (byte) 5));
            frameLayout = rsaVar;
        } else if (i != 2) {
            ?? jk4Var = new jk4((byte) 1, context, this);
            jk4Var.setIsSingleCell(true);
            jk4Var.setViewType(2);
            frameLayout = jk4Var;
        } else {
            FrameLayout sb5Var = new sb5(context, null);
            sb5Var.setBackgroundColor(vxb.v0(null, vxb.Y6, false) & (-218103809));
            frameLayout = sb5Var;
        }
        return a37.h(frameLayout, frameLayout, -1, -2);
    }
}

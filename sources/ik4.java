// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ik4 extends xe9 {
    public final Context c;
    public final /* synthetic */ kk4 d;

    public ik4(kk4 kk4Var, Context context) {
        this.d = kk4Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // df9
    public final int b() {
        kk4 kk4Var = this.d;
        if (kk4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / kk4Var.s)) + (!kk4Var.O ? 1 : 0);
    }

    @Override // df9
    public final int d(int i) {
        kk4 kk4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) kk4Var.f.size()) / ((float) kk4Var.s)))) ? 0 : 1;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        kk4 kk4Var = this.d;
        ck4 ck4Var = kk4Var.T;
        ArrayList arrayList = kk4Var.f;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / kk4Var.s);
                    byte b = kk4Var.s;
                    ((ao4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            xh3 xh3Var = (xh3) view;
            xh3Var.s2 = i != b() - 1;
            ca7 ca7Var = (ca7) arrayList.get(i);
            boolean z = xh3Var.getMessage() != null && xh3Var.getMessage().f1() == ca7Var.f1();
            xh3Var.O = kk4Var.q0;
            xh3Var.d0(ca7.B0(ca7Var.k), ca7Var, ca7Var.k.date, false, false);
            if (!kk4Var.p0.U()) {
                xh3Var.c0(false, z);
                return;
            }
            int f1 = ca7Var.f1();
            ck4Var.a = ca7.B0(ca7Var.k);
            ck4Var.b = f1;
            xh3Var.c0(kk4Var.p0.e(ck4Var), z);
            return;
        }
        ira iraVar = (ira) view;
        iraVar.setItemsCount(kk4Var.s);
        iraVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = kk4Var.s;
            if (i3 >= b2) {
                iraVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                ca7 ca7Var2 = (ca7) arrayList.get(i4);
                iraVar.c(i3, arrayList.indexOf(ca7Var2), ca7Var2);
                if (kk4Var.p0.U()) {
                    int f12 = ca7Var2.f1();
                    ck4Var.a = ca7.B0(ca7Var2.k);
                    ck4Var.b = f12;
                    iraVar.b(i3, kk4Var.p0.e(ck4Var), true);
                } else {
                    iraVar.b(i3, false, true);
                }
            } else {
                iraVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [ao4, xj4] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        byte b = 2;
        Context context = this.c;
        if (i == 0) {
            ira iraVar = new ira(context);
            Paint paint = new Paint();
            iraVar.n = paint;
            iraVar.s = djc.t0;
            iraVar.r = true;
            paint.setColor(jwb.x0(null, jwb.Ai, false));
            iraVar.b = new ca7[6];
            iraVar.a = new fra[6];
            iraVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                iraVar.a[i2] = new fra(iraVar, context);
                iraVar.addView(iraVar.a[i2]);
                iraVar.a[i2].setVisibility(4);
                iraVar.a[i2].setTag(Integer.valueOf(i2));
                iraVar.a[i2].setOnClickListener(new opa(iraVar, b));
                iraVar.a[i2].setOnLongClickListener(new xt(iraVar, (byte) 17));
            }
            iraVar.setDelegate(new w64(this, (byte) 2));
            frameLayout = iraVar;
        } else if (i != 2) {
            ?? xj4Var = new xj4((byte) 1, context, this);
            xj4Var.setIsSingleCell(true);
            xj4Var.setViewType(2);
            frameLayout = xj4Var;
        } else {
            FrameLayout ab5Var = new ab5(context, null);
            ab5Var.setBackgroundColor(jwb.x0(null, jwb.e7, false) & (-218103809));
            frameLayout = ab5Var;
        }
        return xz6.h(frameLayout, frameLayout, -1, -2);
    }
}

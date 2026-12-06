// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ek4 extends be9 {
    public final Context c;
    public final /* synthetic */ gk4 d;

    public ek4(gk4 gk4Var, Context context) {
        this.d = gk4Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override // ie9
    public final int b() {
        gk4 gk4Var = this.d;
        if (gk4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / gk4Var.s)) + (!gk4Var.O ? 1 : 0);
    }

    @Override // ie9
    public final int d(int i) {
        gk4 gk4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) gk4Var.f.size()) / ((float) gk4Var.s)))) ? 0 : 1;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        gk4 gk4Var = this.d;
        yj4 yj4Var = gk4Var.T;
        ArrayList arrayList = gk4Var.f;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / gk4Var.s);
                    byte b = gk4Var.s;
                    ((wn4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            sh3 sh3Var = (sh3) view;
            sh3Var.s2 = i != b() - 1;
            k97 k97Var = (k97) arrayList.get(i);
            boolean z = sh3Var.getMessage() != null && sh3Var.getMessage().f1() == k97Var.f1();
            sh3Var.O = gk4Var.q0;
            sh3Var.e0(k97.B0(k97Var.k), k97Var, k97Var.k.date, false, false);
            if (!gk4Var.p0.v()) {
                sh3Var.d0(false, z);
                return;
            }
            int f1 = k97Var.f1();
            yj4Var.a = k97.B0(k97Var.k);
            yj4Var.b = f1;
            sh3Var.d0(gk4Var.p0.e(yj4Var), z);
            return;
        }
        tqa tqaVar = (tqa) view;
        tqaVar.setItemsCount(gk4Var.s);
        tqaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = gk4Var.s;
            if (i3 >= b2) {
                tqaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                k97 k97Var2 = (k97) arrayList.get(i4);
                tqaVar.c(i3, arrayList.indexOf(k97Var2), k97Var2);
                if (gk4Var.p0.v()) {
                    int f12 = k97Var2.f1();
                    yj4Var.a = k97.B0(k97Var2.k);
                    yj4Var.b = f12;
                    tqaVar.b(i3, gk4Var.p0.e(yj4Var), true);
                } else {
                    tqaVar.b(i3, false, true);
                }
            } else {
                tqaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [tj4, wn4] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            tqa tqaVar = new tqa(context);
            Paint paint = new Paint();
            tqaVar.n = paint;
            tqaVar.s = uic.t0;
            tqaVar.r = true;
            paint.setColor(svb.x0(null, svb.Ai, false));
            tqaVar.b = new k97[6];
            tqaVar.a = new pqa[6];
            tqaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                tqaVar.a[i2] = new pqa(tqaVar, context);
                tqaVar.addView(tqaVar.a[i2]);
                tqaVar.a[i2].setVisibility(4);
                tqaVar.a[i2].setTag(Integer.valueOf(i2));
                tqaVar.a[i2].setOnClickListener(new gu8(tqaVar, (byte) 28));
                tqaVar.a[i2].setOnLongClickListener(new rt(tqaVar, (byte) 17));
            }
            tqaVar.setDelegate(new in6(this));
            frameLayout = tqaVar;
        } else if (i != 2) {
            ?? tj4Var = new tj4((byte) 1, context, this);
            tj4Var.setIsSingleCell(true);
            tj4Var.setViewType(2);
            frameLayout = tj4Var;
        } else {
            FrameLayout w95Var = new w95(context, null);
            w95Var.setBackgroundColor(svb.x0(null, svb.e7, false) & (-218103809));
            frameLayout = w95Var;
        }
        return ez6.h(frameLayout, frameLayout, -1, -2);
    }
}

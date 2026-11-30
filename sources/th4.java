// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class th4 extends k99 {
    public final Context c;
    public final /* synthetic */ vh4 d;

    public th4(vh4 vh4Var, Context context) {
        this.d = vh4Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // r99
    public final int b() {
        vh4 vh4Var = this.d;
        if (vh4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / vh4Var.s)) + (!vh4Var.O ? 1 : 0);
    }

    @Override // r99
    public final int d(int i) {
        vh4 vh4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) vh4Var.f.size()) / ((float) vh4Var.s)))) ? 0 : 1;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        vh4 vh4Var = this.d;
        nh4 nh4Var = vh4Var.T;
        ArrayList arrayList = vh4Var.f;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / vh4Var.s);
                    byte b = vh4Var.s;
                    ((pl4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            xf3 xf3Var = (xf3) view;
            xf3Var.t2 = i != b() - 1;
            y57 y57Var = (y57) arrayList.get(i);
            boolean z = xf3Var.getMessage() != null && xf3Var.getMessage().e1() == y57Var.e1();
            xf3Var.P = vh4Var.q0;
            xf3Var.e0(y57.B0(y57Var.k), y57Var, y57Var.k.date, false, false);
            if (!vh4Var.p0.u()) {
                xf3Var.d0(false, z);
                return;
            }
            int e1 = y57Var.e1();
            nh4Var.a = y57.B0(y57Var.k);
            nh4Var.b = e1;
            xf3Var.d0(vh4Var.p0.d(nh4Var), z);
            return;
        }
        wla wlaVar = (wla) view;
        wlaVar.setItemsCount(vh4Var.s);
        wlaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = vh4Var.s;
            if (i3 >= b2) {
                wlaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                y57 y57Var2 = (y57) arrayList.get(i4);
                wlaVar.c(i3, arrayList.indexOf(y57Var2), y57Var2);
                if (vh4Var.p0.u()) {
                    int e12 = y57Var2.e1();
                    nh4Var.a = y57.B0(y57Var2.k);
                    nh4Var.b = e12;
                    wlaVar.b(i3, vh4Var.p0.d(nh4Var), true);
                } else {
                    wlaVar.b(i3, false, true);
                }
            } else {
                wlaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [ih4, pl4] */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            wla wlaVar = new wla(context);
            Paint paint = new Paint();
            wlaVar.n = paint;
            wlaVar.s = pdc.t0;
            wlaVar.r = true;
            paint.setColor(pqb.w0(null, pqb.Ci, false));
            wlaVar.b = new y57[6];
            wlaVar.a = new tla[6];
            wlaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                wlaVar.a[i2] = new tla(wlaVar, context);
                wlaVar.addView(wlaVar.a[i2]);
                wlaVar.a[i2].setVisibility(4);
                wlaVar.a[i2].setTag(Integer.valueOf(i2));
                wlaVar.a[i2].setOnClickListener(new up8(wlaVar, (byte) 27));
                wlaVar.a[i2].setOnLongClickListener(new ys(wlaVar, (byte) 17));
            }
            wlaVar.setDelegate(new t05(this));
            frameLayout = wlaVar;
        } else if (i != 2) {
            ?? ih4Var = new ih4((byte) 1, context, this);
            ih4Var.setIsSingleCell(true);
            ih4Var.setViewType(2);
            frameLayout = ih4Var;
        } else {
            FrameLayout m65Var = new m65(context, null);
            m65Var.setBackgroundColor(pqb.w0(null, pqb.e7, false) & (-218103809));
            frameLayout = m65Var;
        }
        return uv6.h(frameLayout, frameLayout, -1, -2);
    }
}

// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class di4 extends t99 {
    public final Context c;
    public final /* synthetic */ fi4 d;

    public di4(fi4 fi4Var, Context context) {
        this.d = fi4Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override // aa9
    public final int b() {
        fi4 fi4Var = this.d;
        if (fi4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / fi4Var.s)) + (!fi4Var.O ? 1 : 0);
    }

    @Override // aa9
    public final int d(int i) {
        fi4 fi4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) fi4Var.f.size()) / ((float) fi4Var.s)))) ? 0 : 1;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        fi4 fi4Var = this.d;
        wh4 wh4Var = fi4Var.T;
        ArrayList arrayList = fi4Var.f;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / fi4Var.s);
                    byte b = fi4Var.s;
                    ((xl4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            xg3 xg3Var = (xg3) view;
            xg3Var.t2 = i != b() - 1;
            s67 s67Var = (s67) arrayList.get(i);
            boolean z = xg3Var.getMessage() != null && xg3Var.getMessage().e1() == s67Var.e1();
            xg3Var.P = fi4Var.q0;
            xg3Var.f0(s67.B0(s67Var.k), s67Var, s67Var.k.date, false, false);
            if (!fi4Var.p0.u()) {
                xg3Var.e0(false, z);
                return;
            }
            int e1 = s67Var.e1();
            wh4Var.a = s67.B0(s67Var.k);
            wh4Var.b = e1;
            xg3Var.e0(fi4Var.p0.d(wh4Var), z);
            return;
        }
        ema emaVar = (ema) view;
        emaVar.setItemsCount(fi4Var.s);
        emaVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = fi4Var.s;
            if (i3 >= b2) {
                emaVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                s67 s67Var2 = (s67) arrayList.get(i4);
                emaVar.c(i3, arrayList.indexOf(s67Var2), s67Var2);
                if (fi4Var.p0.u()) {
                    int e12 = s67Var2.e1();
                    wh4Var.a = s67.B0(s67Var2.k);
                    wh4Var.b = e12;
                    emaVar.b(i3, fi4Var.p0.d(wh4Var), true);
                } else {
                    emaVar.b(i3, false, true);
                }
            } else {
                emaVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [rh4, xl4] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        byte b = 0;
        Context context = this.c;
        if (i == 0) {
            ema emaVar = new ema(context);
            Paint paint = new Paint();
            emaVar.n = paint;
            emaVar.s = aec.t0;
            emaVar.r = true;
            paint.setColor(brb.w0(null, brb.Ci, false));
            emaVar.b = new s67[6];
            emaVar.a = new bma[6];
            emaVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                emaVar.a[i2] = new bma(emaVar, context);
                emaVar.addView(emaVar.a[i2]);
                emaVar.a[i2].setVisibility(4);
                emaVar.a[i2].setTag(Integer.valueOf(i2));
                emaVar.a[i2].setOnClickListener(new ama(emaVar, b));
                emaVar.a[i2].setOnLongClickListener(new zt(emaVar, (byte) 17));
            }
            emaVar.setDelegate(new ci4(this, b));
            frameLayout = emaVar;
        } else if (i != 2) {
            ?? rh4Var = new rh4((byte) 1, context, this);
            rh4Var.setIsSingleCell(true);
            rh4Var.setViewType(2);
            frameLayout = rh4Var;
        } else {
            FrameLayout h75Var = new h75(context, null);
            h75Var.setBackgroundColor(brb.w0(null, brb.e7, false) & (-218103809));
            frameLayout = h75Var;
        }
        return ow6.h(frameLayout, frameLayout, -1, -2);
    }
}

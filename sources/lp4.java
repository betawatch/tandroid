// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lp4 extends on9 {
    public final Context c;
    public final /* synthetic */ np4 d;

    public lp4(np4 np4Var, Context context) {
        this.d = np4Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // un9
    public final int b() {
        np4 np4Var = this.d;
        if (np4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / np4Var.s)) + (!np4Var.R ? 1 : 0);
    }

    @Override // un9
    public final int d(int i) {
        np4 np4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) np4Var.f.size()) / ((float) np4Var.s)))) ? 0 : 1;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        np4 np4Var = this.d;
        fp4 fp4Var = np4Var.W;
        ArrayList arrayList = np4Var.f;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / np4Var.s);
                    byte b = np4Var.s;
                    ((ht4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            ul3 ul3Var = (ul3) view;
            ul3Var.w2 = i != b() - 1;
            hh7 hh7Var = (hh7) arrayList.get(i);
            boolean z = ul3Var.getMessage() != null && ul3Var.getMessage().i1() == hh7Var.i1();
            ul3Var.R = np4Var.t0;
            ul3Var.b0(hh7.E0(hh7Var.k), hh7Var, hh7Var.k.date, false, false);
            if (!np4Var.s0.z()) {
                ul3Var.a0(false, z);
                return;
            }
            int i1 = hh7Var.i1();
            fp4Var.a = hh7.E0(hh7Var.k);
            fp4Var.b = i1;
            ul3Var.a0(np4Var.s0.b(fp4Var), z);
            return;
        }
        x0b x0bVar = (x0b) view;
        x0bVar.setItemsCount(np4Var.s);
        x0bVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = np4Var.s;
            if (i3 >= b2) {
                x0bVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                hh7 hh7Var2 = (hh7) arrayList.get(i4);
                x0bVar.c(i3, arrayList.indexOf(hh7Var2), hh7Var2);
                if (np4Var.s0.z()) {
                    int i12 = hh7Var2.i1();
                    fp4Var.a = hh7.E0(hh7Var2.k);
                    fp4Var.b = i12;
                    x0bVar.b(i3, np4Var.s0.b(fp4Var), true);
                } else {
                    x0bVar.b(i3, false, true);
                }
            } else {
                x0bVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [ht4, zo4] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            x0b x0bVar = new x0b(context);
            Paint paint = new Paint();
            x0bVar.n = paint;
            x0bVar.s = aee.w0;
            x0bVar.r = true;
            paint.setColor(fqd.v0(null, fqd.ui, false));
            x0bVar.b = new hh7[6];
            x0bVar.a = new u0b[6];
            x0bVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                x0bVar.a[i2] = new u0b(x0bVar, context);
                x0bVar.addView(x0bVar.a[i2]);
                x0bVar.a[i2].setVisibility(4);
                x0bVar.a[i2].setTag(Integer.valueOf(i2));
                x0bVar.a[i2].setOnClickListener(new nsa(x0bVar, (byte) 4));
                x0bVar.a[i2].setOnLongClickListener(new yu(x0bVar, (byte) 18));
            }
            x0bVar.setDelegate(new vv6(this));
            frameLayout = x0bVar;
        } else if (i != 2) {
            ?? zo4Var = new zo4((byte) 1, context, this);
            zo4Var.setIsSingleCell(true);
            zo4Var.setViewType(2);
            frameLayout = zo4Var;
        } else {
            FrameLayout kh5Var = new kh5(context, null);
            kh5Var.setBackgroundColor(fqd.v0(null, fqd.Y6, false) & (-218103809));
            frameLayout = kh5Var;
        }
        return cz6.h(frameLayout, frameLayout, -1, -2);
    }
}

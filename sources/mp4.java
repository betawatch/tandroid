// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mp4 extends no9 {
    public final Context c;
    public final /* synthetic */ op4 d;

    public mp4(op4 op4Var, Context context) {
        this.d = op4Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // to9
    public final int b() {
        op4 op4Var = this.d;
        if (op4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / op4Var.s)) + (!op4Var.R ? 1 : 0);
    }

    @Override // to9
    public final int d(int i) {
        op4 op4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) op4Var.f.size()) / ((float) op4Var.s)))) ? 0 : 1;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        op4 op4Var = this.d;
        gp4 gp4Var = op4Var.W;
        ArrayList arrayList = op4Var.f;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / op4Var.s);
                    byte b = op4Var.s;
                    ((it4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            vl3 vl3Var = (vl3) view;
            vl3Var.w2 = i != b() - 1;
            vh7 vh7Var = (vh7) arrayList.get(i);
            boolean z = vl3Var.getMessage() != null && vl3Var.getMessage().i1() == vh7Var.i1();
            vl3Var.R = op4Var.t0;
            vl3Var.b0(vh7.E0(vh7Var.k), vh7Var, vh7Var.k.date, false, false);
            if (!op4Var.s0.z()) {
                vl3Var.a0(false, z);
                return;
            }
            int i1 = vh7Var.i1();
            gp4Var.a = vh7.E0(vh7Var.k);
            gp4Var.b = i1;
            vl3Var.a0(op4Var.s0.b(gp4Var), z);
            return;
        }
        w1b w1bVar = (w1b) view;
        w1bVar.setItemsCount(op4Var.s);
        w1bVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = op4Var.s;
            if (i3 >= b2) {
                w1bVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                vh7 vh7Var2 = (vh7) arrayList.get(i4);
                w1bVar.c(i3, arrayList.indexOf(vh7Var2), vh7Var2);
                if (op4Var.s0.z()) {
                    int i12 = vh7Var2.i1();
                    gp4Var.a = vh7.E0(vh7Var2.k);
                    gp4Var.b = i12;
                    w1bVar.b(i3, op4Var.s0.b(gp4Var), true);
                } else {
                    w1bVar.b(i3, false, true);
                }
            } else {
                w1bVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [ap4, it4] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            w1b w1bVar = new w1b(context);
            Paint paint = new Paint();
            w1bVar.n = paint;
            w1bVar.s = mfe.w0;
            w1bVar.r = true;
            paint.setColor(ord.v0(null, ord.ui, false));
            w1bVar.b = new vh7[6];
            w1bVar.a = new t1b[6];
            w1bVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                w1bVar.a[i2] = new t1b(w1bVar, context);
                w1bVar.addView(w1bVar.a[i2]);
                w1bVar.a[i2].setVisibility(4);
                w1bVar.a[i2].setTag(Integer.valueOf(i2));
                w1bVar.a[i2].setOnClickListener(new nta(w1bVar, (byte) 4));
                w1bVar.a[i2].setOnLongClickListener(new yu(w1bVar, (byte) 18));
            }
            w1bVar.setDelegate(new xv6(this));
            frameLayout = w1bVar;
        } else if (i != 2) {
            ?? ap4Var = new ap4((byte) 1, context, this);
            ap4Var.setIsSingleCell(true);
            ap4Var.setViewType(2);
            frameLayout = ap4Var;
        } else {
            FrameLayout mh5Var = new mh5(context, null);
            mh5Var.setBackgroundColor(ord.v0(null, ord.Y6, false) & (-218103809));
            frameLayout = mh5Var;
        }
        return qz6.h(frameLayout, frameLayout, -1, -2);
    }
}

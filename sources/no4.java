// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class no4 extends an9 {
    public final Context c;
    public final /* synthetic */ po4 d;

    public no4(po4 po4Var, Context context) {
        this.d = po4Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override // gn9
    public final int b() {
        po4 po4Var = this.d;
        if (po4Var.f.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(r0.size() / po4Var.s)) + (!po4Var.R ? 1 : 0);
    }

    @Override // gn9
    public final int d(int i) {
        po4 po4Var = this.d;
        return i < ((int) Math.ceil((double) (((float) po4Var.f.size()) / ((float) po4Var.s)))) ? 0 : 1;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        po4 po4Var = this.d;
        ho4 ho4Var = po4Var.W;
        ArrayList arrayList = po4Var.f;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0) {
            if (i2 != 3) {
                if (i2 == 1) {
                    int ceil = (int) Math.ceil(arrayList.size() / po4Var.s);
                    byte b = po4Var.s;
                    ((js4) view).w = b - ((ceil * b) - arrayList.size());
                    return;
                }
                return;
            }
            yk3 yk3Var = (yk3) view;
            yk3Var.v2 = i != b() - 1;
            ug7 ug7Var = (ug7) arrayList.get(i);
            boolean z = yk3Var.getMessage() != null && yk3Var.getMessage().f1() == ug7Var.f1();
            yk3Var.R = po4Var.t0;
            yk3Var.c0(ug7.B0(ug7Var.k), ug7Var, ug7Var.k.date, false, false);
            if (!po4Var.s0.k()) {
                yk3Var.b0(false, z);
                return;
            }
            int f1 = ug7Var.f1();
            ho4Var.a = ug7.B0(ug7Var.k);
            ho4Var.b = f1;
            yk3Var.b0(po4Var.s0.b(ho4Var), z);
            return;
        }
        q0b q0bVar = (q0b) view;
        q0bVar.setItemsCount(po4Var.s);
        q0bVar.setIsFirst(i == 0);
        int i3 = 0;
        while (true) {
            byte b2 = po4Var.s;
            if (i3 >= b2) {
                q0bVar.requestLayout();
                return;
            }
            int i4 = (b2 * i) + i3;
            if (i4 < arrayList.size()) {
                ug7 ug7Var2 = (ug7) arrayList.get(i4);
                q0bVar.c(i3, arrayList.indexOf(ug7Var2), ug7Var2);
                if (po4Var.s0.k()) {
                    int f12 = ug7Var2.f1();
                    ho4Var.a = ug7.B0(ug7Var2.k);
                    ho4Var.b = f12;
                    q0bVar.b(i3, po4Var.s0.b(ho4Var), true);
                } else {
                    q0bVar.b(i3, false, true);
                }
            } else {
                q0bVar.c(i3, i4, null);
            }
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [co4, js4] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        byte b = 2;
        Context context = this.c;
        if (i == 0) {
            q0b q0bVar = new q0b(context);
            Paint paint = new Paint();
            q0bVar.n = paint;
            q0bVar.s = ztc.w0;
            q0bVar.r = true;
            paint.setColor(j6c.v0(null, j6c.ui, false));
            q0bVar.b = new ug7[6];
            q0bVar.a = new n0b[6];
            q0bVar.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                q0bVar.a[i2] = new n0b(q0bVar, context);
                q0bVar.addView(q0bVar.a[i2]);
                q0bVar.a[i2].setVisibility(4);
                q0bVar.a[i2].setTag(Integer.valueOf(i2));
                q0bVar.a[i2].setOnClickListener(new wya(q0bVar, b));
                q0bVar.a[i2].setOnLongClickListener(new au(q0bVar, (byte) 18));
            }
            q0bVar.setDelegate(new ha5(this));
            frameLayout = q0bVar;
        } else if (i != 2) {
            ?? co4Var = new co4((byte) 1, context, this);
            co4Var.setIsSingleCell(true);
            co4Var.setViewType(2);
            frameLayout = co4Var;
        } else {
            FrameLayout og5Var = new og5(context, null);
            og5Var.setBackgroundColor(j6c.v0(null, j6c.Y6, false) & (-218103809));
            frameLayout = og5Var;
        }
        return ny6.g(frameLayout, frameLayout, -1, -2);
    }
}

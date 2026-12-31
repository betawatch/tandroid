// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hd0 extends rb9 {
    public final ArrayList i3;
    public final int j3;
    public int k3;
    public final xs l3;
    public gd0 m3;
    public final /* synthetic */ ld0 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd0(ld0 ld0Var, Activity activity) {
        super(activity, null);
        byte b;
        byte b2;
        this.n3 = ld0Var;
        this.i3 = new ArrayList();
        this.j3 = ws7.d3;
        this.k3 = -1;
        l86 l86Var = new l86();
        l86Var.i1(0);
        setLayoutManager(l86Var);
        int i = 0;
        while (true) {
            b = 2;
            b2 = 7;
            if (i >= 7) {
                break;
            }
            gd0 gd0Var = new gd0();
            int i2 = this.j3;
            this.j3 = i2 + 1;
            gd0Var.a = i2;
            int[] iArr = ld0.i0[i];
            gd0Var.c = iArr[0];
            gd0Var.d = iArr[1];
            gd0Var.e = iArr[2];
            gd0Var.f = iArr[3];
            this.i3.add(gd0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            gd0 gd0Var2 = new gd0();
            int i4 = this.j3;
            this.j3 = i4 + 1;
            gd0Var2.a = i4;
            int[] iArr2 = ld0.j0[i3];
            gd0Var2.c = iArr2[0];
            gd0Var2.d = iArr2[1];
            gd0Var2.e = 0;
            gd0Var2.f = 0;
            gd0Var2.b = true;
            this.i3.add(gd0Var2);
        }
        setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        setClipToPadding(false);
        this.j1 = true;
        setOnItemClickListener(new t(this, b2));
        xs xsVar = new xs(this, b);
        this.l3 = xsVar;
        setAdapter(xsVar);
        setOverScrollMode(1);
    }

    public final void I1(gd0 gd0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i3;
            if (i >= arrayList.size()) {
                this.m3 = gd0Var;
                this.k3 = 1;
                break;
            } else {
                if (((gd0) arrayList.get(i)).equals(gd0Var)) {
                    this.k3 = ((gd0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.l3.f();
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.l3.b();
        ld0 ld0Var = this.n3;
        ld0Var.S = size;
        if (size < pm.M(39.0f)) {
            ld0Var.S = pm.M(39.0f);
        } else if (ld0Var.S > pm.M(150.0f)) {
            ld0Var.S = pm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

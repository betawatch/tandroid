// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class md0 extends ch9 {
    public final ArrayList i3;
    public final int j3;
    public int k3;
    public final vs l3;
    public ld0 m3;
    public final /* synthetic */ qd0 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md0(qd0 qd0Var, Activity activity) {
        super(activity, null);
        byte b;
        byte b2;
        this.n3 = qd0Var;
        this.i3 = new ArrayList();
        this.j3 = ex7.d3;
        this.k3 = -1;
        xb6 xb6Var = new xb6();
        xb6Var.i1(0);
        setLayoutManager(xb6Var);
        int i = 0;
        while (true) {
            b = 7;
            b2 = 1;
            if (i >= 7) {
                break;
            }
            ld0 ld0Var = new ld0();
            int i2 = this.j3;
            this.j3 = i2 + 1;
            ld0Var.a = i2;
            int[] iArr = qd0.i0[i];
            ld0Var.c = iArr[0];
            ld0Var.d = iArr[1];
            ld0Var.e = iArr[2];
            ld0Var.f = iArr[3];
            this.i3.add(ld0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            ld0 ld0Var2 = new ld0();
            int i4 = this.j3;
            this.j3 = i4 + 1;
            ld0Var2.a = i4;
            int[] iArr2 = qd0.j0[i3];
            ld0Var2.c = iArr2[0];
            ld0Var2.d = iArr2[1];
            ld0Var2.e = 0;
            ld0Var2.f = 0;
            ld0Var2.b = true;
            this.i3.add(ld0Var2);
        }
        setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        setClipToPadding(false);
        this.j1 = true;
        setOnItemClickListener(new t(this, b));
        vs vsVar = new vs(this, b2);
        this.l3 = vsVar;
        setAdapter(vsVar);
        setOverScrollMode(1);
    }

    public final void I1(ld0 ld0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i3;
            if (i >= arrayList.size()) {
                this.m3 = ld0Var;
                this.k3 = 1;
                break;
            } else {
                if (((ld0) arrayList.get(i)).equals(ld0Var)) {
                    this.k3 = ((ld0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.l3.f();
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.l3.b();
        qd0 qd0Var = this.n3;
        qd0Var.S = size;
        if (size < nm.M(39.0f)) {
            qd0Var.S = nm.M(39.0f);
        } else if (qd0Var.S > nm.M(150.0f)) {
            qd0Var.S = nm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ce0 extends pn9 {
    public final ArrayList i3;
    public final int j3;
    public int k3;
    public final jt l3;
    public be0 m3;
    public final /* synthetic */ ge0 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce0(ge0 ge0Var, Activity activity) {
        super(activity, null);
        byte b;
        byte b2;
        this.n3 = ge0Var;
        this.i3 = new ArrayList();
        this.j3 = q28.d3;
        this.k3 = -1;
        vh6 vh6Var = new vh6();
        vh6Var.i1(0);
        setLayoutManager(vh6Var);
        int i = 0;
        while (true) {
            b = 7;
            b2 = 1;
            if (i >= 7) {
                break;
            }
            be0 be0Var = new be0();
            int i2 = this.j3;
            this.j3 = i2 + 1;
            be0Var.a = i2;
            int[] iArr = ge0.i0[i];
            be0Var.c = iArr[0];
            be0Var.d = iArr[1];
            be0Var.e = iArr[2];
            be0Var.f = iArr[3];
            this.i3.add(be0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            be0 be0Var2 = new be0();
            int i4 = this.j3;
            this.j3 = i4 + 1;
            be0Var2.a = i4;
            int[] iArr2 = ge0.j0[i3];
            be0Var2.c = iArr2[0];
            be0Var2.d = iArr2[1];
            be0Var2.e = 0;
            be0Var2.f = 0;
            be0Var2.b = true;
            this.i3.add(be0Var2);
        }
        setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        setClipToPadding(false);
        this.j1 = true;
        setOnItemClickListener(new t(this, b));
        jt jtVar = new jt(this, b2);
        this.l3 = jtVar;
        setAdapter(jtVar);
        setOverScrollMode(1);
    }

    public final void I1(be0 be0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i3;
            if (i >= arrayList.size()) {
                this.m3 = be0Var;
                this.k3 = 1;
                break;
            } else {
                if (((be0) arrayList.get(i)).equals(be0Var)) {
                    this.k3 = ((be0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.l3.f();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.l3.b();
        ge0 ge0Var = this.n3;
        ge0Var.S = size;
        if (size < an.M(39.0f)) {
            ge0Var.S = an.M(39.0f);
        } else if (ge0Var.S > an.M(150.0f)) {
            ge0Var.S = an.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

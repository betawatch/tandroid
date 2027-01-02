// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gd0 extends a89 {
    public final ArrayList i3;
    public final int j3;
    public int k3;
    public final xs l3;
    public fd0 m3;
    public final /* synthetic */ kd0 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd0(kd0 kd0Var, Activity activity) {
        super(activity, null);
        byte b;
        byte b2;
        this.n3 = kd0Var;
        this.i3 = new ArrayList();
        this.j3 = jq7.d3;
        this.k3 = -1;
        h66 h66Var = new h66();
        h66Var.i1(0);
        setLayoutManager(h66Var);
        int i = 0;
        while (true) {
            b = 2;
            b2 = 7;
            if (i >= 7) {
                break;
            }
            fd0 fd0Var = new fd0();
            int i2 = this.j3;
            this.j3 = i2 + 1;
            fd0Var.a = i2;
            int[] iArr = kd0.i0[i];
            fd0Var.c = iArr[0];
            fd0Var.d = iArr[1];
            fd0Var.e = iArr[2];
            fd0Var.f = iArr[3];
            this.i3.add(fd0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            fd0 fd0Var2 = new fd0();
            int i4 = this.j3;
            this.j3 = i4 + 1;
            fd0Var2.a = i4;
            int[] iArr2 = kd0.j0[i3];
            fd0Var2.c = iArr2[0];
            fd0Var2.d = iArr2[1];
            fd0Var2.e = 0;
            fd0Var2.f = 0;
            fd0Var2.b = true;
            this.i3.add(fd0Var2);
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

    public final void I1(fd0 fd0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i3;
            if (i >= arrayList.size()) {
                this.m3 = fd0Var;
                this.k3 = 1;
                break;
            } else {
                if (((fd0) arrayList.get(i)).equals(fd0Var)) {
                    this.k3 = ((fd0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.l3.f();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.l3.b();
        kd0 kd0Var = this.n3;
        kd0Var.S = size;
        if (size < pm.M(39.0f)) {
            kd0Var.S = pm.M(39.0f);
        } else if (kd0Var.S > pm.M(150.0f)) {
            kd0Var.S = pm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

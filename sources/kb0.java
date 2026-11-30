// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kb0 extends ra9 {
    public final ArrayList f3;
    public final int g3;
    public int h3;
    public final jr i3;
    public jb0 j3;
    public final /* synthetic */ ob0 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb0(ob0 ob0Var, Activity activity) {
        super(activity, null);
        byte b;
        this.k3 = ob0Var;
        this.f3 = new ArrayList();
        this.g3 = lq7.d3;
        this.h3 = -1;
        e76 e76Var = new e76();
        e76Var.i1(0);
        setLayoutManager(e76Var);
        int i = 0;
        while (true) {
            b = 1;
            if (i >= 7) {
                break;
            }
            jb0 jb0Var = new jb0();
            int i2 = this.g3;
            this.g3 = i2 + 1;
            jb0Var.a = i2;
            int[] iArr = ob0.d0[i];
            jb0Var.c = iArr[0];
            jb0Var.d = iArr[1];
            jb0Var.e = iArr[2];
            jb0Var.f = iArr[3];
            this.f3.add(jb0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            jb0 jb0Var2 = new jb0();
            int i4 = this.g3;
            this.g3 = i4 + 1;
            jb0Var2.a = i4;
            int[] iArr2 = ob0.e0[i3];
            jb0Var2.c = iArr2[0];
            jb0Var2.d = iArr2[1];
            jb0Var2.e = 0;
            jb0Var2.f = 0;
            jb0Var2.b = true;
            this.f3.add(jb0Var2);
        }
        setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 6));
        jr jrVar = new jr(this, b);
        this.i3 = jrVar;
        setAdapter(jrVar);
        setOverScrollMode(1);
    }

    public final void C1(jb0 jb0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3;
            if (i >= arrayList.size()) {
                this.j3 = jb0Var;
                this.h3 = 1;
                break;
            } else {
                if (((jb0) arrayList.get(i)).equals(jb0Var)) {
                    this.h3 = ((jb0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.i3.f();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.i3.b();
        ob0 ob0Var = this.k3;
        ob0Var.Q = size;
        if (size < hl.M(39.0f)) {
            ob0Var.Q = hl.M(39.0f);
        } else if (ob0Var.Q > hl.M(150.0f)) {
            ob0Var.Q = hl.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

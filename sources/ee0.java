// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ee0 extends uo9 {
    public final ArrayList i3;
    public final int j3;
    public int k3;
    public final lt l3;
    public de0 m3;
    public final /* synthetic */ ie0 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee0(ie0 ie0Var, Activity activity) {
        super(activity, null);
        byte b;
        byte b2;
        this.n3 = ie0Var;
        this.i3 = new ArrayList();
        this.j3 = j38.d3;
        this.k3 = -1;
        di6 di6Var = new di6();
        di6Var.i1(0);
        setLayoutManager(di6Var);
        int i = 0;
        while (true) {
            b = 7;
            b2 = 1;
            if (i >= 7) {
                break;
            }
            de0 de0Var = new de0();
            int i2 = this.j3;
            this.j3 = i2 + 1;
            de0Var.a = i2;
            int[] iArr = ie0.i0[i];
            de0Var.c = iArr[0];
            de0Var.d = iArr[1];
            de0Var.e = iArr[2];
            de0Var.f = iArr[3];
            this.i3.add(de0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            de0 de0Var2 = new de0();
            int i4 = this.j3;
            this.j3 = i4 + 1;
            de0Var2.a = i4;
            int[] iArr2 = ie0.j0[i3];
            de0Var2.c = iArr2[0];
            de0Var2.d = iArr2[1];
            de0Var2.e = 0;
            de0Var2.f = 0;
            de0Var2.b = true;
            this.i3.add(de0Var2);
        }
        setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        setClipToPadding(false);
        this.j1 = true;
        setOnItemClickListener(new t(this, b));
        lt ltVar = new lt(this, b2);
        this.l3 = ltVar;
        setAdapter(ltVar);
        setOverScrollMode(1);
    }

    public final void H1(de0 de0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i3;
            if (i >= arrayList.size()) {
                this.m3 = de0Var;
                this.k3 = 1;
                break;
            } else {
                if (((de0) arrayList.get(i)).equals(de0Var)) {
                    this.k3 = ((de0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.l3.f();
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.l3.b();
        ie0 ie0Var = this.n3;
        ie0Var.S = size;
        if (size < cn.M(39.0f)) {
            ie0Var.S = cn.M(39.0f);
        } else if (ie0Var.S > cn.M(150.0f)) {
            ie0Var.S = cn.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

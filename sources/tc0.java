// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tc0 extends ag9 {
    public final ArrayList g3;
    public final int h3;
    public int i3;
    public final js j3;
    public sc0 k3;
    public final /* synthetic */ xc0 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc0(xc0 xc0Var, Activity activity) {
        super(activity, null);
        byte b;
        this.l3 = xc0Var;
        this.g3 = new ArrayList();
        this.h3 = ov7.d3;
        this.i3 = -1;
        lb6 lb6Var = new lb6();
        lb6Var.i1(0);
        setLayoutManager(lb6Var);
        int i = 0;
        while (true) {
            b = 1;
            if (i >= 7) {
                break;
            }
            sc0 sc0Var = new sc0();
            int i2 = this.h3;
            this.h3 = i2 + 1;
            sc0Var.a = i2;
            int[] iArr = xc0.f0[i];
            sc0Var.c = iArr[0];
            sc0Var.d = iArr[1];
            sc0Var.e = iArr[2];
            sc0Var.f = iArr[3];
            this.g3.add(sc0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            sc0 sc0Var2 = new sc0();
            int i4 = this.h3;
            this.h3 = i4 + 1;
            sc0Var2.a = i4;
            int[] iArr2 = xc0.g0[i3];
            sc0Var2.c = iArr2[0];
            sc0Var2.d = iArr2[1];
            sc0Var2.e = 0;
            sc0Var2.f = 0;
            sc0Var2.b = true;
            this.g3.add(sc0Var2);
        }
        setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 6));
        js jsVar = new js(this, b);
        this.j3 = jsVar;
        setAdapter(jsVar);
        setOverScrollMode(1);
    }

    public final void G1(sc0 sc0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g3;
            if (i >= arrayList.size()) {
                this.k3 = sc0Var;
                this.i3 = 1;
                break;
            } else {
                if (((sc0) arrayList.get(i)).equals(sc0Var)) {
                    this.i3 = ((sc0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.j3.f();
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.j3.b();
        xc0 xc0Var = this.l3;
        xc0Var.P = size;
        if (size < bm.M(39.0f)) {
            xc0Var.P = bm.M(39.0f);
        } else if (xc0Var.P > bm.M(150.0f)) {
            xc0Var.P = bm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

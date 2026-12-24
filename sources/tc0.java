// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tc0 extends bi9 {
    public final ArrayList f3;
    public final int g3;
    public int h3;
    public final js i3;
    public sc0 j3;
    public final /* synthetic */ xc0 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc0(xc0 xc0Var, Activity activity) {
        super(activity, null);
        byte b;
        this.k3 = xc0Var;
        this.f3 = new ArrayList();
        this.g3 = xw7.d3;
        this.h3 = -1;
        cc6 cc6Var = new cc6();
        cc6Var.i1(0);
        setLayoutManager(cc6Var);
        int i = 0;
        while (true) {
            b = 1;
            if (i >= 7) {
                break;
            }
            sc0 sc0Var = new sc0();
            int i2 = this.g3;
            this.g3 = i2 + 1;
            sc0Var.a = i2;
            int[] iArr = xc0.f0[i];
            sc0Var.c = iArr[0];
            sc0Var.d = iArr[1];
            sc0Var.e = iArr[2];
            sc0Var.f = iArr[3];
            this.f3.add(sc0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            sc0 sc0Var2 = new sc0();
            int i4 = this.g3;
            this.g3 = i4 + 1;
            sc0Var2.a = i4;
            int[] iArr2 = xc0.g0[i3];
            sc0Var2.c = iArr2[0];
            sc0Var2.d = iArr2[1];
            sc0Var2.e = 0;
            sc0Var2.f = 0;
            sc0Var2.b = true;
            this.f3.add(sc0Var2);
        }
        setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 6));
        js jsVar = new js(this, b);
        this.i3 = jsVar;
        setAdapter(jsVar);
        setOverScrollMode(1);
    }

    public final void H1(sc0 sc0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3;
            if (i >= arrayList.size()) {
                this.j3 = sc0Var;
                this.h3 = 1;
                break;
            } else {
                if (((sc0) arrayList.get(i)).equals(sc0Var)) {
                    this.h3 = ((sc0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.i3.f();
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.i3.b();
        xc0 xc0Var = this.k3;
        xc0Var.P = size;
        if (size < bm.M(39.0f)) {
            xc0Var.P = bm.M(39.0f);
        } else if (xc0Var.P > bm.M(150.0f)) {
            xc0Var.P = bm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

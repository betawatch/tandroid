// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hc0 extends lc9 {
    public final ArrayList f3;
    public final int g3;
    public int h3;
    public final vr i3;
    public gc0 j3;
    public final /* synthetic */ lc0 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc0(lc0 lc0Var, Activity activity) {
        super(activity, null);
        byte b;
        this.k3 = lc0Var;
        this.f3 = new ArrayList();
        this.g3 = ds7.d3;
        this.h3 = -1;
        u86 u86Var = new u86();
        u86Var.i1(0);
        setLayoutManager(u86Var);
        int i = 0;
        while (true) {
            b = 1;
            if (i >= 7) {
                break;
            }
            gc0 gc0Var = new gc0();
            int i2 = this.g3;
            this.g3 = i2 + 1;
            gc0Var.a = i2;
            int[] iArr = lc0.d0[i];
            gc0Var.c = iArr[0];
            gc0Var.d = iArr[1];
            gc0Var.e = iArr[2];
            gc0Var.f = iArr[3];
            this.f3.add(gc0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            gc0 gc0Var2 = new gc0();
            int i4 = this.g3;
            this.g3 = i4 + 1;
            gc0Var2.a = i4;
            int[] iArr2 = lc0.e0[i3];
            gc0Var2.c = iArr2[0];
            gc0Var2.d = iArr2[1];
            gc0Var2.e = 0;
            gc0Var2.f = 0;
            gc0Var2.b = true;
            this.f3.add(gc0Var2);
        }
        setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 6));
        vr vrVar = new vr(this, b);
        this.i3 = vrVar;
        setAdapter(vrVar);
        setOverScrollMode(1);
    }

    public final void G1(gc0 gc0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3;
            if (i >= arrayList.size()) {
                this.j3 = gc0Var;
                this.h3 = 1;
                break;
            } else {
                if (((gc0) arrayList.get(i)).equals(gc0Var)) {
                    this.h3 = ((gc0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.i3.f();
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.i3.b();
        lc0 lc0Var = this.k3;
        lc0Var.Q = size;
        if (size < ol.M(39.0f)) {
            lc0Var.Q = ol.M(39.0f);
        } else if (lc0Var.Q > ol.M(150.0f)) {
            lc0Var.Q = ol.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

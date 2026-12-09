// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sc0 extends hf9 {
    public final ArrayList g3;
    public final int h3;
    public int i3;
    public final is j3;
    public rc0 k3;
    public final /* synthetic */ wc0 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc0(wc0 wc0Var, Activity activity) {
        super(activity, null);
        byte b;
        this.l3 = wc0Var;
        this.g3 = new ArrayList();
        this.h3 = dv7.d3;
        this.i3 = -1;
        ra6 ra6Var = new ra6();
        ra6Var.i1(0);
        setLayoutManager(ra6Var);
        int i = 0;
        while (true) {
            b = 1;
            if (i >= 7) {
                break;
            }
            rc0 rc0Var = new rc0();
            int i2 = this.h3;
            this.h3 = i2 + 1;
            rc0Var.a = i2;
            int[] iArr = wc0.d0[i];
            rc0Var.c = iArr[0];
            rc0Var.d = iArr[1];
            rc0Var.e = iArr[2];
            rc0Var.f = iArr[3];
            this.g3.add(rc0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            rc0 rc0Var2 = new rc0();
            int i4 = this.h3;
            this.h3 = i4 + 1;
            rc0Var2.a = i4;
            int[] iArr2 = wc0.e0[i3];
            rc0Var2.c = iArr2[0];
            rc0Var2.d = iArr2[1];
            rc0Var2.e = 0;
            rc0Var2.f = 0;
            rc0Var2.b = true;
            this.g3.add(rc0Var2);
        }
        setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 6));
        is isVar = new is(this, b);
        this.j3 = isVar;
        setAdapter(isVar);
        setOverScrollMode(1);
    }

    public final void G1(rc0 rc0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g3;
            if (i >= arrayList.size()) {
                this.k3 = rc0Var;
                this.i3 = 1;
                break;
            } else {
                if (((rc0) arrayList.get(i)).equals(rc0Var)) {
                    this.i3 = ((rc0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.j3.f();
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.j3.b();
        wc0 wc0Var = this.l3;
        wc0Var.Q = size;
        if (size < bm.M(39.0f)) {
            wc0Var.Q = bm.M(39.0f);
        } else if (wc0Var.Q > bm.M(150.0f)) {
            wc0Var.Q = bm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

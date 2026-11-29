// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kc0 extends u99 {
    public final ArrayList f3;
    public final int g3;
    public int h3;
    public final js i3;
    public jc0 j3;
    public final /* synthetic */ oc0 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc0(oc0 oc0Var, Activity activity) {
        super(activity, null);
        byte b;
        byte b2;
        this.k3 = oc0Var;
        this.f3 = new ArrayList();
        this.g3 = op7.d3;
        this.h3 = -1;
        v66 v66Var = new v66();
        v66Var.i1(0);
        setLayoutManager(v66Var);
        int i = 0;
        while (true) {
            b = 7;
            b2 = 1;
            if (i >= 7) {
                break;
            }
            jc0 jc0Var = new jc0();
            int i2 = this.g3;
            this.g3 = i2 + 1;
            jc0Var.a = i2;
            int[] iArr = oc0.d0[i];
            jc0Var.c = iArr[0];
            jc0Var.d = iArr[1];
            jc0Var.e = iArr[2];
            jc0Var.f = iArr[3];
            this.f3.add(jc0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            jc0 jc0Var2 = new jc0();
            int i4 = this.g3;
            this.g3 = i4 + 1;
            jc0Var2.a = i4;
            int[] iArr2 = oc0.e0[i3];
            jc0Var2.c = iArr2[0];
            jc0Var2.d = iArr2[1];
            jc0Var2.e = 0;
            jc0Var2.f = 0;
            jc0Var2.b = true;
            this.f3.add(jc0Var2);
        }
        setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, b));
        js jsVar = new js(this, b2);
        this.i3 = jsVar;
        setAdapter(jsVar);
        setOverScrollMode(1);
    }

    public final void B1(jc0 jc0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3;
            if (i >= arrayList.size()) {
                this.j3 = jc0Var;
                this.h3 = 1;
                break;
            } else {
                if (((jc0) arrayList.get(i)).equals(jc0Var)) {
                    this.h3 = ((jc0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.i3.f();
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.i3.b();
        oc0 oc0Var = this.k3;
        oc0Var.Q = size;
        if (size < hm.L(39.0f)) {
            oc0Var.Q = hm.L(39.0f);
        } else if (oc0Var.Q > hm.L(150.0f)) {
            oc0Var.Q = hm.L(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

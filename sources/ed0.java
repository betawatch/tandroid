// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ed0 extends bn9 {
    public final ArrayList j3;
    public final int k3;
    public int l3;
    public final ks m3;
    public dd0 n3;
    public final /* synthetic */ id0 o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed0(id0 id0Var, Activity activity) {
        super(activity, null);
        byte b;
        this.o3 = id0Var;
        this.j3 = new ArrayList();
        this.k3 = v18.d3;
        this.l3 = -1;
        ug6 ug6Var = new ug6();
        ug6Var.i1(0);
        setLayoutManager(ug6Var);
        int i = 0;
        while (true) {
            b = 1;
            if (i >= 7) {
                break;
            }
            dd0 dd0Var = new dd0();
            int i2 = this.k3;
            this.k3 = i2 + 1;
            dd0Var.a = i2;
            int[] iArr = id0.i0[i];
            dd0Var.c = iArr[0];
            dd0Var.d = iArr[1];
            dd0Var.e = iArr[2];
            dd0Var.f = iArr[3];
            this.j3.add(dd0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            dd0 dd0Var2 = new dd0();
            int i4 = this.k3;
            this.k3 = i4 + 1;
            dd0Var2.a = i4;
            int[] iArr2 = id0.j0[i3];
            dd0Var2.c = iArr2[0];
            dd0Var2.d = iArr2[1];
            dd0Var2.e = 0;
            dd0Var2.f = 0;
            dd0Var2.b = true;
            this.j3.add(dd0Var2);
        }
        setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        setClipToPadding(false);
        this.j1 = true;
        setOnItemClickListener(new t(this, (byte) 6));
        ks ksVar = new ks(this, b);
        this.m3 = ksVar;
        setAdapter(ksVar);
        setOverScrollMode(1);
    }

    public final void G1(dd0 dd0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j3;
            if (i >= arrayList.size()) {
                this.n3 = dd0Var;
                this.l3 = 1;
                break;
            } else {
                if (((dd0) arrayList.get(i)).equals(dd0Var)) {
                    this.l3 = ((dd0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.m3.f();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.m3.b();
        id0 id0Var = this.o3;
        id0Var.S = size;
        if (size < cm.M(39.0f)) {
            id0Var.S = cm.M(39.0f);
        } else if (id0Var.S > cm.M(150.0f)) {
            id0Var.S = cm.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

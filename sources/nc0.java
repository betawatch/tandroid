// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nc0 extends ce9 {
    public final ArrayList g3;
    public final int h3;
    public int i3;
    public final bs j3;
    public mc0 k3;
    public final /* synthetic */ rc0 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc0(rc0 rc0Var, Activity activity) {
        super(activity, null);
        byte b;
        this.l3 = rc0Var;
        this.g3 = new ArrayList();
        this.h3 = yt7.d3;
        this.i3 = -1;
        l96 l96Var = new l96();
        l96Var.i1(0);
        setLayoutManager(l96Var);
        int i = 0;
        while (true) {
            b = 1;
            if (i >= 7) {
                break;
            }
            mc0 mc0Var = new mc0();
            int i2 = this.h3;
            this.h3 = i2 + 1;
            mc0Var.a = i2;
            int[] iArr = rc0.d0[i];
            mc0Var.c = iArr[0];
            mc0Var.d = iArr[1];
            mc0Var.e = iArr[2];
            mc0Var.f = iArr[3];
            this.g3.add(mc0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            mc0 mc0Var2 = new mc0();
            int i4 = this.h3;
            this.h3 = i4 + 1;
            mc0Var2.a = i4;
            int[] iArr2 = rc0.e0[i3];
            mc0Var2.c = iArr2[0];
            mc0Var2.d = iArr2[1];
            mc0Var2.e = 0;
            mc0Var2.f = 0;
            mc0Var2.b = true;
            this.g3.add(mc0Var2);
        }
        setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 6));
        bs bsVar = new bs(this, b);
        this.j3 = bsVar;
        setAdapter(bsVar);
        setOverScrollMode(1);
    }

    public final void G1(mc0 mc0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g3;
            if (i >= arrayList.size()) {
                this.k3 = mc0Var;
                this.i3 = 1;
                break;
            } else {
                if (((mc0) arrayList.get(i)).equals(mc0Var)) {
                    this.i3 = ((mc0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.j3.f();
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.j3.b();
        rc0 rc0Var = this.l3;
        rc0Var.Q = size;
        if (size < ul.M(39.0f)) {
            rc0Var.Q = ul.M(39.0f);
        } else if (rc0Var.Q > ul.M(150.0f)) {
            rc0Var.Q = ul.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}

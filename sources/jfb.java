// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jfb extends m28 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ zkb d;
    public final /* synthetic */ g83 e;
    public final /* synthetic */ pkb f;

    public jfb(pkb pkbVar, Context context, zkb zkbVar, g83 g83Var) {
        this.f = pkbVar;
        this.c = context;
        this.d = zkbVar;
        this.e = g83Var;
    }

    @Override // m28
    public final void a(wqc wqcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        wqcVar.removeView(frameLayout);
        ie8 ie8Var = (ie8) frameLayout.getChildAt(0);
        bm.E2(ie8Var);
        this.f.Q0.add(ie8Var);
    }

    @Override // m28
    public final int b() {
        pkb pkbVar = this.f;
        ArrayList arrayList = pkbVar.y0;
        return arrayList != null ? arrayList.size() : pkbVar.B0.size();
    }

    @Override // m28
    public final Object e(wqc wqcVar, int i) {
        ie8 ifbVar;
        Context context = this.c;
        pkb pkbVar = this.f;
        kfb kfbVar = new kfb(pkbVar, context);
        ArrayList arrayList = pkbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        zkb zkbVar = this.d;
        if (isEmpty) {
            ifbVar = new ifb(this, this.c, zkbVar, pkbVar.I0, this.e);
        } else {
            ifbVar = (ie8) arrayList.remove(0);
            ifbVar.O0.a.getImageReceiver().v0(true, true);
            if (ifbVar.E1 != null) {
                ifbVar.B1.y1();
                ifbVar.B1.setAlpha(1.0f - ifbVar.D3);
            }
            nc9 nc9Var = ifbVar.F1;
            if (nc9Var != null) {
                nc9Var.k();
            }
            nc9 nc9Var2 = ifbVar.R2;
            if (nc9Var2 != null) {
                nc9Var2.k();
            }
            r rVar = ifbVar.j2;
            if (rVar != null) {
                bm.E2(rVar);
                ifbVar.j2.m();
                ifbVar.j2 = null;
            }
            ifbVar.setActive(false);
            ifbVar.setIsVisible(false);
            ifbVar.l2 = false;
            ifbVar.o2.e(false, 0.0f);
            ifbVar.L0 = null;
            ifbVar.I2 = false;
            ifbVar.Z();
        }
        kfbVar.a = ifbVar;
        ifbVar.setAccount(pkbVar.z0);
        ifbVar.setDelegate(pkbVar.C0);
        ifbVar.setLongpressed(zkbVar.a1);
        kfbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = pkbVar.y0;
        if (arrayList2 != null) {
            if (zkbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            kfbVar.c = arrayList3;
            keb kebVar = zkbVar.O0;
            if ((kebVar instanceof feb) || (kebVar instanceof meb)) {
                pa7 f = kebVar.f(((Integer) arrayList3.get(0)).intValue());
                kfbVar.b = f == null ? pkbVar.x0 : pa7.B0(f.k);
            } else {
                kfbVar.b = pkbVar.x0;
            }
        } else {
            kfbVar.c = null;
            kfbVar.b = ((Long) pkbVar.B0.get(i)).longValue();
        }
        kfbVar.addView(ifbVar);
        ifbVar.requestLayout();
        wqcVar.addView(kfbVar);
        return kfbVar;
    }

    @Override // m28
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

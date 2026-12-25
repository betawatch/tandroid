// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class npb extends na8 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ nvb d;
    public final /* synthetic */ ab3 e;
    public final /* synthetic */ dvb f;

    public npb(dvb dvbVar, Context context, nvb nvbVar, ab3 ab3Var) {
        this.f = dvbVar;
        this.c = context;
        this.d = nvbVar;
        this.e = ab3Var;
    }

    @Override // na8
    public final void a(y3d y3dVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        y3dVar.removeView(frameLayout);
        jm8 jm8Var = (jm8) frameLayout.getChildAt(0);
        cn.F2(jm8Var);
        this.f.T0.add(jm8Var);
    }

    @Override // na8
    public final int b() {
        dvb dvbVar = this.f;
        ArrayList arrayList = dvbVar.B0;
        return arrayList != null ? arrayList.size() : dvbVar.E0.size();
    }

    @Override // na8
    public final Object e(y3d y3dVar, int i) {
        jm8 mpbVar;
        Context context = this.c;
        dvb dvbVar = this.f;
        opb opbVar = new opb(dvbVar, context);
        ArrayList arrayList = dvbVar.T0;
        boolean isEmpty = arrayList.isEmpty();
        nvb nvbVar = this.d;
        if (isEmpty) {
            mpbVar = new mpb(this, this.c, nvbVar, dvbVar.L0, this.e);
        } else {
            mpbVar = (jm8) arrayList.remove(0);
            mpbVar.S0.a.getImageReceiver().u0(true, true);
            if (mpbVar.I1 != null) {
                mpbVar.F1.F1();
                mpbVar.F1.setAlpha(1.0f - mpbVar.H3);
            }
            bl9 bl9Var = mpbVar.J1;
            if (bl9Var != null) {
                bl9Var.k();
            }
            bl9 bl9Var2 = mpbVar.V2;
            if (bl9Var2 != null) {
                bl9Var2.k();
            }
            s sVar = mpbVar.n2;
            if (sVar != null) {
                cn.F2(sVar);
                mpbVar.n2.v();
                mpbVar.n2 = null;
            }
            mpbVar.setActive(false);
            mpbVar.setIsVisible(false);
            mpbVar.p2 = false;
            mpbVar.s2.f(false, 0.0f);
            mpbVar.P0 = null;
            mpbVar.M2 = false;
            mpbVar.Z();
        }
        opbVar.a = mpbVar;
        mpbVar.setAccount(dvbVar.C0);
        mpbVar.setDelegate(dvbVar.F0);
        mpbVar.setLongpressed(nvbVar.d1);
        opbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = dvbVar.B0;
        if (arrayList2 != null) {
            if (nvbVar.U0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            opbVar.c = arrayList3;
            nob nobVar = nvbVar.R0;
            if ((nobVar instanceof iob) || (nobVar instanceof pob)) {
                qh7 f = nobVar.f(((Integer) arrayList3.get(0)).intValue());
                opbVar.b = f == null ? dvbVar.A0 : qh7.E0(f.k);
            } else {
                opbVar.b = dvbVar.A0;
            }
        } else {
            opbVar.c = null;
            opbVar.b = ((Long) dvbVar.E0.get(i)).longValue();
        }
        opbVar.addView(mpbVar);
        mpbVar.requestLayout();
        y3dVar.addView(opbVar);
        return opbVar;
    }

    @Override // na8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

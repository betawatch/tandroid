// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gpb extends ia8 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ gvb d;
    public final /* synthetic */ ta3 e;
    public final /* synthetic */ wub f;

    public gpb(wub wubVar, Context context, gvb gvbVar, ta3 ta3Var) {
        this.f = wubVar;
        this.c = context;
        this.d = gvbVar;
        this.e = ta3Var;
    }

    @Override // ia8
    public final void a(ane aneVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        aneVar.removeView(frameLayout);
        fm8 fm8Var = (fm8) frameLayout.getChildAt(0);
        an.F2(fm8Var);
        this.f.T0.add(fm8Var);
    }

    @Override // ia8
    public final int b() {
        wub wubVar = this.f;
        ArrayList arrayList = wubVar.B0;
        return arrayList != null ? arrayList.size() : wubVar.E0.size();
    }

    @Override // ia8
    public final Object e(ane aneVar, int i) {
        fm8 fpbVar;
        Context context = this.c;
        wub wubVar = this.f;
        hpb hpbVar = new hpb(wubVar, context);
        ArrayList arrayList = wubVar.T0;
        boolean isEmpty = arrayList.isEmpty();
        gvb gvbVar = this.d;
        if (isEmpty) {
            fpbVar = new fpb(this, this.c, gvbVar, wubVar.L0, this.e);
        } else {
            fpbVar = (fm8) arrayList.remove(0);
            fpbVar.S0.a.getImageReceiver().u0(true, true);
            if (fpbVar.I1 != null) {
                fpbVar.F1.F1();
                fpbVar.F1.setAlpha(1.0f - fpbVar.H3);
            }
            wk9 wk9Var = fpbVar.J1;
            if (wk9Var != null) {
                wk9Var.k();
            }
            wk9 wk9Var2 = fpbVar.V2;
            if (wk9Var2 != null) {
                wk9Var2.k();
            }
            s sVar = fpbVar.n2;
            if (sVar != null) {
                an.F2(sVar);
                fpbVar.n2.v();
                fpbVar.n2 = null;
            }
            fpbVar.setActive(false);
            fpbVar.setIsVisible(false);
            fpbVar.p2 = false;
            fpbVar.s2.f(false, 0.0f);
            fpbVar.P0 = null;
            fpbVar.M2 = false;
            fpbVar.Z();
        }
        hpbVar.a = fpbVar;
        fpbVar.setAccount(wubVar.C0);
        fpbVar.setDelegate(wubVar.F0);
        fpbVar.setLongpressed(gvbVar.d1);
        hpbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = wubVar.B0;
        if (arrayList2 != null) {
            if (gvbVar.U0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            hpbVar.c = arrayList3;
            gob gobVar = gvbVar.R0;
            if ((gobVar instanceof bob) || (gobVar instanceof iob)) {
                hh7 f = gobVar.f(((Integer) arrayList3.get(0)).intValue());
                hpbVar.b = f == null ? wubVar.A0 : hh7.E0(f.k);
            } else {
                hpbVar.b = wubVar.A0;
            }
        } else {
            hpbVar.c = null;
            hpbVar.b = ((Long) wubVar.E0.get(i)).longValue();
        }
        hpbVar.addView(fpbVar);
        fpbVar.requestLayout();
        aneVar.addView(hpbVar);
        return hpbVar;
    }

    @Override // ia8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

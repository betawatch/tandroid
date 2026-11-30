// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class k9b extends rw7 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ cfb d;
    public final /* synthetic */ g63 e;
    public final /* synthetic */ seb f;

    public k9b(seb sebVar, Context context, cfb cfbVar, g63 g63Var) {
        this.f = sebVar;
        this.c = context;
        this.d = cfbVar;
        this.e = g63Var;
    }

    @Override // rw7
    public final void a(wkc wkcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        wkcVar.removeView(frameLayout);
        m88 m88Var = (m88) frameLayout.getChildAt(0);
        gl.C2(m88Var);
        this.f.Q0.add(m88Var);
    }

    @Override // rw7
    public final int b() {
        seb sebVar = this.f;
        ArrayList arrayList = sebVar.y0;
        return arrayList != null ? arrayList.size() : sebVar.B0.size();
    }

    @Override // rw7
    public final Object e(wkc wkcVar, int i) {
        m88 j9bVar;
        Context context = this.c;
        seb sebVar = this.f;
        l9b l9bVar = new l9b(sebVar, context);
        ArrayList arrayList = sebVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        cfb cfbVar = this.d;
        if (isEmpty) {
            j9bVar = new j9b(this, this.c, cfbVar, sebVar.I0, this.e);
        } else {
            j9bVar = (m88) arrayList.remove(0);
            j9bVar.Y0.a.getImageReceiver().v0(true, true);
            if (j9bVar.O1 != null) {
                j9bVar.L1.z1();
                j9bVar.L1.setAlpha(1.0f - j9bVar.N3);
            }
            q69 q69Var = j9bVar.P1;
            if (q69Var != null) {
                q69Var.k();
            }
            q69 q69Var2 = j9bVar.b3;
            if (q69Var2 != null) {
                q69Var2.k();
            }
            r rVar = j9bVar.t2;
            if (rVar != null) {
                gl.C2(rVar);
                j9bVar.t2.m();
                j9bVar.t2 = null;
            }
            j9bVar.setActive(false);
            j9bVar.setIsVisible(false);
            j9bVar.v2 = false;
            j9bVar.y2.e(false, 0.0f);
            j9bVar.V0 = null;
            j9bVar.S2 = false;
            j9bVar.f0();
        }
        l9bVar.a = j9bVar;
        j9bVar.setAccount(sebVar.z0);
        j9bVar.setDelegate(sebVar.C0);
        j9bVar.setLongpressed(cfbVar.a1);
        l9bVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = sebVar.y0;
        if (arrayList2 != null) {
            if (cfbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            l9bVar.c = arrayList3;
            l8b l8bVar = cfbVar.O0;
            if ((l8bVar instanceof g8b) || (l8bVar instanceof n8b)) {
                y57 f = l8bVar.f(((Integer) arrayList3.get(0)).intValue());
                l9bVar.b = f == null ? sebVar.x0 : y57.B0(f.k);
            } else {
                l9bVar.b = sebVar.x0;
            }
        } else {
            l9bVar.c = null;
            l9bVar.b = ((Long) sebVar.B0.get(i)).longValue();
        }
        l9bVar.addView(j9bVar);
        j9bVar.requestLayout();
        wkcVar.addView(l9bVar);
        return l9bVar;
    }

    @Override // rw7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class pcb extends sz7 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ gib d;
    public final /* synthetic */ w73 e;
    public final /* synthetic */ whb f;

    public pcb(whb whbVar, Context context, gib gibVar, w73 w73Var) {
        this.f = whbVar;
        this.c = context;
        this.d = gibVar;
        this.e = w73Var;
    }

    @Override // sz7
    public final void a(foc focVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        focVar.removeView(frameLayout);
        nb8 nb8Var = (nb8) frameLayout.getChildAt(0);
        ol.C2(nb8Var);
        this.f.Q0.add(nb8Var);
    }

    @Override // sz7
    public final int b() {
        whb whbVar = this.f;
        ArrayList arrayList = whbVar.y0;
        return arrayList != null ? arrayList.size() : whbVar.B0.size();
    }

    @Override // sz7
    public final Object e(foc focVar, int i) {
        nb8 ocbVar;
        Context context = this.c;
        whb whbVar = this.f;
        qcb qcbVar = new qcb(whbVar, context);
        ArrayList arrayList = whbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        gib gibVar = this.d;
        if (isEmpty) {
            ocbVar = new ocb(this, this.c, gibVar, whbVar.I0, this.e);
        } else {
            ocbVar = (nb8) arrayList.remove(0);
            ocbVar.i1.a.getImageReceiver().v0(true, true);
            if (ocbVar.Y1 != null) {
                ocbVar.V1.z1();
                ocbVar.V1.setAlpha(1.0f - ocbVar.X3);
            }
            q99 q99Var = ocbVar.Z1;
            if (q99Var != null) {
                q99Var.k();
            }
            q99 q99Var2 = ocbVar.l3;
            if (q99Var2 != null) {
                q99Var2.k();
            }
            r rVar = ocbVar.D2;
            if (rVar != null) {
                ol.C2(rVar);
                ocbVar.D2.m();
                ocbVar.D2 = null;
            }
            ocbVar.setActive(false);
            ocbVar.setIsVisible(false);
            ocbVar.F2 = false;
            ocbVar.I2.e(false, 0.0f);
            ocbVar.f1 = null;
            ocbVar.c3 = false;
            ocbVar.h0();
        }
        qcbVar.a = ocbVar;
        ocbVar.setAccount(whbVar.z0);
        ocbVar.setDelegate(whbVar.C0);
        ocbVar.setLongpressed(gibVar.a1);
        qcbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = whbVar.y0;
        if (arrayList2 != null) {
            if (gibVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            qcbVar.c = arrayList3;
            pbb pbbVar = gibVar.O0;
            if ((pbbVar instanceof kbb) || (pbbVar instanceof rbb)) {
                s87 f = pbbVar.f(((Integer) arrayList3.get(0)).intValue());
                qcbVar.b = f == null ? whbVar.x0 : s87.B0(f.k);
            } else {
                qcbVar.b = whbVar.x0;
            }
        } else {
            qcbVar.c = null;
            qcbVar.b = ((Long) whbVar.B0.get(i)).longValue();
        }
        qcbVar.addView(ocbVar);
        ocbVar.requestLayout();
        focVar.addView(qcbVar);
        return qcbVar;
    }

    @Override // sz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

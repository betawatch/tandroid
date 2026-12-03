// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class qcb extends tz7 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ hib d;
    public final /* synthetic */ x73 e;
    public final /* synthetic */ xhb f;

    public qcb(xhb xhbVar, Context context, hib hibVar, x73 x73Var) {
        this.f = xhbVar;
        this.c = context;
        this.d = hibVar;
        this.e = x73Var;
    }

    @Override // tz7
    public final void a(goc gocVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        gocVar.removeView(frameLayout);
        ob8 ob8Var = (ob8) frameLayout.getChildAt(0);
        pl.D2(ob8Var);
        this.f.Q0.add(ob8Var);
    }

    @Override // tz7
    public final int b() {
        xhb xhbVar = this.f;
        ArrayList arrayList = xhbVar.y0;
        return arrayList != null ? arrayList.size() : xhbVar.B0.size();
    }

    @Override // tz7
    public final Object e(goc gocVar, int i) {
        ob8 pcbVar;
        Context context = this.c;
        xhb xhbVar = this.f;
        rcb rcbVar = new rcb(xhbVar, context);
        ArrayList arrayList = xhbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        hib hibVar = this.d;
        if (isEmpty) {
            pcbVar = new pcb(this, this.c, hibVar, xhbVar.I0, this.e);
        } else {
            pcbVar = (ob8) arrayList.remove(0);
            pcbVar.i1.a.getImageReceiver().v0(true, true);
            if (pcbVar.Y1 != null) {
                pcbVar.V1.y1();
                pcbVar.V1.setAlpha(1.0f - pcbVar.X3);
            }
            s99 s99Var = pcbVar.Z1;
            if (s99Var != null) {
                s99Var.k();
            }
            s99 s99Var2 = pcbVar.l3;
            if (s99Var2 != null) {
                s99Var2.k();
            }
            r rVar = pcbVar.D2;
            if (rVar != null) {
                pl.D2(rVar);
                pcbVar.D2.m();
                pcbVar.D2 = null;
            }
            pcbVar.setActive(false);
            pcbVar.setIsVisible(false);
            pcbVar.F2 = false;
            pcbVar.I2.e(false, 0.0f);
            pcbVar.f1 = null;
            pcbVar.c3 = false;
            pcbVar.h0();
        }
        rcbVar.a = pcbVar;
        pcbVar.setAccount(xhbVar.z0);
        pcbVar.setDelegate(xhbVar.C0);
        pcbVar.setLongpressed(hibVar.a1);
        rcbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = xhbVar.y0;
        if (arrayList2 != null) {
            if (hibVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            rcbVar.c = arrayList3;
            qbb qbbVar = hibVar.O0;
            if ((qbbVar instanceof lbb) || (qbbVar instanceof sbb)) {
                u87 f = qbbVar.f(((Integer) arrayList3.get(0)).intValue());
                rcbVar.b = f == null ? xhbVar.x0 : u87.B0(f.k);
            } else {
                rcbVar.b = xhbVar.x0;
            }
        } else {
            rcbVar.c = null;
            rcbVar.b = ((Long) xhbVar.B0.get(i)).longValue();
        }
        rcbVar.addView(pcbVar);
        pcbVar.requestLayout();
        gocVar.addView(rcbVar);
        return rcbVar;
    }

    @Override // tz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

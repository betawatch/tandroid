// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class tgb extends g38 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ nmb d;
    public final /* synthetic */ s83 e;
    public final /* synthetic */ dmb f;

    public tgb(dmb dmbVar, Context context, nmb nmbVar, s83 s83Var) {
        this.f = dmbVar;
        this.c = context;
        this.d = nmbVar;
        this.e = s83Var;
    }

    @Override // g38
    public final void a(nsc nscVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        nscVar.removeView(frameLayout);
        ef8 ef8Var = (ef8) frameLayout.getChildAt(0);
        bm.E2(ef8Var);
        this.f.Q0.add(ef8Var);
    }

    @Override // g38
    public final int b() {
        dmb dmbVar = this.f;
        ArrayList arrayList = dmbVar.y0;
        return arrayList != null ? arrayList.size() : dmbVar.B0.size();
    }

    @Override // g38
    public final Object e(nsc nscVar, int i) {
        ef8 sgbVar;
        Context context = this.c;
        dmb dmbVar = this.f;
        ugb ugbVar = new ugb(dmbVar, context);
        ArrayList arrayList = dmbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        nmb nmbVar = this.d;
        if (isEmpty) {
            sgbVar = new sgb(this, this.c, nmbVar, dmbVar.I0, this.e);
        } else {
            sgbVar = (ef8) arrayList.remove(0);
            sgbVar.P0.a.getImageReceiver().v0(true, true);
            if (sgbVar.F1 != null) {
                sgbVar.C1.y1();
                sgbVar.C1.setAlpha(1.0f - sgbVar.E3);
            }
            jd9 jd9Var = sgbVar.G1;
            if (jd9Var != null) {
                jd9Var.k();
            }
            jd9 jd9Var2 = sgbVar.S2;
            if (jd9Var2 != null) {
                jd9Var2.k();
            }
            r rVar = sgbVar.k2;
            if (rVar != null) {
                bm.E2(rVar);
                sgbVar.k2.m();
                sgbVar.k2 = null;
            }
            sgbVar.setActive(false);
            sgbVar.setIsVisible(false);
            sgbVar.m2 = false;
            sgbVar.p2.e(false, 0.0f);
            sgbVar.M0 = null;
            sgbVar.J2 = false;
            sgbVar.Z();
        }
        ugbVar.a = sgbVar;
        sgbVar.setAccount(dmbVar.z0);
        sgbVar.setDelegate(dmbVar.C0);
        sgbVar.setLongpressed(nmbVar.a1);
        ugbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = dmbVar.y0;
        if (arrayList2 != null) {
            if (nmbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            ugbVar.c = arrayList3;
            ufb ufbVar = nmbVar.O0;
            if ((ufbVar instanceof pfb) || (ufbVar instanceof wfb)) {
                ab7 f = ufbVar.f(((Integer) arrayList3.get(0)).intValue());
                ugbVar.b = f == null ? dmbVar.x0 : ab7.B0(f.k);
            } else {
                ugbVar.b = dmbVar.x0;
            }
        } else {
            ugbVar.c = null;
            ugbVar.b = ((Long) dmbVar.B0.get(i)).longValue();
        }
        ugbVar.addView(sgbVar);
        sgbVar.requestLayout();
        nscVar.addView(ugbVar);
        return ugbVar;
    }

    @Override // g38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

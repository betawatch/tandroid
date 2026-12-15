// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ugb extends h38 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ qmb d;
    public final /* synthetic */ s83 e;
    public final /* synthetic */ gmb f;

    public ugb(gmb gmbVar, Context context, qmb qmbVar, s83 s83Var) {
        this.f = gmbVar;
        this.c = context;
        this.d = qmbVar;
        this.e = s83Var;
    }

    @Override // h38
    public final void a(psc pscVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        pscVar.removeView(frameLayout);
        ff8 ff8Var = (ff8) frameLayout.getChildAt(0);
        bm.E2(ff8Var);
        this.f.Q0.add(ff8Var);
    }

    @Override // h38
    public final int b() {
        gmb gmbVar = this.f;
        ArrayList arrayList = gmbVar.y0;
        return arrayList != null ? arrayList.size() : gmbVar.B0.size();
    }

    @Override // h38
    public final Object e(psc pscVar, int i) {
        ff8 tgbVar;
        Context context = this.c;
        gmb gmbVar = this.f;
        vgb vgbVar = new vgb(gmbVar, context);
        ArrayList arrayList = gmbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        qmb qmbVar = this.d;
        if (isEmpty) {
            tgbVar = new tgb(this, this.c, qmbVar, gmbVar.I0, this.e);
        } else {
            tgbVar = (ff8) arrayList.remove(0);
            tgbVar.P0.a.getImageReceiver().v0(true, true);
            if (tgbVar.F1 != null) {
                tgbVar.C1.y1();
                tgbVar.C1.setAlpha(1.0f - tgbVar.E3);
            }
            kd9 kd9Var = tgbVar.G1;
            if (kd9Var != null) {
                kd9Var.k();
            }
            kd9 kd9Var2 = tgbVar.S2;
            if (kd9Var2 != null) {
                kd9Var2.k();
            }
            r rVar = tgbVar.k2;
            if (rVar != null) {
                bm.E2(rVar);
                tgbVar.k2.m();
                tgbVar.k2 = null;
            }
            tgbVar.setActive(false);
            tgbVar.setIsVisible(false);
            tgbVar.m2 = false;
            tgbVar.p2.e(false, 0.0f);
            tgbVar.M0 = null;
            tgbVar.J2 = false;
            tgbVar.Z();
        }
        vgbVar.a = tgbVar;
        tgbVar.setAccount(gmbVar.z0);
        tgbVar.setDelegate(gmbVar.C0);
        tgbVar.setLongpressed(qmbVar.a1);
        vgbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = gmbVar.y0;
        if (arrayList2 != null) {
            if (qmbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            vgbVar.c = arrayList3;
            vfb vfbVar = qmbVar.O0;
            if ((vfbVar instanceof qfb) || (vfbVar instanceof xfb)) {
                bb7 f = vfbVar.f(((Integer) arrayList3.get(0)).intValue());
                vgbVar.b = f == null ? gmbVar.x0 : bb7.B0(f.k);
            } else {
                vgbVar.b = gmbVar.x0;
            }
        } else {
            vgbVar.c = null;
            vgbVar.b = ((Long) gmbVar.B0.get(i)).longValue();
        }
        vgbVar.addView(tgbVar);
        tgbVar.requestLayout();
        pscVar.addView(vgbVar);
        return vgbVar;
    }

    @Override // h38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

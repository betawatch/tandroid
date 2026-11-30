// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class rab extends yx7 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ jgb d;
    public final /* synthetic */ j63 e;
    public final /* synthetic */ zfb f;

    public rab(zfb zfbVar, Context context, jgb jgbVar, j63 j63Var) {
        this.f = zfbVar;
        this.c = context;
        this.d = jgbVar;
        this.e = j63Var;
    }

    @Override // yx7
    public final void a(emc emcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        emcVar.removeView(frameLayout);
        t98 t98Var = (t98) frameLayout.getChildAt(0);
        hl.C2(t98Var);
        this.f.Q0.add(t98Var);
    }

    @Override // yx7
    public final int b() {
        zfb zfbVar = this.f;
        ArrayList arrayList = zfbVar.y0;
        return arrayList != null ? arrayList.size() : zfbVar.B0.size();
    }

    @Override // yx7
    public final Object e(emc emcVar, int i) {
        t98 qabVar;
        Context context = this.c;
        zfb zfbVar = this.f;
        sab sabVar = new sab(zfbVar, context);
        ArrayList arrayList = zfbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        jgb jgbVar = this.d;
        if (isEmpty) {
            qabVar = new qab(this, this.c, jgbVar, zfbVar.I0, this.e);
        } else {
            qabVar = (t98) arrayList.remove(0);
            qabVar.e1.a.getImageReceiver().v0(true, true);
            if (qabVar.U1 != null) {
                qabVar.R1.z1();
                qabVar.R1.setAlpha(1.0f - qabVar.T3);
            }
            w79 w79Var = qabVar.V1;
            if (w79Var != null) {
                w79Var.k();
            }
            w79 w79Var2 = qabVar.h3;
            if (w79Var2 != null) {
                w79Var2.k();
            }
            r rVar = qabVar.z2;
            if (rVar != null) {
                hl.C2(rVar);
                qabVar.z2.m();
                qabVar.z2 = null;
            }
            qabVar.setActive(false);
            qabVar.setIsVisible(false);
            qabVar.B2 = false;
            qabVar.E2.e(false, 0.0f);
            qabVar.b1 = null;
            qabVar.Y2 = false;
            qabVar.f0();
        }
        sabVar.a = qabVar;
        qabVar.setAccount(zfbVar.z0);
        qabVar.setDelegate(zfbVar.C0);
        qabVar.setLongpressed(jgbVar.a1);
        sabVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = zfbVar.y0;
        if (arrayList2 != null) {
            if (jgbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            sabVar.c = arrayList3;
            s9b s9bVar = jgbVar.O0;
            if ((s9bVar instanceof n9b) || (s9bVar instanceof u9b)) {
                a77 f = s9bVar.f(((Integer) arrayList3.get(0)).intValue());
                sabVar.b = f == null ? zfbVar.x0 : a77.B0(f.k);
            } else {
                sabVar.b = zfbVar.x0;
            }
        } else {
            sabVar.c = null;
            sabVar.b = ((Long) zfbVar.B0.get(i)).longValue();
        }
        sabVar.addView(qabVar);
        qabVar.requestLayout();
        emcVar.addView(sabVar);
        return sabVar;
    }

    @Override // yx7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

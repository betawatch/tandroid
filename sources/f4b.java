// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class f4b extends iy7 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ v9b d;
    public final /* synthetic */ e53 e;
    public final /* synthetic */ m9b f;

    public f4b(m9b m9bVar, Context context, v9b v9bVar, e53 e53Var) {
        this.f = m9bVar;
        this.c = context;
        this.d = v9bVar;
        this.e = e53Var;
    }

    @Override // iy7
    public final void a(drf drfVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        drfVar.removeView(frameLayout);
        f98 f98Var = (f98) frameLayout.getChildAt(0);
        pm.F2(f98Var);
        this.f.T0.add(f98Var);
    }

    @Override // iy7
    public final int b() {
        m9b m9bVar = this.f;
        ArrayList arrayList = m9bVar.B0;
        return arrayList != null ? arrayList.size() : m9bVar.E0.size();
    }

    @Override // iy7
    public final Object e(drf drfVar, int i) {
        f98 e4bVar;
        Context context = this.c;
        m9b m9bVar = this.f;
        g4b g4bVar = new g4b(m9bVar, context);
        ArrayList arrayList = m9bVar.T0;
        boolean isEmpty = arrayList.isEmpty();
        v9b v9bVar = this.d;
        if (isEmpty) {
            e4bVar = new e4b(this, this.c, v9bVar, m9bVar.L0, this.e);
        } else {
            e4bVar = (f98) arrayList.remove(0);
            e4bVar.S0.a.getImageReceiver().t0(true, true);
            if (e4bVar.I1 != null) {
                e4bVar.F1.G1();
                e4bVar.F1.setAlpha(1.0f - e4bVar.H3);
            }
            o59 o59Var = e4bVar.J1;
            if (o59Var != null) {
                o59Var.k();
            }
            o59 o59Var2 = e4bVar.V2;
            if (o59Var2 != null) {
                o59Var2.k();
            }
            s sVar = e4bVar.n2;
            if (sVar != null) {
                pm.F2(sVar);
                e4bVar.n2.v();
                e4bVar.n2 = null;
            }
            e4bVar.setActive(false);
            e4bVar.setIsVisible(false);
            e4bVar.p2 = false;
            e4bVar.s2.f(false, 0.0f);
            e4bVar.P0 = null;
            e4bVar.M2 = false;
            e4bVar.Z();
        }
        g4bVar.a = e4bVar;
        e4bVar.setAccount(m9bVar.C0);
        e4bVar.setDelegate(m9bVar.F0);
        e4bVar.setLongpressed(v9bVar.d1);
        g4bVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = m9bVar.B0;
        if (arrayList2 != null) {
            if (v9bVar.U0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            g4bVar.c = arrayList3;
            g3b g3bVar = v9bVar.R0;
            if ((g3bVar instanceof b3b) || (g3bVar instanceof i3b)) {
                n57 f = g3bVar.f(((Integer) arrayList3.get(0)).intValue());
                g4bVar.b = f == null ? m9bVar.A0 : n57.E0(f.k);
            } else {
                g4bVar.b = m9bVar.A0;
            }
        } else {
            g4bVar.c = null;
            g4bVar.b = ((Long) m9bVar.E0.get(i)).longValue();
        }
        g4bVar.addView(e4bVar);
        e4bVar.requestLayout();
        drfVar.addView(g4bVar);
        return g4bVar;
    }

    @Override // iy7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

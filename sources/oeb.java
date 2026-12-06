// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class oeb extends h18 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ dkb d;
    public final /* synthetic */ b83 e;
    public final /* synthetic */ tjb f;

    public oeb(tjb tjbVar, Context context, dkb dkbVar, b83 b83Var) {
        this.f = tjbVar;
        this.c = context;
        this.d = dkbVar;
        this.e = b83Var;
    }

    @Override // h18
    public final void a(cqc cqcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        cqcVar.removeView(frameLayout);
        dd8 dd8Var = (dd8) frameLayout.getChildAt(0);
        ul.D2(dd8Var);
        this.f.Q0.add(dd8Var);
    }

    @Override // h18
    public final int b() {
        tjb tjbVar = this.f;
        ArrayList arrayList = tjbVar.y0;
        return arrayList != null ? arrayList.size() : tjbVar.B0.size();
    }

    @Override // h18
    public final Object e(cqc cqcVar, int i) {
        dd8 nebVar;
        Context context = this.c;
        tjb tjbVar = this.f;
        peb pebVar = new peb(tjbVar, context);
        ArrayList arrayList = tjbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        dkb dkbVar = this.d;
        if (isEmpty) {
            nebVar = new neb(this, this.c, dkbVar, tjbVar.I0, this.e);
        } else {
            nebVar = (dd8) arrayList.remove(0);
            nebVar.O0.a.getImageReceiver().v0(true, true);
            if (nebVar.E1 != null) {
                nebVar.B1.y1();
                nebVar.B1.setAlpha(1.0f - nebVar.D3);
            }
            ib9 ib9Var = nebVar.F1;
            if (ib9Var != null) {
                ib9Var.k();
            }
            ib9 ib9Var2 = nebVar.R2;
            if (ib9Var2 != null) {
                ib9Var2.k();
            }
            r rVar = nebVar.j2;
            if (rVar != null) {
                ul.D2(rVar);
                nebVar.j2.m();
                nebVar.j2 = null;
            }
            nebVar.setActive(false);
            nebVar.setIsVisible(false);
            nebVar.l2 = false;
            nebVar.o2.e(false, 0.0f);
            nebVar.L0 = null;
            nebVar.I2 = false;
            nebVar.Z();
        }
        pebVar.a = nebVar;
        nebVar.setAccount(tjbVar.z0);
        nebVar.setDelegate(tjbVar.C0);
        nebVar.setLongpressed(dkbVar.a1);
        pebVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = tjbVar.y0;
        if (arrayList2 != null) {
            if (dkbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            pebVar.c = arrayList3;
            odb odbVar = dkbVar.O0;
            if ((odbVar instanceof jdb) || (odbVar instanceof qdb)) {
                k97 f = odbVar.f(((Integer) arrayList3.get(0)).intValue());
                pebVar.b = f == null ? tjbVar.x0 : k97.B0(f.k);
            } else {
                pebVar.b = tjbVar.x0;
            }
        } else {
            pebVar.c = null;
            pebVar.b = ((Long) tjbVar.B0.get(i)).longValue();
        }
        pebVar.addView(nebVar);
        nebVar.requestLayout();
        cqcVar.addView(pebVar);
        return pebVar;
    }

    @Override // h18
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

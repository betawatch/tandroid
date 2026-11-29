// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class s9b extends bx7 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ lfb d;
    public final /* synthetic */ f73 e;
    public final /* synthetic */ bfb f;

    public s9b(bfb bfbVar, Context context, lfb lfbVar, f73 f73Var) {
        this.f = bfbVar;
        this.c = context;
        this.d = lfbVar;
        this.e = f73Var;
    }

    @Override // bx7
    public final void a(hlc hlcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        hlcVar.removeView(frameLayout);
        x88 x88Var = (x88) frameLayout.getChildAt(0);
        hm.B2(x88Var);
        this.f.Q0.add(x88Var);
    }

    @Override // bx7
    public final int b() {
        bfb bfbVar = this.f;
        ArrayList arrayList = bfbVar.y0;
        return arrayList != null ? arrayList.size() : bfbVar.B0.size();
    }

    @Override // bx7
    public final Object e(hlc hlcVar, int i) {
        x88 r9bVar;
        Context context = this.c;
        bfb bfbVar = this.f;
        t9b t9bVar = new t9b(bfbVar, context);
        ArrayList arrayList = bfbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        lfb lfbVar = this.d;
        if (isEmpty) {
            r9bVar = new r9b(this, this.c, lfbVar, bfbVar.I0, this.e);
        } else {
            r9bVar = (x88) arrayList.remove(0);
            r9bVar.e1.a.getImageReceiver().v0(true, true);
            if (r9bVar.U1 != null) {
                r9bVar.R1.B1();
                r9bVar.R1.setAlpha(1.0f - r9bVar.T3);
            }
            x69 x69Var = r9bVar.V1;
            if (x69Var != null) {
                x69Var.k();
            }
            x69 x69Var2 = r9bVar.h3;
            if (x69Var2 != null) {
                x69Var2.k();
            }
            r rVar = r9bVar.z2;
            if (rVar != null) {
                hm.B2(rVar);
                r9bVar.z2.m();
                r9bVar.z2 = null;
            }
            r9bVar.setActive(false);
            r9bVar.setIsVisible(false);
            r9bVar.B2 = false;
            r9bVar.E2.e(false, 0.0f);
            r9bVar.b1 = null;
            r9bVar.Y2 = false;
            r9bVar.f0();
        }
        t9bVar.a = r9bVar;
        r9bVar.setAccount(bfbVar.z0);
        r9bVar.setDelegate(bfbVar.C0);
        r9bVar.setLongpressed(lfbVar.a1);
        t9bVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = bfbVar.y0;
        if (arrayList2 != null) {
            if (lfbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            t9bVar.c = arrayList3;
            s8b s8bVar = lfbVar.O0;
            if ((s8bVar instanceof n8b) || (s8bVar instanceof u8b)) {
                s67 f = s8bVar.f(((Integer) arrayList3.get(0)).intValue());
                t9bVar.b = f == null ? bfbVar.x0 : s67.B0(f.k);
            } else {
                t9bVar.b = bfbVar.x0;
            }
        } else {
            t9bVar.c = null;
            t9bVar.b = ((Long) bfbVar.B0.get(i)).longValue();
        }
        t9bVar.addView(r9bVar);
        r9bVar.requestLayout();
        hlcVar.addView(t9bVar);
        return t9bVar;
    }

    @Override // bx7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}

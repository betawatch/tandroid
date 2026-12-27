// default package

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ro0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ro0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                po0 po0Var = (po0) obj;
                if (po0Var != null) {
                    po0Var.d.add((to0) obj2);
                    break;
                }
                break;
            case 1:
                vmd vmdVar = (vmd) obj2;
                vmdVar.k = ao.update(vmdVar.l, (View) obj, vmdVar.k, vmdVar.b);
                break;
            default:
                fue fueVar = (fue) obj2;
                eue eueVar = fueVar.m;
                if (eueVar != null) {
                    eueVar.setPaused(!fueVar.n);
                }
                fueVar.a.isAttachedToWindow();
                int i = fueVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        q28.f(i).n(fueVar.x0, 70);
                    }
                    fueVar.v0 = -1;
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                to0 to0Var = (to0) obj2;
                po0 po0Var = (po0) obj;
                if (po0Var != null) {
                    ArrayList arrayList = po0Var.d;
                    arrayList.remove(to0Var);
                    if (po0Var.e.isEmpty() && arrayList.isEmpty()) {
                        po0Var.n.a();
                    }
                }
                to0Var.n = null;
                Paint paint = to0Var.h;
                to0Var.o = null;
                paint.setShader(null);
                break;
            case 1:
                ao.release((View) obj, ((vmd) obj2).k);
                break;
            default:
                fue fueVar = (fue) obj2;
                ik2 ik2Var = fueVar.a;
                fueVar.o();
                fueVar.M = false;
                fueVar.N = 0L;
                fueVar.s();
                a8b a8bVar = fueVar.Z;
                if (a8bVar != null) {
                    a8bVar.d();
                    fueVar.Z = null;
                }
                fueVar.a0 = 1.0f;
                ik2Var.invalidate();
                if (ik2Var.getParent() instanceof View) {
                    ((View) ik2Var.getParent()).invalidate();
                }
                fueVar.t();
                pwe pweVar = fueVar.k;
                WeakHashMap weakHashMap = pweVar.e;
                weakHashMap.remove((ik2) obj);
                if (weakHashMap.isEmpty()) {
                    pweVar.a();
                }
                ik2Var.isAttachedToWindow();
                int i = fueVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        q28.f(i).n(fueVar.x0, 70);
                    }
                    fueVar.v0 = -1;
                }
                eue eueVar = fueVar.m;
                if (eueVar != null) {
                    eueVar.setPaused(true);
                }
                fueVar.l.stop();
                fueVar.H = false;
                break;
        }
    }
}

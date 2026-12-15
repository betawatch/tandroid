// default package

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class en0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ en0(Object obj, Object obj2, byte b) {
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
                cn0 cn0Var = (cn0) obj;
                if (cn0Var != null) {
                    cn0Var.d.add((gn0) obj2);
                    break;
                }
                break;
            case 1:
                mub mubVar = (mub) obj2;
                mubVar.k = bn.update(mubVar.l, (View) obj, mubVar.k, mubVar.b);
                break;
            default:
                dzc dzcVar = (dzc) obj2;
                czc czcVar = dzcVar.m;
                if (czcVar != null) {
                    czcVar.setPaused(!dzcVar.n);
                }
                dzcVar.a.isAttachedToWindow();
                int i = dzcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ov7.f(i).n(dzcVar.x0, 70);
                    }
                    dzcVar.v0 = -1;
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
                gn0 gn0Var = (gn0) obj2;
                cn0 cn0Var = (cn0) obj;
                if (cn0Var != null) {
                    ArrayList arrayList = cn0Var.d;
                    arrayList.remove(gn0Var);
                    if (cn0Var.e.isEmpty() && arrayList.isEmpty()) {
                        cn0Var.n.a();
                    }
                }
                gn0Var.n = null;
                Paint paint = gn0Var.h;
                gn0Var.o = null;
                paint.setShader(null);
                break;
            case 1:
                bn.release((View) obj, ((mub) obj2).k);
                break;
            default:
                dzc dzcVar = (dzc) obj2;
                li2 li2Var = dzcVar.a;
                dzcVar.o();
                dzcVar.M = false;
                dzcVar.N = 0L;
                dzcVar.s();
                jza jzaVar = dzcVar.Z;
                if (jzaVar != null) {
                    jzaVar.d();
                    dzcVar.Z = null;
                }
                dzcVar.a0 = 1.0f;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                }
                dzcVar.t();
                n1d n1dVar = dzcVar.k;
                WeakHashMap weakHashMap = n1dVar.e;
                weakHashMap.remove((li2) obj);
                if (weakHashMap.isEmpty()) {
                    n1dVar.a();
                }
                li2Var.isAttachedToWindow();
                int i = dzcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ov7.f(i).n(dzcVar.x0, 70);
                    }
                    dzcVar.v0 = -1;
                }
                czc czcVar = dzcVar.m;
                if (czcVar != null) {
                    czcVar.setPaused(true);
                }
                dzcVar.l.stop();
                dzcVar.H = false;
                break;
        }
    }
}

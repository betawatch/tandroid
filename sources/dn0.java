// default package

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dn0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dn0(Object obj, Object obj2, byte b) {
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
                bn0 bn0Var = (bn0) obj;
                if (bn0Var != null) {
                    bn0Var.d.add((fn0) obj2);
                    break;
                }
                break;
            case 1:
                dtb dtbVar = (dtb) obj2;
                dtbVar.k = bn.update(dtbVar.l, (View) obj, dtbVar.k, dtbVar.b);
                break;
            default:
                txc txcVar = (txc) obj2;
                sxc sxcVar = txcVar.m;
                if (sxcVar != null) {
                    sxcVar.setPaused(!txcVar.n);
                }
                txcVar.a.isAttachedToWindow();
                int i = txcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        dv7.f(i).n(txcVar.x0, 70);
                    }
                    txcVar.v0 = -1;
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
                fn0 fn0Var = (fn0) obj2;
                bn0 bn0Var = (bn0) obj;
                if (bn0Var != null) {
                    ArrayList arrayList = bn0Var.d;
                    arrayList.remove(fn0Var);
                    if (bn0Var.e.isEmpty() && arrayList.isEmpty()) {
                        bn0Var.n.a();
                    }
                }
                fn0Var.n = null;
                Paint paint = fn0Var.h;
                fn0Var.o = null;
                paint.setShader(null);
                break;
            case 1:
                bn.release((View) obj, ((dtb) obj2).k);
                break;
            default:
                txc txcVar = (txc) obj2;
                pm1 pm1Var = txcVar.a;
                txcVar.f();
                txcVar.M = false;
                txcVar.N = 0L;
                txcVar.k();
                fya fyaVar = txcVar.Z;
                if (fyaVar != null) {
                    fyaVar.d();
                    txcVar.Z = null;
                }
                txcVar.a0 = 1.0f;
                pm1Var.invalidate();
                if (pm1Var.getParent() instanceof View) {
                    ((View) pm1Var.getParent()).invalidate();
                }
                txcVar.l();
                d0d d0dVar = txcVar.k;
                WeakHashMap weakHashMap = d0dVar.e;
                weakHashMap.remove((pm1) obj);
                if (weakHashMap.isEmpty()) {
                    d0dVar.a();
                }
                pm1Var.isAttachedToWindow();
                int i = txcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        dv7.f(i).n(txcVar.x0, 70);
                    }
                    txcVar.v0 = -1;
                }
                sxc sxcVar = txcVar.m;
                if (sxcVar != null) {
                    sxcVar.setPaused(true);
                }
                txcVar.l.stop();
                txcVar.H = false;
                break;
        }
    }
}

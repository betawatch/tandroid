// default package

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class pn0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pn0(Object obj, Object obj2, byte b) {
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
                nn0 nn0Var = (nn0) obj;
                if (nn0Var != null) {
                    nn0Var.d.add((rn0) obj2);
                    break;
                }
                break;
            case 1:
                ore oreVar = (ore) obj2;
                oreVar.k = pn.update(oreVar.l, (View) obj, oreVar.k, oreVar.b);
                break;
            default:
                dyf dyfVar = (dyf) obj2;
                cyf cyfVar = dyfVar.m;
                if (cyfVar != null) {
                    cyfVar.setPaused(!dyfVar.n);
                }
                dyfVar.a.isAttachedToWindow();
                int i = dyfVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ws7.f(i).n(dyfVar.x0, 70);
                    }
                    dyfVar.v0 = -1;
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
                rn0 rn0Var = (rn0) obj2;
                nn0 nn0Var = (nn0) obj;
                if (nn0Var != null) {
                    ArrayList arrayList = nn0Var.d;
                    arrayList.remove(rn0Var);
                    if (nn0Var.e.isEmpty() && arrayList.isEmpty()) {
                        nn0Var.n.a();
                    }
                }
                rn0Var.n = null;
                Paint paint = rn0Var.h;
                rn0Var.o = null;
                paint.setShader(null);
                break;
            case 1:
                pn.release((View) obj, ((ore) obj2).k);
                break;
            default:
                dyf dyfVar = (dyf) obj2;
                kg2 kg2Var = dyfVar.a;
                dyfVar.o();
                dyfVar.M = false;
                dyfVar.N = 0L;
                dyfVar.s();
                ata ataVar = dyfVar.Z;
                if (ataVar != null) {
                    ataVar.d();
                    dyfVar.Z = null;
                }
                dyfVar.a0 = 1.0f;
                kg2Var.invalidate();
                if (kg2Var.getParent() instanceof View) {
                    ((View) kg2Var.getParent()).invalidate();
                }
                dyfVar.t();
                k0g k0gVar = dyfVar.k;
                WeakHashMap weakHashMap = k0gVar.e;
                weakHashMap.remove((kg2) obj);
                if (weakHashMap.isEmpty()) {
                    k0gVar.a();
                }
                kg2Var.isAttachedToWindow();
                int i = dyfVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ws7.f(i).n(dyfVar.x0, 70);
                    }
                    dyfVar.v0 = -1;
                }
                cyf cyfVar = dyfVar.m;
                if (cyfVar != null) {
                    cyfVar.setPaused(true);
                }
                dyfVar.l.stop();
                dyfVar.H = false;
                break;
        }
    }
}

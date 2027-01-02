// default package

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class mn0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mn0(Object obj, Object obj2, byte b) {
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
                kn0 kn0Var = (kn0) obj;
                if (kn0Var != null) {
                    kn0Var.d.add((on0) obj2);
                    break;
                }
                break;
            case 1:
                tre treVar = (tre) obj2;
                treVar.k = pn.update(treVar.l, (View) obj, treVar.k, treVar.b);
                break;
            default:
                byf byfVar = (byf) obj2;
                ayf ayfVar = byfVar.m;
                if (ayfVar != null) {
                    ayfVar.setPaused(!byfVar.n);
                }
                byfVar.a.isAttachedToWindow();
                int i = byfVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        jq7.f(i).n(byfVar.x0, 70);
                    }
                    byfVar.v0 = -1;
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
                on0 on0Var = (on0) obj2;
                kn0 kn0Var = (kn0) obj;
                if (kn0Var != null) {
                    ArrayList arrayList = kn0Var.d;
                    arrayList.remove(on0Var);
                    if (kn0Var.e.isEmpty() && arrayList.isEmpty()) {
                        kn0Var.n.a();
                    }
                }
                on0Var.n = null;
                Paint paint = on0Var.h;
                on0Var.o = null;
                paint.setShader(null);
                break;
            case 1:
                pn.release((View) obj, ((tre) obj2).k);
                break;
            default:
                byf byfVar = (byf) obj2;
                pf2 pf2Var = byfVar.a;
                byfVar.o();
                byfVar.M = false;
                byfVar.N = 0L;
                byfVar.s();
                eoa eoaVar = byfVar.Z;
                if (eoaVar != null) {
                    eoaVar.d();
                    byfVar.Z = null;
                }
                byfVar.a0 = 1.0f;
                pf2Var.invalidate();
                if (pf2Var.getParent() instanceof View) {
                    ((View) pf2Var.getParent()).invalidate();
                }
                byfVar.t();
                g0g g0gVar = byfVar.k;
                WeakHashMap weakHashMap = g0gVar.e;
                weakHashMap.remove((pf2) obj);
                if (weakHashMap.isEmpty()) {
                    g0gVar.a();
                }
                pf2Var.isAttachedToWindow();
                int i = byfVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        jq7.f(i).n(byfVar.x0, 70);
                    }
                    byfVar.v0 = -1;
                }
                ayf ayfVar = byfVar.m;
                if (ayfVar != null) {
                    ayfVar.setPaused(true);
                }
                byfVar.l.stop();
                byfVar.H = false;
                break;
        }
    }
}

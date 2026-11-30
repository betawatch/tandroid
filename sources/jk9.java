// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class jk9 implements zl9 {
    public final /* synthetic */ t17 a;
    public final /* synthetic */ mk0 b;
    public final /* synthetic */ xk9 c;

    public jk9(xk9 xk9Var, t17 t17Var, mk0 mk0Var) {
        this.c = xk9Var;
        this.a = t17Var;
        this.b = mk0Var;
    }

    @Override // zl9
    public final void a() {
        t17 t17Var = this.a;
        t17Var.a = (byte) 3;
        xk9 xk9Var = this.c;
        xk9Var.h4.remove(t17Var);
        ArrayList arrayList = xk9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            xk9Var.g3.O(true);
        }
        xk9Var.p3.onContentChanged();
    }

    @Override // zl9
    public final void f(TLRPC.Document document) {
        t17 t17Var = this.a;
        t17Var.h = document;
        t17Var.i = document;
        t17Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        xk9 xk9Var = this.c;
        xk9Var.h4.remove(t17Var);
        xk9Var.g3.O(false);
        xk9Var.p3.onContentChanged();
    }

    @Override // zl9
    public final void g(float f) {
        this.a.f = f;
        mk0 mk0Var = this.b;
        xk9 xk9Var = this.c;
        View F1 = xk9Var.F1(mk0Var);
        if (F1 instanceof ih9) {
            ((ih9) F1).o(false);
            F1.invalidate();
        }
        xk9Var.p3.onContentChanged();
    }

    @Override // zl9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // zl9
    public final void d(TLRPC.Document document) {
    }

    @Override // zl9
    public final void e(TLRPC.Document document) {
    }

    @Override // zl9
    public final void b(int i, int i2) {
    }
}

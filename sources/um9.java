// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class um9 implements lo9 {
    public final /* synthetic */ t37 a;
    public final /* synthetic */ xk0 b;
    public final /* synthetic */ in9 c;

    public um9(in9 in9Var, t37 t37Var, xk0 xk0Var) {
        this.c = in9Var;
        this.a = t37Var;
        this.b = xk0Var;
    }

    @Override // lo9
    public final void a() {
        t37 t37Var = this.a;
        t37Var.a = (byte) 3;
        in9 in9Var = this.c;
        in9Var.h4.remove(t37Var);
        ArrayList arrayList = in9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            in9Var.g3.O(true);
        }
        in9Var.p3.onContentChanged();
    }

    @Override // lo9
    public final void f(TLRPC.Document document) {
        t37 t37Var = this.a;
        t37Var.h = document;
        t37Var.i = document;
        t37Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        in9 in9Var = this.c;
        in9Var.h4.remove(t37Var);
        in9Var.g3.O(false);
        in9Var.p3.onContentChanged();
    }

    @Override // lo9
    public final void g(float f) {
        this.a.f = f;
        xk0 xk0Var = this.b;
        in9 in9Var = this.c;
        View I1 = in9Var.I1(xk0Var);
        if (I1 instanceof sj9) {
            ((sj9) I1).o(false);
            I1.invalidate();
        }
        in9Var.p3.onContentChanged();
    }

    @Override // lo9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // lo9
    public final void d(TLRPC.Document document) {
    }

    @Override // lo9
    public final void e(TLRPC.Document document) {
    }

    @Override // lo9
    public final void b(int i, int i2) {
    }
}

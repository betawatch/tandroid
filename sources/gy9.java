// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gy9 implements xz9 {
    public final /* synthetic */ ed7 a;
    public final /* synthetic */ jn0 b;
    public final /* synthetic */ uy9 c;

    public gy9(uy9 uy9Var, ed7 ed7Var, jn0 jn0Var) {
        this.c = uy9Var;
        this.a = ed7Var;
        this.b = jn0Var;
    }

    @Override // xz9
    public final void a() {
        ed7 ed7Var = this.a;
        ed7Var.a = (byte) 3;
        uy9 uy9Var = this.c;
        uy9Var.k4.remove(ed7Var);
        ArrayList arrayList = uy9Var.w3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            uy9Var.j3.O(true);
        }
        uy9Var.s3.onContentChanged();
    }

    @Override // xz9
    public final void f(TLRPC.Document document) {
        ed7 ed7Var = this.a;
        ed7Var.h = document;
        ed7Var.i = document;
        ed7Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        uy9 uy9Var = this.c;
        uy9Var.k4.remove(ed7Var);
        uy9Var.j3.O(false);
        uy9Var.s3.onContentChanged();
    }

    @Override // xz9
    public final void g(float f) {
        this.a.f = f;
        jn0 jn0Var = this.b;
        uy9 uy9Var = this.c;
        View L1 = uy9Var.L1(jn0Var);
        if (L1 instanceof fv9) {
            ((fv9) L1).o(false);
            L1.invalidate();
        }
        uy9Var.s3.onContentChanged();
    }

    @Override // xz9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // xz9
    public final void d(TLRPC.Document document) {
    }

    @Override // xz9
    public final void e(TLRPC.Document document) {
    }

    @Override // xz9
    public final void b(int i, int i2) {
    }
}

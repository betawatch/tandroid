// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class jn9 implements ap9 {
    public final /* synthetic */ m47 a;
    public final /* synthetic */ jl0 b;
    public final /* synthetic */ xn9 c;

    public jn9(xn9 xn9Var, m47 m47Var, jl0 jl0Var) {
        this.c = xn9Var;
        this.a = m47Var;
        this.b = jl0Var;
    }

    @Override // ap9
    public final void a() {
        m47 m47Var = this.a;
        m47Var.a = (byte) 3;
        xn9 xn9Var = this.c;
        xn9Var.h4.remove(m47Var);
        ArrayList arrayList = xn9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            xn9Var.g3.O(true);
        }
        xn9Var.p3.onContentChanged();
    }

    @Override // ap9
    public final void f(TLRPC.Document document) {
        m47 m47Var = this.a;
        m47Var.h = document;
        m47Var.i = document;
        m47Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        xn9 xn9Var = this.c;
        xn9Var.h4.remove(m47Var);
        xn9Var.g3.O(false);
        xn9Var.p3.onContentChanged();
    }

    @Override // ap9
    public final void g(float f) {
        this.a.f = f;
        jl0 jl0Var = this.b;
        xn9 xn9Var = this.c;
        View J1 = xn9Var.J1(jl0Var);
        if (J1 instanceof hk9) {
            ((hk9) J1).o(false);
            J1.invalidate();
        }
        xn9Var.p3.onContentChanged();
    }

    @Override // ap9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // ap9
    public final void d(TLRPC.Document document) {
    }

    @Override // ap9
    public final void e(TLRPC.Document document) {
    }

    @Override // ap9
    public final void b(int i, int i2) {
    }
}

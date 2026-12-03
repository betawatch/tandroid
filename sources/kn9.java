// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class kn9 implements bp9 {
    public final /* synthetic */ n47 a;
    public final /* synthetic */ jl0 b;
    public final /* synthetic */ yn9 c;

    public kn9(yn9 yn9Var, n47 n47Var, jl0 jl0Var) {
        this.c = yn9Var;
        this.a = n47Var;
        this.b = jl0Var;
    }

    @Override // bp9
    public final void a() {
        n47 n47Var = this.a;
        n47Var.a = (byte) 3;
        yn9 yn9Var = this.c;
        yn9Var.h4.remove(n47Var);
        ArrayList arrayList = yn9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            yn9Var.g3.O(true);
        }
        yn9Var.p3.onContentChanged();
    }

    @Override // bp9
    public final void f(TLRPC.Document document) {
        n47 n47Var = this.a;
        n47Var.h = document;
        n47Var.i = document;
        n47Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        yn9 yn9Var = this.c;
        yn9Var.h4.remove(n47Var);
        yn9Var.g3.O(false);
        yn9Var.p3.onContentChanged();
    }

    @Override // bp9
    public final void g(float f) {
        this.a.f = f;
        jl0 jl0Var = this.b;
        yn9 yn9Var = this.c;
        View J1 = yn9Var.J1(jl0Var);
        if (J1 instanceof ik9) {
            ((ik9) J1).o(false);
            J1.invalidate();
        }
        yn9Var.p3.onContentChanged();
    }

    @Override // bp9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // bp9
    public final void d(TLRPC.Document document) {
    }

    @Override // bp9
    public final void e(TLRPC.Document document) {
    }

    @Override // bp9
    public final void b(int i, int i2) {
    }
}

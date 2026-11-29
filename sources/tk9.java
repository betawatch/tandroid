// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class tk9 implements jm9 {
    public final /* synthetic */ n27 a;
    public final /* synthetic */ ml0 b;
    public final /* synthetic */ hl9 c;

    public tk9(hl9 hl9Var, n27 n27Var, ml0 ml0Var) {
        this.c = hl9Var;
        this.a = n27Var;
        this.b = ml0Var;
    }

    @Override // jm9
    public final void a() {
        n27 n27Var = this.a;
        n27Var.a = (byte) 3;
        hl9 hl9Var = this.c;
        hl9Var.h4.remove(n27Var);
        ArrayList arrayList = hl9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            hl9Var.g3.O(true);
        }
        hl9Var.p3.onContentChanged();
    }

    @Override // jm9
    public final void f(TLRPC.Document document) {
        n27 n27Var = this.a;
        n27Var.h = document;
        n27Var.i = document;
        n27Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        hl9 hl9Var = this.c;
        hl9Var.h4.remove(n27Var);
        hl9Var.g3.O(false);
        hl9Var.p3.onContentChanged();
    }

    @Override // jm9
    public final void g(float f) {
        this.a.f = f;
        ml0 ml0Var = this.b;
        hl9 hl9Var = this.c;
        View E1 = hl9Var.E1(ml0Var);
        if (E1 instanceof qh9) {
            ((qh9) E1).o(false);
            E1.invalidate();
        }
        hl9Var.p3.onContentChanged();
    }

    @Override // jm9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // jm9
    public final void d(TLRPC.Document document) {
    }

    @Override // jm9
    public final void e(TLRPC.Document document) {
    }

    @Override // jm9
    public final void b(int i, int i2) {
    }
}

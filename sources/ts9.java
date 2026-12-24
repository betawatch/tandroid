// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ts9 implements ju9 {
    public final /* synthetic */ a87 a;
    public final /* synthetic */ vl0 b;
    public final /* synthetic */ ht9 c;

    public ts9(ht9 ht9Var, a87 a87Var, vl0 vl0Var) {
        this.c = ht9Var;
        this.a = a87Var;
        this.b = vl0Var;
    }

    @Override // ju9
    public final void a() {
        a87 a87Var = this.a;
        a87Var.a = (byte) 3;
        ht9 ht9Var = this.c;
        ht9Var.h4.remove(a87Var);
        ArrayList arrayList = ht9Var.t3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            ht9Var.g3.O(true);
        }
        ht9Var.p3.onContentChanged();
    }

    @Override // ju9
    public final void f(TLRPC.Document document) {
        a87 a87Var = this.a;
        a87Var.h = document;
        a87Var.i = document;
        a87Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        ht9 ht9Var = this.c;
        ht9Var.h4.remove(a87Var);
        ht9Var.g3.O(false);
        ht9Var.p3.onContentChanged();
    }

    @Override // ju9
    public final void g(float f) {
        this.a.f = f;
        vl0 vl0Var = this.b;
        ht9 ht9Var = this.c;
        View K1 = ht9Var.K1(vl0Var);
        if (K1 instanceof rp9) {
            ((rp9) K1).o(false);
            K1.invalidate();
        }
        ht9Var.p3.onContentChanged();
    }

    @Override // ju9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // ju9
    public final void d(TLRPC.Document document) {
    }

    @Override // ju9
    public final void e(TLRPC.Document document) {
    }

    @Override // ju9
    public final void b(int i, int i2) {
    }
}

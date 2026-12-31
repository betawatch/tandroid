// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class am9 implements qn9 {
    public final /* synthetic */ f47 a;
    public final /* synthetic */ hm0 b;
    public final /* synthetic */ om9 c;

    public am9(om9 om9Var, f47 f47Var, hm0 hm0Var) {
        this.c = om9Var;
        this.a = f47Var;
        this.b = hm0Var;
    }

    @Override // qn9
    public final void a() {
        f47 f47Var = this.a;
        f47Var.a = (byte) 3;
        om9 om9Var = this.c;
        om9Var.k4.remove(f47Var);
        ArrayList arrayList = om9Var.w3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            om9Var.j3.O(true);
        }
        om9Var.s3.onContentChanged();
    }

    @Override // qn9
    public final void f(TLRPC.Document document) {
        f47 f47Var = this.a;
        f47Var.h = document;
        f47Var.i = document;
        f47Var.a = (byte) 2;
        wjc wjcVar = this.b.b;
        if (wjcVar instanceof zjc) {
            ((zjc) wjcVar).audio_id = document.id;
        }
        om9 om9Var = this.c;
        om9Var.k4.remove(f47Var);
        om9Var.j3.O(false);
        om9Var.s3.onContentChanged();
    }

    @Override // qn9
    public final void g(float f) {
        this.a.f = f;
        hm0 hm0Var = this.b;
        om9 om9Var = this.c;
        View L1 = om9Var.L1(hm0Var);
        if (L1 instanceof fj9) {
            ((fj9) L1).o(false);
            L1.invalidate();
        }
        om9Var.s3.onContentChanged();
    }

    @Override // qn9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // qn9
    public final void d(TLRPC.Document document) {
    }

    @Override // qn9
    public final void e(TLRPC.Document document) {
    }

    @Override // qn9
    public final void b(int i, int i2) {
    }
}

// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class bi9 implements nj9 {
    public final /* synthetic */ x17 a;
    public final /* synthetic */ em0 b;
    public final /* synthetic */ ni9 c;

    public /* synthetic */ bi9(ni9 ni9Var, x17 x17Var, em0 em0Var) {
        this.c = ni9Var;
        this.a = x17Var;
        this.b = em0Var;
    }

    @Override // nj9
    public final void d() {
        x17 x17Var = this.a;
        x17Var.a = (byte) 3;
        ni9 ni9Var = this.c;
        ni9Var.k4.remove(x17Var);
        ArrayList arrayList = ni9Var.w3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            ni9Var.j3.O(true);
        }
        ni9Var.s3.onContentChanged();
    }

    @Override // nj9
    public final void h(float f) {
        this.a.f = f;
        em0 em0Var = this.b;
        ni9 ni9Var = this.c;
        View L1 = ni9Var.L1(em0Var);
        if (L1 instanceof kf9) {
            ((kf9) L1).n(false);
            L1.invalidate();
        }
        ni9Var.s3.onContentChanged();
    }

    @Override // nj9
    public final void k(dsb dsbVar) {
        x17 x17Var = this.a;
        x17Var.h = dsbVar;
        x17Var.i = dsbVar;
        x17Var.a = (byte) 2;
        oic oicVar = this.b.b;
        if (oicVar instanceof ric) {
            ((ric) oicVar).audio_id = dsbVar.id;
        }
        ni9 ni9Var = this.c;
        ni9Var.k4.remove(x17Var);
        ni9Var.j3.O(false);
        ni9Var.s3.onContentChanged();
    }

    @Override // nj9
    public final void e(TLRPC.Photo photo) {
    }

    @Override // nj9
    public final void g(dsb dsbVar) {
    }

    @Override // nj9
    public final void j(dsb dsbVar) {
    }

    @Override // nj9
    public final void c(int i, int i2) {
    }
}

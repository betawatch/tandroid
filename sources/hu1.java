// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hu1 extends lp0 {
    public final /* synthetic */ ku1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(ku1 ku1Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.f = ku1Var;
    }

    @Override // lp0
    public final int getSideMenuWidth() {
        bw1 bw1Var = this.f.R;
        int i = bw1.Ed;
        return bw1Var.n7();
    }
}

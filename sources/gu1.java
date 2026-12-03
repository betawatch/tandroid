// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class gu1 extends br0 {
    public final /* synthetic */ ku1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(ku1 ku1Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.M = ku1Var;
    }

    @Override // br0
    public final int getSideMenuWidth() {
        bw1 bw1Var = this.M.R;
        int i = bw1.Ed;
        return bw1Var.n7();
    }
}

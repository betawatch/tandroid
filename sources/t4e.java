// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class t4e extends b43 {
    public final pk7 b;

    public t4e(pk7 pk7Var) {
        super((byte) 4);
        this.b = pk7Var;
    }

    @Override // b43
    public final Object a(Object obj) {
        fq5 fq5Var = (fq5) obj;
        Context b = this.b.b();
        t35.b.getClass();
        return new sne(fq5Var, m45.a(b) >= 204700000 ? new uuc(b, fq5Var) : new o41(b, fq5Var), ugf.c());
    }
}

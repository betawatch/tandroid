// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

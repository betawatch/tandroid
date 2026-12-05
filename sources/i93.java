// default package

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class i93 implements wk0 {
    public static final vmb d = b8f.a(new j50((byte) 1));
    public final ql7 a;
    public final y17 b;
    public final int c;

    public i93(md mdVar) {
        this.b = new y17((Context) mdVar.c, (byte) 20);
        ql7 ql7Var = (ql7) d.get();
        ql7Var.getClass();
        this.a = ql7Var;
        this.c = mdVar.b;
    }

    @Override // wk0
    public final gc6 G(vx6 vx6Var) {
        byte[] bArr = vx6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = vx6Var.n;
        if (uri == null) {
            return null;
        }
        return this.a.a(new h93(this, uri, (byte) 1));
    }

    @Override // wk0
    public final gc6 O(byte[] bArr) {
        return this.a.a(new h93(this, bArr, (byte) 0));
    }
}

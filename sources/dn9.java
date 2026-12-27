// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dn9 {
    public final int a;
    public final TLRPC.InputPeer b;
    public final int c;
    public final byte[] d;
    public final d99 e;
    public final qhe f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public dn9(int i, TLRPC.InputPeer inputPeer, int i2, byte[] bArr, d99 d99Var, qhe qheVar) {
        this.a = i;
        this.b = inputPeer;
        this.c = i2;
        this.d = bArr;
        this.e = d99Var;
        this.f = qheVar;
    }

    public final void a() {
        if (this.h || this.i) {
            return;
        }
        byte b = 1;
        this.i = true;
        o7d o7dVar = new o7d();
        String str = this.g;
        o7dVar.limit = str != null ? 10 : 15;
        o7dVar.peer = this.b;
        o7dVar.id = this.c;
        o7dVar.option = this.d;
        o7dVar.offset = str;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(o7dVar, new oc((byte) 0), new ym9(this, b));
    }
}

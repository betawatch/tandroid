// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class em9 {
    public final int a;
    public final TLRPC.InputPeer b;
    public final int c;
    public final byte[] d;
    public final e89 e;
    public final ege f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public em9(int i, TLRPC.InputPeer inputPeer, int i2, byte[] bArr, e89 e89Var, ege egeVar) {
        this.a = i;
        this.b = inputPeer;
        this.c = i2;
        this.d = bArr;
        this.e = e89Var;
        this.f = egeVar;
    }

    public final void a() {
        if (this.h || this.i) {
            return;
        }
        byte b = 1;
        this.i = true;
        e6d e6dVar = new e6d();
        String str = this.g;
        e6dVar.limit = str != null ? 10 : 15;
        e6dVar.peer = this.b;
        e6dVar.id = this.c;
        e6dVar.option = this.d;
        e6dVar.offset = str;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(e6dVar, new oc((byte) 0), new zl9(this, b));
    }
}

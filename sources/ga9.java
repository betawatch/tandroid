// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ga9 {
    public final int a;
    public final h4c b;
    public final int c;
    public final byte[] d;
    public final nv8 e;
    public final yjf f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public ga9(int i, h4c h4cVar, int i2, byte[] bArr, nv8 nv8Var, yjf yjfVar) {
        this.a = i;
        this.b = h4cVar;
        this.c = i2;
        this.d = bArr;
        this.e = nv8Var;
        this.f = yjfVar;
    }

    public final void a() {
        if (this.h || this.i) {
            return;
        }
        byte b = 1;
        this.i = true;
        kbe kbeVar = new kbe();
        String str = this.g;
        kbeVar.limit = str != null ? 10 : 15;
        kbeVar.peer = this.b;
        kbeVar.id = this.c;
        kbeVar.option = this.d;
        kbeVar.offset = str;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(kbeVar, new mc((byte) 0), new ba9(this, b));
    }
}

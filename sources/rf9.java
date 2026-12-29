// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rf9 {
    public final int a;
    public final g8c b;
    public final int c;
    public final byte[] d;
    public final gz8 e;
    public final ubf f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public rf9(int i, g8c g8cVar, int i2, byte[] bArr, gz8 gz8Var, ubf ubfVar) {
        this.a = i;
        this.b = g8cVar;
        this.c = i2;
        this.d = bArr;
        this.e = gz8Var;
        this.f = ubfVar;
    }

    public final void a() {
        if (this.h || this.i) {
            return;
        }
        byte b = 1;
        this.i = true;
        j2e j2eVar = new j2e();
        String str = this.g;
        j2eVar.limit = str != null ? 10 : 15;
        j2eVar.peer = this.b;
        j2eVar.id = this.c;
        j2eVar.option = this.d;
        j2eVar.offset = str;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(j2eVar, new lc((byte) 0), new mf9(this, b));
    }
}

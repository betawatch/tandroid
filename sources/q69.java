// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q69 {
    public final int a;
    public final r2c b;
    public final int c;
    public final byte[] d;
    public final xs8 e;
    public final xjf f;
    public String g;
    public boolean h;
    public boolean i;
    public final ArrayList j = new ArrayList();

    public q69(int i, r2c r2cVar, int i2, byte[] bArr, xs8 xs8Var, xjf xjfVar) {
        this.a = i;
        this.b = r2cVar;
        this.c = i2;
        this.d = bArr;
        this.e = xs8Var;
        this.f = xjfVar;
    }

    public final void a() {
        if (this.h || this.i) {
            return;
        }
        byte b = 1;
        this.i = true;
        pbe pbeVar = new pbe();
        String str = this.g;
        pbeVar.limit = str != null ? 10 : 15;
        pbeVar.peer = this.b;
        pbeVar.id = this.c;
        pbeVar.option = this.d;
        pbeVar.offset = str;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(pbeVar, new mc((byte) 0), new l69(this, b));
    }
}

// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m9b {
    public boolean a;
    public String b;
    public long c;
    public dm1 d;
    public dm1 e;
    public String f;
    public String g;
    public boolean h;
    public final byte i;
    public final String j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;

    /* JADX WARN: Multi-variable type inference failed */
    public m9b(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, v7f v7fVar) {
        if (this.k) {
            return;
        }
        this.k = true;
        p9e p9eVar = new p9e();
        p9eVar.token = this.f;
        ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(p9eVar, new ata(this, v7fVar, (byte) 7), null, null, 0, i3, 1, true), i2);
    }
}

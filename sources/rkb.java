// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rkb {
    public boolean a;
    public String b;
    public long c;
    public on1 d;
    public on1 e;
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
    public rkb(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, ihe iheVar) {
        if (this.k) {
            return;
        }
        this.k = true;
        rhd rhdVar = new rhd();
        rhdVar.token = this.f;
        ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(rhdVar, new x3b(this, iheVar, (byte) 8), null, null, 0, i3, 1, true), i2);
    }
}

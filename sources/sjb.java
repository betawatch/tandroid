// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sjb {
    public boolean a;
    public String b;
    public long c;
    public nn1 d;
    public nn1 e;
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
    public sjb(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, wfe wfeVar) {
        if (this.k) {
            return;
        }
        this.k = true;
        hgd hgdVar = new hgd();
        hgdVar.token = this.f;
        ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(hgdVar, new z2b(this, wfeVar, (byte) 7), null, null, 0, i3, 1, true), i2);
    }
}

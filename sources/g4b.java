// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g4b {
    public boolean a;
    public String b;
    public long c;
    public ll1 d;
    public ll1 e;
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
    public g4b(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, qjf qjfVar) {
        if (this.k) {
            return;
        }
        this.k = true;
        nle nleVar = new nle();
        nleVar.token = this.f;
        ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(nleVar, new boa(this, qjfVar, (byte) 8), null, null, 0, i3, 1, true), i2);
    }
}

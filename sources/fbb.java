// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fbb {
    public boolean a;
    public String b;
    public long c;
    public em1 d;
    public em1 e;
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
    public fbb(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, mbf mbfVar) {
        if (this.k) {
            return;
        }
        this.k = true;
        mce mceVar = new mce();
        mceVar.token = this.f;
        ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(mceVar, new sua(this, mbfVar, (byte) 8), null, null, 0, i3, 1, true), i2);
    }
}

// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hza {
    public boolean a;
    public String b;
    public long c;
    public el1 d;
    public el1 e;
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
    public hza(String str, int i) {
        this.j = str;
        this.i = i;
    }

    public final void a(int i, int i2, int i3, pjf pjfVar) {
        if (this.k) {
            return;
        }
        this.k = true;
        vle vleVar = new vle();
        vleVar.token = this.f;
        ConnectionsManager.getInstance(i).bindRequestToGuid(ConnectionsManager.getInstance(i).sendRequest(vleVar, new fja(this, pjfVar, (byte) 8), null, null, 0, i3, 1, true), i2);
    }
}

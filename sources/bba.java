// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bba {
    public String a;
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    public r6c f;
    public bmf g;

    public final void a(int i, k1c k1cVar, Runnable runnable) {
        jge jgeVar = new jge();
        jgeVar.peer = new q4c();
        n3c n3cVar = new n3c();
        jgeVar.media = n3cVar;
        n3cVar.file = k1cVar;
        n3cVar.mime_type = this.d;
        ConnectionsManager.getInstance(i).sendRequest(jgeVar, new aba(this, runnable), 2);
    }
}

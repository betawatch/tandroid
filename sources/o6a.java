// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o6a {
    public String a;
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    public b5c f;
    public bmf g;

    public final void a(int i, qzb qzbVar, Runnable runnable) {
        rge rgeVar = new rge();
        rgeVar.peer = new a3c();
        w1c w1cVar = new w1c();
        rgeVar.media = w1cVar;
        w1cVar.file = qzbVar;
        w1cVar.mime_type = this.d;
        ConnectionsManager.getInstance(i).sendRequest(rgeVar, new m6a(this, runnable, (byte) 3), 2);
    }
}

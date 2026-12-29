// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hha {
    public String a;
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    public TLRPC.TL_inputStickerSetItem f;
    public ydf g;

    public final void a(int i, g6c g6cVar, Runnable runnable) {
        i7e i7eVar = new i7e();
        i7eVar.peer = new p8c();
        TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
        i7eVar.media = tL_inputMediaUploadedDocument;
        tL_inputMediaUploadedDocument.file = g6cVar;
        tL_inputMediaUploadedDocument.mime_type = this.d;
        ConnectionsManager.getInstance(i).sendRequest(i7eVar, new gha(this, runnable), 2);
    }
}

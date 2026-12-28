// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ofa {
    public String a;
    public String b;
    public boolean c;
    public String d;
    public boolean e;
    public TLRPC.TL_inputStickerSetItem f;
    public daf g;

    public final void a(int i, p3c p3cVar, Runnable runnable) {
        l4e l4eVar = new l4e();
        l4eVar.peer = new y5c();
        TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
        l4eVar.media = tL_inputMediaUploadedDocument;
        tL_inputMediaUploadedDocument.file = p3cVar;
        tL_inputMediaUploadedDocument.mime_type = this.d;
        ConnectionsManager.getInstance(i).sendRequest(l4eVar, new nfa(this, runnable), 2);
    }
}

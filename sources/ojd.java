// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class ojd {
    public static TLRPC.Document a(TLRPC.MessageMedia messageMedia) {
        if (!messageMedia.alt_documents.isEmpty()) {
            gj7 w1 = gj7.w1(b6f.w0);
            if (!w1.getUserConfig().p() || !w1.W3) {
                return messageMedia.alt_documents.get(0);
            }
        }
        return messageMedia.document;
    }
}

// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class jmd {
    public static TLRPC.Document a(TLRPC.MessageMedia messageMedia) {
        if (!messageMedia.alt_documents.isEmpty()) {
            mk7 w1 = mk7.w1(t9f.w0);
            if (!w1.getUserConfig().p() || !w1.W3) {
                return messageMedia.alt_documents.get(0);
            }
        }
        return messageMedia.document;
    }
}

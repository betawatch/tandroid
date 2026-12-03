// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ubb implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbb b;

    public /* synthetic */ ubb(vbb vbbVar, byte b) {
        this.a = b;
        this.b = vbbVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        vbb vbbVar = this.b;
        switch (b) {
            case 0:
                vdb vdbVar = vbbVar.c;
                vdbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = vdbVar.c0;
                int i = yg7.s5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                vbbVar.c(tL_inputFileStoryDocument);
                break;
            default:
                okc okcVar = (okc) obj;
                vbbVar.G = okcVar;
                vbbVar.F.r0 = okcVar;
                vbbVar.E = okcVar.r / 1000;
                if (!okcVar.b()) {
                    if (new File(vbbVar.F.r0.o).renameTo(new File(vbbVar.e))) {
                        pe4.H(vbbVar.N.a).j0(false, 33554432, vbbVar.e, false);
                        break;
                    }
                } else {
                    MediaController.y().i0(vbbVar.F, false, false, false);
                    break;
                }
                break;
        }
    }
}

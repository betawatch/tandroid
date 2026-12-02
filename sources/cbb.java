// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cbb implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dbb b;

    public /* synthetic */ cbb(dbb dbbVar, byte b) {
        this.a = b;
        this.b = dbbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        dbb dbbVar = this.b;
        switch (b) {
            case 0:
                ddb ddbVar = dbbVar.c;
                ddbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = ddbVar.c0;
                int i = fg7.s5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                dbbVar.c(tL_inputFileStoryDocument);
                break;
            default:
                vjc vjcVar = (vjc) obj;
                dbbVar.G = vjcVar;
                dbbVar.F.r0 = vjcVar;
                dbbVar.E = vjcVar.r / 1000;
                if (!vjcVar.b()) {
                    if (new File(dbbVar.F.r0.o).renameTo(new File(dbbVar.e))) {
                        ud4.H(dbbVar.N.a).j0(false, 33554432, dbbVar.e, false);
                        break;
                    }
                } else {
                    MediaController.z().j0(dbbVar.F, false, false, false);
                    break;
                }
                break;
        }
    }
}

// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kdb implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ldb b;

    public /* synthetic */ kdb(ldb ldbVar, byte b) {
        this.a = b;
        this.b = ldbVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        ldb ldbVar = this.b;
        switch (b) {
            case 0:
                lfb lfbVar = ldbVar.c;
                lfbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = lfbVar.c0;
                int i = kh7.u5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                ldbVar.c(tL_inputFileStoryDocument);
                break;
            default:
                emc emcVar = (emc) obj;
                ldbVar.G = emcVar;
                ldbVar.F.r0 = emcVar;
                ldbVar.E = emcVar.r / 1000;
                if (!emcVar.b()) {
                    if (new File(ldbVar.F.r0.o).renameTo(new File(ldbVar.e))) {
                        ze4.H(ldbVar.N.a).j0(false, 33554432, ldbVar.e, false);
                        break;
                    }
                } else {
                    MediaController.z().j0(ldbVar.F, false, false, false);
                    break;
                }
                break;
        }
    }
}

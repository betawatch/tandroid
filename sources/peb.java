// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class peb implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qeb b;

    public /* synthetic */ peb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                pgb pgbVar = qebVar.c;
                pgbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = pgbVar.c0;
                int i = xi7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                qebVar.c(tL_inputFileStoryDocument);
                break;
            default:
                gnc gncVar = (gnc) obj;
                qebVar.G = gncVar;
                qebVar.F.r0 = gncVar;
                qebVar.E = gncVar.r / 1000;
                if (!gncVar.b()) {
                    if (new File(qebVar.F.r0.o).renameTo(new File(qebVar.e))) {
                        hf4.H(qebVar.N.a).j0(false, 33554432, qebVar.e, false);
                        break;
                    }
                } else {
                    MediaController.z().j0(qebVar.F, false, false, false);
                    break;
                }
                break;
        }
    }
}

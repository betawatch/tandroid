// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tnb implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ unb b;

    public /* synthetic */ tnb(unb unbVar, byte b) {
        this.a = b;
        this.b = unbVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        unb unbVar = this.b;
        switch (b) {
            case 0:
                aqb aqbVar = unbVar.c;
                aqbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = aqbVar.c0;
                int i = ep7.z5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                unbVar.c(tL_inputFileStoryDocument);
                break;
            default:
                byc bycVar = (byc) obj;
                unbVar.J = bycVar;
                unbVar.I.r0 = bycVar;
                unbVar.H = bycVar.r / 1000;
                if (!bycVar.b()) {
                    if (new File(unbVar.I.r0.o).renameTo(new File(unbVar.e))) {
                        kj4.H(unbVar.Q.a).j0(false, 33554432, unbVar.e, false);
                        break;
                    }
                } else {
                    MediaController.x().e0(unbVar.I, false, false, false);
                    break;
                }
                break;
        }
    }
}

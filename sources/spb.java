// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class spb implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tpb b;

    public /* synthetic */ spb(tpb tpbVar, byte b) {
        this.a = b;
        this.b = tpbVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        tpb tpbVar = this.b;
        switch (b) {
            case 0:
                bsb bsbVar = tpbVar.c;
                bsbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = bsbVar.c0;
                int i = pq7.A5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                tpbVar.c(tL_inputFileStoryDocument);
                break;
            default:
                n0d n0dVar = (n0d) obj;
                tpbVar.J = n0dVar;
                tpbVar.I.r0 = n0dVar;
                tpbVar.H = n0dVar.r / 1000;
                if (!n0dVar.b()) {
                    if (new File(tpbVar.I.r0.o).renameTo(new File(tpbVar.e))) {
                        ok4.I(tpbVar.Q.a).k0(false, 33554432, tpbVar.e, false);
                        break;
                    }
                } else {
                    MediaController.x().e0(tpbVar.I, false, false, false);
                    break;
                }
                break;
        }
    }
}

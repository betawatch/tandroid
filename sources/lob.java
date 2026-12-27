// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lob implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mob b;

    public /* synthetic */ lob(mob mobVar, byte b) {
        this.a = b;
        this.b = mobVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        mob mobVar = this.b;
        switch (b) {
            case 0:
                vqb vqbVar = mobVar.c;
                vqbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = vqbVar.c0;
                int i = wp7.A5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                mobVar.c(tL_inputFileStoryDocument);
                break;
            default:
                die dieVar = (die) obj;
                mobVar.J = dieVar;
                mobVar.I.r0 = dieVar;
                mobVar.H = dieVar.r / 1000;
                if (!dieVar.b()) {
                    if (new File(mobVar.I.r0.o).renameTo(new File(mobVar.e))) {
                        gk4.I(mobVar.Q.a).k0(false, 33554432, mobVar.e, false);
                        break;
                    }
                } else {
                    MediaController.x().e0(mobVar.I, false, false, false);
                    break;
                }
                break;
        }
    }
}

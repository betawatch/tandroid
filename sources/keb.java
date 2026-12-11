// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class keb implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ leb b;

    public /* synthetic */ keb(leb lebVar, byte b) {
        this.a = b;
        this.b = lebVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        leb lebVar = this.b;
        switch (b) {
            case 0:
                kgb kgbVar = lebVar.c;
                kgbVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = kgbVar.c0;
                int i = li7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                lebVar.c(tL_inputFileStoryDocument);
                break;
            default:
                wmc wmcVar = (wmc) obj;
                lebVar.G = wmcVar;
                lebVar.F.r0 = wmcVar;
                lebVar.E = wmcVar.r / 1000;
                if (!wmcVar.b()) {
                    if (new File(lebVar.F.r0.o).renameTo(new File(lebVar.e))) {
                        gf4.H(lebVar.N.a).j0(false, 33554432, lebVar.e, false);
                        break;
                    }
                } else {
                    MediaController.y().f0(lebVar.F, false, false, false);
                    break;
                }
                break;
        }
    }
}

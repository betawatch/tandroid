// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class agb implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bgb b;

    public /* synthetic */ agb(bgb bgbVar, byte b) {
        this.a = b;
        this.b = bgbVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        bgb bgbVar = this.b;
        switch (b) {
            case 0:
                gib gibVar = bgbVar.c;
                gibVar.c0 = (TLRPC.Document) obj;
                TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
                TLRPC.Document document = gibVar.c0;
                int i = mj7.w5;
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = document.id;
                tL_inputDocument.access_hash = document.access_hash;
                tL_inputDocument.file_reference = document.file_reference;
                tL_inputFileStoryDocument.doc = tL_inputDocument;
                bgbVar.c(tL_inputFileStoryDocument);
                break;
            default:
                zoc zocVar = (zoc) obj;
                bgbVar.G = zocVar;
                bgbVar.F.r0 = zocVar;
                bgbVar.E = zocVar.r / 1000;
                if (!zocVar.b()) {
                    if (new File(bgbVar.F.r0.o).renameTo(new File(bgbVar.e))) {
                        xf4.H(bgbVar.N.a).j0(false, 33554432, bgbVar.e, false);
                        break;
                    }
                } else {
                    MediaController.y().e0(bgbVar.F, false, false, false);
                    break;
                }
                break;
        }
    }
}

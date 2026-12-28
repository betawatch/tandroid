// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class beb implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ceb b;

    public /* synthetic */ beb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        ceb cebVar = this.b;
        switch (b) {
            case 0:
                kgb kgbVar = cebVar.c;
                kgbVar.c0 = (TLRPC.Document) obj;
                a4c a4cVar = new a4c();
                TLRPC.Document document = kgbVar.c0;
                int i = gj7.A5;
                i3c i3cVar = new i3c((byte) 0);
                i3cVar.id = document.id;
                i3cVar.access_hash = document.access_hash;
                i3cVar.file_reference = document.file_reference;
                a4cVar.doc = i3cVar;
                cebVar.c(a4cVar);
                break;
            default:
                daf dafVar = (daf) obj;
                cebVar.J = dafVar;
                cebVar.I.r0 = dafVar;
                cebVar.H = dafVar.r / 1000;
                if (!dafVar.b()) {
                    if (new File(cebVar.I.r0.o).renameTo(new File(cebVar.e))) {
                        og4.I(cebVar.Q.a).k0(false, 33554432, cebVar.e, false);
                        break;
                    }
                } else {
                    MediaController.x().e0(cebVar.I, false, false, false);
                    break;
                }
                break;
        }
    }
}

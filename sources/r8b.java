// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class r8b implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8b b;

    public /* synthetic */ r8b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                bbb bbbVar = s8bVar.c;
                bbbVar.c0 = (TLRPC.Document) obj;
                v1c v1cVar = new v1c();
                TLRPC.Document document = bbbVar.c0;
                int i = gg7.A5;
                d1c d1cVar = new d1c((byte) 0);
                d1cVar.id = document.id;
                d1cVar.access_hash = document.access_hash;
                d1cVar.file_reference = document.file_reference;
                v1cVar.doc = d1cVar;
                s8bVar.c(v1cVar);
                break;
            default:
                bmf bmfVar = (bmf) obj;
                s8bVar.J = bmfVar;
                s8bVar.I.r0 = bmfVar;
                s8bVar.H = bmfVar.r / 1000;
                if (!bmfVar.b()) {
                    if (new File(s8bVar.I.r0.o).renameTo(new File(s8bVar.e))) {
                        le4.I(s8bVar.Q.a).k0(false, 33554432, s8bVar.e, false);
                        break;
                    }
                } else {
                    MediaController.x().e0(s8bVar.I, false, false, false);
                    break;
                }
                break;
        }
    }
}

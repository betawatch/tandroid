// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class m3b implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n3b b;

    public /* synthetic */ m3b(n3b n3bVar, byte b) {
        this.a = b;
        this.b = n3bVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        n3b n3bVar = this.b;
        switch (b) {
            case 0:
                s5b s5bVar = n3bVar.c;
                s5bVar.c0 = (dsb) obj;
                b0c b0cVar = new b0c();
                dsb dsbVar = s5bVar.c0;
                int i = rd7.A5;
                izb izbVar = new izb((byte) 0);
                izbVar.id = dsbVar.id;
                izbVar.access_hash = dsbVar.access_hash;
                izbVar.file_reference = dsbVar.file_reference;
                b0cVar.doc = izbVar;
                n3bVar.c(b0cVar);
                break;
            default:
                bmf bmfVar = (bmf) obj;
                n3bVar.J = bmfVar;
                n3bVar.I.r0 = bmfVar;
                n3bVar.H = bmfVar.r / 1000;
                if (!bmfVar.b()) {
                    if (new File(n3bVar.I.r0.o).renameTo(new File(n3bVar.e))) {
                        sc4.I(n3bVar.Q.a).k0(false, 33554432, n3bVar.e, false);
                        break;
                    }
                } else {
                    MediaController.x().e0(n3bVar.I, false, false, false);
                    break;
                }
                break;
        }
    }
}

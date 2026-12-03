// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class g4d implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h4d b;

    public /* synthetic */ g4d(h4d h4dVar, byte b) {
        this.a = b;
        this.b = h4dVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        h4d h4dVar = this.b;
        j4d j4dVar = (j4d) obj;
        switch (b) {
            case 0:
                h4dVar.l = null;
                h4dVar.i = true;
                TLRPC.TL_webPage tL_webPage = h4dVar.j;
                if (tL_webPage != null) {
                    j4d.o(tL_webPage);
                }
                h4dVar.j = j4dVar.c;
                h4dVar.c();
                break;
            default:
                h4dVar.l = null;
                h4dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = h4dVar.j;
                if (tL_webPage2 != null) {
                    j4d.o(tL_webPage2);
                }
                h4dVar.j = j4dVar.c;
                h4dVar.c();
                break;
        }
    }
}

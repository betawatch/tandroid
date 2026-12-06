// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class c6d implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d6d b;

    public /* synthetic */ c6d(d6d d6dVar, byte b) {
        this.a = b;
        this.b = d6dVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        d6d d6dVar = this.b;
        f6d f6dVar = (f6d) obj;
        switch (b) {
            case 0:
                d6dVar.l = null;
                d6dVar.i = true;
                TLRPC.TL_webPage tL_webPage = d6dVar.j;
                if (tL_webPage != null) {
                    f6d.o(tL_webPage);
                }
                d6dVar.j = f6dVar.c;
                d6dVar.c();
                break;
            default:
                d6dVar.l = null;
                d6dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = d6dVar.j;
                if (tL_webPage2 != null) {
                    f6d.o(tL_webPage2);
                }
                d6dVar.j = f6dVar.c;
                d6dVar.c();
                break;
        }
    }
}

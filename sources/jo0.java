// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ mkc e;

    public /* synthetic */ jo0(TLRPC.Chat chat, int i, ArrayList arrayList, mkc mkcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = mkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mkc mkcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    ro0.o(i, arrayList);
                }
                mkcVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    ro0.o(i, arrayList);
                }
                mkcVar.a(arrayList);
                break;
        }
    }
}

// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ cnc e;

    public /* synthetic */ po0(TLRPC.Chat chat, int i, ArrayList arrayList, cnc cncVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = cncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cnc cncVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    xo0.o(i, arrayList);
                }
                cncVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    xo0.o(i, arrayList);
                }
                cncVar.a(arrayList);
                break;
        }
    }
}

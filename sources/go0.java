// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ rfc e;

    public /* synthetic */ go0(TLRPC.Chat chat, int i, ArrayList arrayList, rfc rfcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = rfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rfc rfcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    oo0.o(i, arrayList);
                }
                rfcVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    oo0.o(i, arrayList);
                }
                rfcVar.a(arrayList);
                break;
        }
    }
}

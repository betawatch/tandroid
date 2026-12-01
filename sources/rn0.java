// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ shc e;

    public /* synthetic */ rn0(TLRPC.Chat chat, int i, ArrayList arrayList, shc shcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = shcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        shc shcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    zn0.o(i, arrayList);
                }
                shcVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    zn0.o(i, arrayList);
                }
                shcVar.a(arrayList);
                break;
        }
    }
}

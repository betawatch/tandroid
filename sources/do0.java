// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ pic e;

    public /* synthetic */ do0(TLRPC.Chat chat, int i, ArrayList arrayList, pic picVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = picVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pic picVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    lo0.o(i, arrayList);
                }
                picVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    lo0.o(i, arrayList);
                }
                picVar.a(arrayList);
                break;
        }
    }
}

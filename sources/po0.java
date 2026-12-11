// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class po0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ xkc e;

    public /* synthetic */ po0(TLRPC.Chat chat, int i, ArrayList arrayList, xkc xkcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = xkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xkc xkcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    xo0.o(i, arrayList);
                }
                xkcVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    xo0.o(i, arrayList);
                }
                xkcVar.a(arrayList);
                break;
        }
    }
}

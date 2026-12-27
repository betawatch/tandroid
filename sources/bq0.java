// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ qhe e;

    public /* synthetic */ bq0(TLRPC.Chat chat, int i, ArrayList arrayList, qhe qheVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = qheVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qhe qheVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    jq0.o(i, arrayList);
                }
                qheVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    jq0.o(i, arrayList);
                }
                qheVar.a(arrayList);
                break;
        }
    }
}

// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ege e;

    public /* synthetic */ bq0(TLRPC.Chat chat, int i, ArrayList arrayList, ege egeVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = egeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ege egeVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    jq0.o(i, arrayList);
                }
                egeVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    jq0.o(i, arrayList);
                }
                egeVar.a(arrayList);
                break;
        }
    }
}

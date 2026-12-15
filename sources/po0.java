// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ qmc e;

    public /* synthetic */ po0(TLRPC.Chat chat, int i, ArrayList arrayList, qmc qmcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = qmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    xo0.o(i, arrayList);
                }
                qmcVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    xo0.o(i, arrayList);
                }
                qmcVar.a(arrayList);
                break;
        }
    }
}

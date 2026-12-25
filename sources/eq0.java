// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ cxc e;

    public /* synthetic */ eq0(TLRPC.Chat chat, int i, ArrayList arrayList, cxc cxcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = cxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cxc cxcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    mq0.o(i, arrayList);
                }
                cxcVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    mq0.o(i, arrayList);
                }
                cxcVar.a(arrayList);
                break;
        }
    }
}

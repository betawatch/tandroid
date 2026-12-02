// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ vhc e;

    public /* synthetic */ rn0(TLRPC.Chat chat, int i, ArrayList arrayList, vhc vhcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = vhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vhc vhcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    zn0.o(i, arrayList);
                }
                vhcVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    zn0.o(i, arrayList);
                }
                vhcVar.a(arrayList);
                break;
        }
    }
}

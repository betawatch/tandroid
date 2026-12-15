// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ zmc e;

    public /* synthetic */ po0(TLRPC.Chat chat, int i, ArrayList arrayList, zmc zmcVar, byte b) {
        this.a = b;
        this.b = chat;
        this.c = i;
        this.d = arrayList;
        this.e = zmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zmc zmcVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat == null) {
                    xo0.o(i, arrayList);
                }
                zmcVar.a(arrayList);
                break;
            default:
                if (chat == null) {
                    xo0.o(i, arrayList);
                }
                zmcVar.a(arrayList);
                break;
        }
    }
}

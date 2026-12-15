// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg4 b;
    public final /* synthetic */ TLRPC.TL_messages_sendMedia c;
    public final /* synthetic */ Object[] d;

    public /* synthetic */ rg4(yg4 yg4Var, TLRPC.TL_messages_sendMedia tL_messages_sendMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = yg4Var;
        this.c = tL_messages_sendMedia;
        this.d = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        yg4 yg4Var = this.b;
        switch (b) {
            case 0:
                yg4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (dga) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
            default:
                yg4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (dga) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
        }
    }
}

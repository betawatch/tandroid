// default package

import java.util.ArrayList;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class pg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg4 b;
    public final /* synthetic */ TLMethod_ephemeral_sendMessage c;
    public final /* synthetic */ Object[] d;

    public /* synthetic */ pg4(vg4 vg4Var, TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage, Object[] objArr, byte b) {
        this.a = b;
        this.b = vg4Var;
        this.c = tLMethod_ephemeral_sendMessage;
        this.d = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        vg4 vg4Var = this.b;
        switch (b) {
            case 0:
                vg4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (bia) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
            default:
                vg4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (bia) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
        }
    }
}

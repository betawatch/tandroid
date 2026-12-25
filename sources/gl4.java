// default package

import java.util.ArrayList;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class gl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ol4 b;
    public final /* synthetic */ TLMethod_messages_sendMultiMedia c;
    public final /* synthetic */ Object[] d;

    public /* synthetic */ gl4(ol4 ol4Var, TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = ol4Var;
        this.c = tLMethod_messages_sendMultiMedia;
        this.d = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        ol4 ol4Var = this.b;
        switch (b) {
            case 0:
                ol4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (qoa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
            default:
                ol4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (qoa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
        }
    }
}

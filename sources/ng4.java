// default package

import java.util.ArrayList;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ng4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg4 b;
    public final /* synthetic */ TLMethod_messages_sendMultiMedia c;
    public final /* synthetic */ Object[] d;

    public /* synthetic */ ng4(vg4 vg4Var, TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = vg4Var;
        this.c = tLMethod_messages_sendMultiMedia;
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

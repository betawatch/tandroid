// default package

import java.util.ArrayList;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class il4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql4 b;
    public final /* synthetic */ TLMethod_messages_sendMultiMedia c;
    public final /* synthetic */ Object[] d;

    public /* synthetic */ il4(ql4 ql4Var, TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = ql4Var;
        this.c = tLMethod_messages_sendMultiMedia;
        this.d = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        ql4 ql4Var = this.b;
        switch (b) {
            case 0:
                ql4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (qpa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
            default:
                ql4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (qpa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
        }
    }
}

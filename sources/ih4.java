// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ih4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh4 b;
    public final /* synthetic */ y2e c;
    public final /* synthetic */ Object[] d;

    public /* synthetic */ ih4(qh4 qh4Var, y2e y2eVar, Object[] objArr, byte b) {
        this.a = b;
        this.b = qh4Var;
        this.c = y2eVar;
        this.d = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        qh4 qh4Var = this.b;
        switch (b) {
            case 0:
                qh4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (hfa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
            default:
                qh4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (hfa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
        }
    }
}

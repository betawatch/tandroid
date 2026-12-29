// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class lh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh4 b;
    public final /* synthetic */ wwd c;
    public final /* synthetic */ Object[] d;

    public /* synthetic */ lh4(rh4 rh4Var, wwd wwdVar, Object[] objArr, byte b) {
        this.a = b;
        this.b = rh4Var;
        this.c = wwdVar;
        this.d = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        rh4 rh4Var = this.b;
        switch (b) {
            case 0:
                rh4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (aha) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
            default:
                rh4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (aha) objArr[4], ((Boolean) objArr[5]).booleanValue());
                break;
        }
    }
}

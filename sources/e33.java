// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e33 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ e33(boolean[] zArr, mv6 mv6Var, boolean[] zArr2, xmc xmcVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = mv6Var;
        this.c = zArr2;
        this.f = xmcVar;
        this.h = iArr;
        this.d = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        int i = this.d;
        Object obj3 = this.e;
        boolean[] zArr = this.c;
        boolean[] zArr2 = this.b;
        switch (b) {
            case 0:
                xmc xmcVar = (xmc) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((mv6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    xmcVar.a(null);
                }
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                    break;
                }
                break;
            default:
                Context context = (Context) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                hv0 hv0Var = (hv0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    vla.e(context, i, user.id);
                    hv0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e33(boolean[] zArr, boolean[] zArr2, Context context, int i, TLRPC.User user, hv0 hv0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = user;
        this.h = hv0Var;
    }
}

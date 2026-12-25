// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class k53 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ k53(boolean[] zArr, g27 g27Var, boolean[] zArr2, cxc cxcVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = g27Var;
        this.c = zArr2;
        this.f = cxcVar;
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
                cxc cxcVar = (cxc) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((g27) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    cxcVar.a(null);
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
                tw0 tw0Var = (tw0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    mua.e(context, i, user.id);
                    tw0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ k53(boolean[] zArr, boolean[] zArr2, Context context, int i, TLRPC.User user, tw0 tw0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = user;
        this.h = tw0Var;
    }
}

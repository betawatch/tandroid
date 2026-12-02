// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r13 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ r13(boolean[] zArr, ks6 ks6Var, boolean[] zArr2, vhc vhcVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = ks6Var;
        this.c = zArr2;
        this.f = vhcVar;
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
                vhc vhcVar = (vhc) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((ks6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    vhcVar.a(null);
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
                ku0 ku0Var = (ku0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    mha.e(context, i, user.id);
                    ku0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ r13(boolean[] zArr, boolean[] zArr2, Context context, int i, TLRPC.User user, ku0 ku0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = user;
        this.h = ku0Var;
    }
}

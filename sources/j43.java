// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j43 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ j43(boolean[] zArr, i17 i17Var, boolean[] zArr2, yvc yvcVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = i17Var;
        this.c = zArr2;
        this.f = yvcVar;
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
                yvc yvcVar = (yvc) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((i17) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    yvcVar.a(null);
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
                vv0 vv0Var = (vv0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    wta.e(context, i, user.id);
                    vv0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j43(boolean[] zArr, boolean[] zArr2, Context context, int i, TLRPC.User user, vv0 vv0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = user;
        this.h = vv0Var;
    }
}

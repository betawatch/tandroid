// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c33 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ c33(boolean[] zArr, rw6 rw6Var, boolean[] zArr2, cqc cqcVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = rw6Var;
        this.c = zArr2;
        this.f = cqcVar;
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
                cqc cqcVar = (cqc) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((rw6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    cqcVar.a(null);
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
                dv0 dv0Var = (dv0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    wna.e(context, i, user.id);
                    dv0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ c33(boolean[] zArr, boolean[] zArr2, Context context, int i, TLRPC.User user, dv0 dv0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = user;
        this.h = dv0Var;
    }
}

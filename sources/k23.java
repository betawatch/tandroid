// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k23 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ k23(boolean[] zArr, pt6 pt6Var, boolean[] zArr2, fkc fkcVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = pt6Var;
        this.c = zArr2;
        this.f = fkcVar;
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
                fkc fkcVar = (fkc) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((pt6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    fkcVar.a(null);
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
                xu0 xu0Var = (xu0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    ija.e(context, i, user.id);
                    xu0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ k23(boolean[] zArr, boolean[] zArr2, Context context, int i, TLRPC.User user, xu0 xu0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = user;
        this.h = xu0Var;
    }
}

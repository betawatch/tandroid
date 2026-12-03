// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l23 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ l23(boolean[] zArr, ft6 ft6Var, boolean[] zArr2, qic qicVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = ft6Var;
        this.c = zArr2;
        this.f = qicVar;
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
                qic qicVar = (qic) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((ft6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    qicVar.a(null);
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
                    bia.e(context, i, user.id);
                    xu0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ l23(boolean[] zArr, boolean[] zArr2, Context context, int i, TLRPC.User user, xu0 xu0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = user;
        this.h = xu0Var;
    }
}

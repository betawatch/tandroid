// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p23 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ p23(boolean[] zArr, vt6 vt6Var, boolean[] zArr2, mkc mkcVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = vt6Var;
        this.c = zArr2;
        this.f = mkcVar;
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
                mkc mkcVar = (mkc) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((vt6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    mkcVar.a(null);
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
                cv0 cv0Var = (cv0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    tja.e(context, i, user.id);
                    cv0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ p23(boolean[] zArr, boolean[] zArr2, Context context, int i, TLRPC.User user, cv0 cv0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = user;
        this.h = cv0Var;
    }
}

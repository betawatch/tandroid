// default package

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v03 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ v03(boolean[] zArr, jt6 jt6Var, boolean[] zArr2, yjf yjfVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = jt6Var;
        this.c = zArr2;
        this.f = yjfVar;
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
                yjf yjfVar = (yjf) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((jt6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    yjfVar.a(null);
                }
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                    break;
                }
                break;
            default:
                Context context = (Context) obj3;
                s8d s8dVar = (s8d) obj2;
                ev0 ev0Var = (ev0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    ega.e(context, i, s8dVar.id);
                    ev0Var.a(Boolean.TRUE, "cancelled");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ v03(boolean[] zArr, boolean[] zArr2, Context context, int i, s8d s8dVar, ev0 ev0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = s8dVar;
        this.h = ev0Var;
    }
}

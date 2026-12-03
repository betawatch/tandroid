// default package

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lf(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e eVar = (e) obj2;
                Activity activity = (Activity) obj;
                pl.v1((qj) obj3);
                if (eVar != null) {
                    pl.X2(activity, eVar.getClassGuid());
                    break;
                }
                break;
            case 1:
                ((qic) obj3).a(Integer.valueOf(((ji) obj).getValue() + (((hi) obj2).getValue() * 60)));
                break;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                pl.v1((pz) obj3);
                if (eVar2 != null) {
                    pl.X2(activity2, eVar2.getClassGuid());
                    break;
                }
                break;
            case 3:
                rr0 rr0Var = (rr0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                xu0 xu0Var = (xu0) obj;
                rr0Var.getClass();
                if (!zArr[0]) {
                    rr0Var.d = true;
                    rr0Var.e = false;
                    rr0Var.j();
                    Iterator it = rr0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    xu0Var.a(Boolean.TRUE, Boolean.FALSE);
                    break;
                }
                break;
            case 4:
                pw0 pw0Var = (pw0) obj3;
                nw0 nw0Var = (nw0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    pw0Var.u(nw0Var, "popup_closed", new JSONObject());
                }
                pw0Var.d0 = null;
                pw0Var.f0 = System.currentTimeMillis();
                break;
            case 5:
                int i = ChatActivityEnterView.Y7;
                ((lc) obj2).Q.remove((d02) obj);
                ((ChatActivityEnterView) obj3).M0 = null;
                break;
            case 6:
                sl6 sl6Var = (sl6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (sl6Var.d0 == ((qd) obj2)) {
                    sl6Var.d0 = null;
                }
                if (!zArr2[0] && sl6Var.o()) {
                    sl6Var.t(false);
                    break;
                }
                break;
            case 7:
                pl.v1((az8) obj2);
                pl.X2((Activity) obj, ((pz8) obj3).a.getClassGuid());
                break;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                qic qicVar = (qic) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    qicVar.a("USER_DECLINED");
                    break;
                }
                break;
        }
    }
}

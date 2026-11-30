// default package

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bf(Object obj, Object obj2, Object obj3, byte b) {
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
                gl.u1((hj) obj3);
                if (eVar != null) {
                    gl.W2(activity, eVar.getClassGuid());
                    break;
                }
                break;
            case 1:
                ((gfc) obj3).a(Integer.valueOf(((ai) obj).getValue() + (((yh) obj2).getValue() * 60)));
                break;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                gl.u1((py) obj3);
                if (eVar2 != null) {
                    gl.W2(activity2, eVar2.getClassGuid());
                    break;
                }
                break;
            case 3:
                tq0 tq0Var = (tq0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                yt0 yt0Var = (yt0) obj;
                tq0Var.getClass();
                if (!zArr[0]) {
                    tq0Var.d = true;
                    tq0Var.e = false;
                    tq0Var.j();
                    Iterator it = tq0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    yt0Var.a(Boolean.TRUE, Boolean.FALSE);
                    break;
                }
                break;
            case 4:
                rv0 rv0Var = (rv0) obj3;
                pv0 pv0Var = (pv0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    rv0Var.u(pv0Var, "popup_closed", new JSONObject());
                }
                rv0Var.d0 = null;
                rv0Var.f0 = System.currentTimeMillis();
                break;
            case 5:
                int i = ChatActivityEnterView.X7;
                ((cc) obj2).Q.remove((ez1) obj);
                ((ChatActivityEnterView) obj3).M0 = null;
                break;
            case 6:
                ui6 ui6Var = (ui6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (ui6Var.d0 == ((hd) obj2)) {
                    ui6Var.d0 = null;
                }
                if (!zArr2[0] && ui6Var.o()) {
                    ui6Var.t(false);
                    break;
                }
                break;
            case 7:
                gl.u1((vv8) obj2);
                gl.W2((Activity) obj, ((kw8) obj3).a.getClassGuid());
                break;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                gfc gfcVar = (gfc) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    gfcVar.a("USER_DECLINED");
                    break;
                }
                break;
        }
    }
}

// default package

import android.app.Activity;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ui implements re, v69, bk0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ui(ck0 ck0Var, Activity activity, j5 j5Var, m8c m8cVar, List list, thg thgVar) {
        this.a = (byte) 1;
        this.c = ck0Var;
        this.d = activity;
        this.b = j5Var;
        this.e = m8cVar;
        this.f = list;
        this.h = thgVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // v69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(fk0 fk0Var, List list) {
        ck0 ck0Var = (ck0) this.c;
        Activity activity = (Activity) this.d;
        j5 j5Var = (j5) this.b;
        m8c m8cVar = (m8c) this.e;
        List list2 = (List) this.f;
        thg thgVar = (thg) this.h;
        if (fk0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(fk0Var.a);
            sb.append(" ");
            g59.r(fk0Var.c, sb);
            ck0Var.l(activity, j5Var, m8cVar, list2, thgVar, false);
            return;
        }
        tg4.b("BillingController.launchBillingFlow, checked consumables: OK");
        jf7 jf7Var = new jf7((Object) ck0Var, (Object) activity, (Object) j5Var, (Object) m8cVar, (Object) list2, (Object) thgVar, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((dk0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            tg4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            uj0 uj0Var = ck0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                ji6.l("Purchase token must be set");
                                return;
                            } else {
                                lv2 lv2Var = new lv2((byte) 0);
                                lv2Var.b = b;
                                uj0Var.a(lv2Var, new qi(purchase, arrayList, str, atomicInteger, jf7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                g1 a = fk0.a();
                a.a = 0;
                ck0Var.m(a.a(), Collections.singletonList(purchase), new jy6((Object) arrayList, (Object) atomicInteger, (Object) jf7Var, (byte) 16));
            }
        }
        if (atomicInteger.get() == 0) {
            jf7Var.run();
        }
    }

    @Override // bk0
    public final void e(fk0 fk0Var, List list) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 2:
                q8c q8cVar = (q8c) obj6;
                q8cVar.currency = ((ix8) list.get(0)).a().c;
                q8cVar.amount = (long) (Math.pow(10.0d, ck0.h().g(((ckc) obj5).currency)) * (r0.b / 1000000.0d));
                r4e r4eVar = new r4e();
                r4eVar.purpose = q8cVar;
                ((ConnectionsManager) obj4).sendRequest(r4eVar, new ip0(obj3, (Object) list, (Object) fk0Var, obj2, obj, (Object) q8cVar, (byte) 0));
                break;
            default:
                p8c p8cVar = (p8c) obj6;
                p8cVar.currency = ((ix8) list.get(0)).a().c;
                p8cVar.amount = (long) (Math.pow(10.0d, ck0.h().g(((ckc) obj5).currency)) * (r0.b / 1000000.0d));
                r4e r4eVar2 = new r4e();
                r4eVar2.purpose = p8cVar;
                ((ConnectionsManager) obj4).sendRequest(r4eVar2, new ip0(obj3, (Object) list, (Object) fk0Var, obj2, obj, (Object) p8cVar, (byte) 1));
                break;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                qzc qzcVar = (qzc) obj6;
                j5 j5Var = (j5) obj5;
                yv1 yv1Var = (yv1) obj4;
                tub tubVar = (tub) obj3;
                xa7 xa7Var = (xa7) obj2;
                ni2[] ni2VarArr = (ni2[]) obj;
                if (qzcVar != null) {
                    xl7 b0 = xl7.b0(j5Var.a);
                    b0.a.b(new xj7(b0, yv1Var.a(), qzcVar.id, (byte) 3));
                } else {
                    xl7 b02 = xl7.b0(j5Var.a);
                    b02.a.b(new xj7(b02, yv1Var.a(), -tubVar.id, (byte) 3));
                }
                btd btdVar = new btd();
                btdVar.msg_id = xa7Var.j1();
                btdVar.delete_message = true;
                btdVar.delete_history = true;
                if (ni2VarArr[0].b()) {
                    btdVar.report_spam = true;
                    if (yv1Var.getParentActivity() != null) {
                        yv1Var.o6();
                        UndoView undoView = yv1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(j5Var.a).sendRequest(btdVar, new fg(j5Var, b2));
                break;
            default:
                g98 g98Var = (g98) obj6;
                u98 u98Var = g98Var.a;
                u98Var.c0[0].setText((String) obj5);
                u98Var.c0[1].setText((String) obj4);
                u98Var.c0[2].setText((String) obj3);
                u98Var.Y1(true, true);
                g98Var.c((su7) obj2, (jf4) obj);
                break;
        }
    }

    public /* synthetic */ ui(qzc qzcVar, j5 j5Var, yv1 yv1Var, tub tubVar, xa7 xa7Var, ni2[] ni2VarArr, wie wieVar) {
        this.a = (byte) 0;
        this.c = qzcVar;
        this.b = j5Var;
        this.d = yv1Var;
        this.e = tubVar;
        this.f = xa7Var;
        this.h = ni2VarArr;
    }

    public /* synthetic */ ui(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}

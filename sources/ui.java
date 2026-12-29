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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ui implements re, o89, bk0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ui(ck0 ck0Var, Activity activity, j5 j5Var, dbc dbcVar, List list, nlg nlgVar) {
        this.a = (byte) 1;
        this.c = ck0Var;
        this.d = activity;
        this.b = j5Var;
        this.e = dbcVar;
        this.f = list;
        this.h = nlgVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // o89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(fk0 fk0Var, List list) {
        ck0 ck0Var = (ck0) this.c;
        Activity activity = (Activity) this.d;
        j5 j5Var = (j5) this.b;
        dbc dbcVar = (dbc) this.e;
        List list2 = (List) this.f;
        nlg nlgVar = (nlg) this.h;
        if (fk0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(fk0Var.a);
            sb.append(" ");
            y69.r(fk0Var.c, sb);
            ck0Var.l(activity, j5Var, dbcVar, list2, nlgVar, false);
            return;
        }
        ug4.b("BillingController.launchBillingFlow, checked consumables: OK");
        qg7 qg7Var = new qg7((Object) ck0Var, (Object) activity, (Object) j5Var, (Object) dbcVar, (Object) list2, (Object) nlgVar, (byte) 2);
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
                            ug4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            uj0 uj0Var = ck0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                ej6.j("Purchase token must be set");
                                return;
                            } else {
                                mv2 mv2Var = new mv2();
                                mv2Var.b = b;
                                uj0Var.a(mv2Var, new qi(purchase, arrayList, str, atomicInteger, qg7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                g1 a = fk0.a();
                a.a = 0;
                ck0Var.m(a.a(), Collections.singletonList(purchase), new qz6((Object) arrayList, (Object) atomicInteger, (Object) qg7Var, (byte) 17));
            }
        }
        if (atomicInteger.get() == 0) {
            qg7Var.run();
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
                hbc hbcVar = (hbc) obj6;
                hbcVar.currency = ((zy8) list.get(0)).a().c;
                hbcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(((umc) obj5).currency)) * (r0.b / 1000000.0d));
                o7e o7eVar = new o7e();
                o7eVar.purpose = hbcVar;
                ((ConnectionsManager) obj4).sendRequest(o7eVar, new ip0(obj3, (Object) list, (Object) fk0Var, obj2, obj, (Object) hbcVar, (byte) 0));
                break;
            default:
                gbc gbcVar = (gbc) obj6;
                gbcVar.currency = ((zy8) list.get(0)).a().c;
                gbcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(((umc) obj5).currency)) * (r0.b / 1000000.0d));
                o7e o7eVar2 = new o7e();
                o7eVar2.purpose = gbcVar;
                ((ConnectionsManager) obj4).sendRequest(o7eVar2, new ip0(obj3, (Object) list, (Object) fk0Var, obj2, obj, (Object) gbcVar, (byte) 1));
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
                k2d k2dVar = (k2d) obj6;
                j5 j5Var = (j5) obj5;
                yv1 yv1Var = (yv1) obj4;
                bxb bxbVar = (bxb) obj3;
                dc7 dc7Var = (dc7) obj2;
                oi2[] oi2VarArr = (oi2[]) obj;
                if (k2dVar != null) {
                    cn7 c0 = cn7.c0(j5Var.a);
                    c0.a.b(new dl7(c0, yv1Var.a(), k2dVar.id, (byte) 3));
                } else {
                    cn7 c02 = cn7.c0(j5Var.a);
                    c02.a.b(new dl7(c02, yv1Var.a(), -bxbVar.id, (byte) 3));
                }
                wvd wvdVar = new wvd();
                wvdVar.msg_id = dc7Var.j1();
                wvdVar.delete_message = true;
                wvdVar.delete_history = true;
                if (oi2VarArr[0].b()) {
                    wvdVar.report_spam = true;
                    if (yv1Var.getParentActivity() != null) {
                        yv1Var.o6();
                        UndoView undoView = yv1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(j5Var.a).sendRequest(wvdVar, new fg(j5Var, b2));
                break;
            default:
                ya8 ya8Var = (ya8) obj6;
                mb8 mb8Var = ya8Var.a;
                mb8Var.c0[0].setText((String) obj5);
                mb8Var.c0[1].setText((String) obj4);
                mb8Var.c0[2].setText((String) obj3);
                mb8Var.Y1(true, true);
                ya8Var.c((kv7) obj2, (kf4) obj);
                break;
        }
    }

    public /* synthetic */ ui(k2d k2dVar, j5 j5Var, yv1 yv1Var, bxb bxbVar, dc7 dc7Var, oi2[] oi2VarArr, ule uleVar) {
        this.a = (byte) 0;
        this.c = k2dVar;
        this.b = j5Var;
        this.d = yv1Var;
        this.e = bxbVar;
        this.f = dc7Var;
        this.h = oi2VarArr;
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

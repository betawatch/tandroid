// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class s97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ xj6 c;

    public /* synthetic */ s97(rd7 rd7Var, xj6 xj6Var, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = xj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a9c a9cVar;
        byte b = 0;
        switch (this.a) {
            case 0:
                rd7 rd7Var = this.b;
                xj6 xj6Var = this.c;
                is7 notificationsController = rd7Var.getNotificationsController();
                notificationsController.getClass();
                if (xj6Var.m() != 0) {
                    for (int i = 0; i < xj6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) xj6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                n57 n57Var = (n57) arrayList.get(i2);
                                if (n57Var != null && (a9cVar = n57Var.k) != null) {
                                    b9c b9cVar = a9cVar.action;
                                    if (b9cVar instanceof bac) {
                                        bac bacVar = (bac) b9cVar;
                                        if (bacVar.active || bacVar.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, n57Var.j1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    is7.o0.b(new qo7(notificationsController, xj6Var, (byte) 10));
                }
                t5f t5fVar = rd7Var.m4;
                t5fVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < xj6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) xj6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        xvb xvbVar = (xvb) t5fVar.e.f(t5f.q(((n57) arrayList2.get(i4)).j1(), -n57.E0(((n57) arrayList2.get(i4)).k)));
                        if (xvbVar != null) {
                            xvbVar.topMessage = ((n57) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-n57.E0(((n57) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    t5fVar.z(((Long) it.next()).longValue(), true);
                }
                break;
            case 1:
                pm.h3(new s97(this.b, this.c, b));
                break;
            default:
                rd7 rd7Var2 = this.b;
                xj6 xj6Var2 = this.c;
                for (int i5 = 0; i5 < xj6Var2.m(); i5++) {
                    rd7Var2.E5(0, xj6Var2.j(i5), (ArrayList) xj6Var2.n(i5));
                }
                rd7Var2.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }
}

// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class r5a implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u5a b;

    public /* synthetic */ r5a(u5a u5aVar, byte b) {
        this.a = b;
        this.b = u5aVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                u5a u5aVar = this.b;
                bg7 bg7Var = u5aVar.Y1;
                kgfVar.J = true;
                int M = pm.M(64.0f);
                arrayList.add(aff.F(pm.M(64.0f)));
                if (u5aVar.T1 || u5aVar.b2) {
                    M += u5aVar.U0(true, arrayList, rf6.M0(2131753859, null), u5aVar.V1, false, false, -1);
                }
                if (!u5aVar.T1) {
                    if (TextUtils.isEmpty(u5aVar.k2) && !u5aVar.b2) {
                        kgfVar.V();
                        aff c = aff.c(1, R.drawable.msg2_folder, rf6.M0(2131744023, null));
                        c.r = true;
                        arrayList.add(c);
                        kgfVar.U();
                        M += pm.M(50.0f);
                    }
                    if (!u5aVar.b2 && bg7Var != null) {
                        M += u5aVar.U0(true, arrayList, rf6.M0(2131753858, null), bg7Var.c, bg7Var.f, !bg7Var.e, 2);
                    }
                    M = M + u5aVar.U0(false, arrayList, rf6.M0(2131753861, null), u5aVar.W1, u5aVar.o2 || u5aVar.n2, u5aVar.m2, 3) + u5aVar.U0(false, arrayList, rf6.M0(2131753860, null), u5aVar.X1, u5aVar.v2 || u5aVar.u2, u5aVar.t2, 4);
                }
                if (arrayList.size() <= ((u5aVar.T1 || !TextUtils.isEmpty(u5aVar.k2) || u5aVar.b2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(u5aVar.k2)) {
                        arrayList.add(a22.i(rf6.M0(2131747780, null), rf6.M0(2131747779, null)));
                    } else {
                        arrayList.add(a22.i(pm.X2(rf6.a0(null, null, u5aVar.k2.length() >= 3 ? 2131747777 : 2131747778, u5aVar.k2)), rf6.M0(2131747779, null)));
                    }
                }
                arrayList.add(aff.E(null));
                arrayList.add(aff.F(Math.max(0, pm.M(24.0f) + (((pm.q.y - (pm.M(12.0f) + M)) - pm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                kld kldVar = (kld) obj;
                u5a u5aVar2 = this.b;
                ArrayList arrayList2 = u5aVar2.X1;
                u5aVar2.u2 = false;
                u5aVar2.v2 = false;
                if (kldVar == null) {
                    u5aVar2.i2.O(true);
                    break;
                } else {
                    gg7.w1(u5aVar2.a).o4(kldVar.users, false);
                    ArrayList<pmb> arrayList3 = kldVar.results;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        pmb pmbVar = arrayList3.get(i);
                        i++;
                        pmb pmbVar2 = pmbVar;
                        if (pmbVar2 instanceof qmb) {
                            qmb qmbVar = (qmb) pmbVar2;
                            if (qmbVar.document != null) {
                                thc thcVar = new thc();
                                thcVar.out = true;
                                int i2 = u5aVar2.B2;
                                u5aVar2.B2 = i2 - 1;
                                thcVar.id = i2;
                                thcVar.peer_id = new wnc();
                                wnc wncVar = new wnc();
                                thcVar.from_id = wncVar;
                                bnc bncVar = thcVar.peer_id;
                                long e = zhf.h(u5aVar2.a).e();
                                wncVar.user_id = e;
                                bncVar.user_id = e;
                                thcVar.date = (int) (System.currentTimeMillis() / 1000);
                                thcVar.message = "";
                                rfc rfcVar = new rfc();
                                thcVar.media = rfcVar;
                                rfcVar.flags |= 3;
                                rfcVar.document = qmbVar.document;
                                thcVar.flags |= 768;
                                arrayList2.add(new z77(u5aVar2.a, thcVar, false, true));
                            }
                        }
                    }
                    u5aVar2.s2 = kldVar.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(u5aVar2.s2)) {
                        z = true;
                    }
                    u5aVar2.t2 = z;
                    u5aVar2.i2.O(true);
                    break;
                }
                break;
        }
    }
}

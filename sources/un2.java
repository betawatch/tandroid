// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class un2 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn2 b;

    public /* synthetic */ un2(zn2 zn2Var, byte b) {
        this.a = b;
        this.b = zn2Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        zn2 zn2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(aff.l(0, zn2Var.h));
                aff c = aff.c(1, R.drawable.msg_groups_create, rf6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(aff.G(2, pm.M(14.0f)));
                ArrayList arrayList2 = zn2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(aff.u(3, rf6.M0(2131751892, null)));
                    ArrayList arrayList3 = zn2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        iqb iqbVar = (iqb) obj3;
                        lqb P0 = zn2Var.getMessagesController().P0(iqbVar.id);
                        aff x = aff.x(iqbVar);
                        long j = iqbVar.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<eub> arrayList4 = P0.linked_peers;
                            M0 = rf6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = rf6.M0(2131748415, null);
                        }
                        x.n = M0;
                        arrayList.add(x);
                    }
                    break;
                }
                break;
            default:
                jxb jxbVar = (jxb) obj2;
                if (jxbVar == null) {
                    qoh.d(0, zn2Var.b, zn2Var);
                    break;
                } else {
                    j41.b0(zn2Var).f0(jxbVar, false);
                    break;
                }
        }
    }
}

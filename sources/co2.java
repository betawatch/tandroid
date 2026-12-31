// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class co2 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go2 b;

    public /* synthetic */ co2(go2 go2Var, byte b) {
        this.a = b;
        this.b = go2Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        ArrayList<eub> arrayList;
        wsb wsbVar;
        byte b = this.a;
        int i = 0;
        go2 go2Var = this.b;
        switch (b) {
            case 0:
                jxb jxbVar = (jxb) obj2;
                if (jxbVar != null) {
                    j41.b0(go2Var).f0(jxbVar, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(aff.l(ws7.V1, go2Var.s));
                if (gd2.y(1, go2Var.M)) {
                    iqb iqbVar = go2Var.M;
                    aff c = aff.c(ws7.W1, R.drawable.outline_profile_photo, rf6.M0((iqbVar == null || (wsbVar = iqbVar.photo) == null || (wsbVar instanceof ysb)) ? 2131751774 : 2131751775, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(aff.G(2, pm.M(14.0f)));
                    arrayList2.add(aff.u(0, rf6.M0(2131751797, null)));
                    arrayList2.add(aff.j(7, go2Var.r));
                    arrayList2.add(aff.G(1, pm.M(14.0f)));
                }
                if (gd2.w(2, go2Var.M)) {
                    arrayList2.add(aff.u(3, rf6.M0(2131751795, null)));
                    aff z = aff.z(ws7.f2, rf6.M0(2131751766, null), rf6.M0(2131751765, null));
                    z.N(go2Var.n);
                    arrayList2.add(z);
                    aff z2 = aff.z(ws7.g2, rf6.M0(2131751764, null), rf6.M0(2131751763, null));
                    z2.N(!go2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(aff.G(4, pm.M(14.0f)));
                }
                if (gd2.N(go2Var.M)) {
                    String M0 = rf6.M0(2131751888, null);
                    lqb lqbVar = go2Var.N;
                    arrayList2.add(aff.d(ws7.X1, R.drawable.msg_admins, M0, lqbVar != null ? Integer.toString(lqbVar.admins_count) : ""));
                    String M02 = rf6.M0(2131751818, null);
                    lqb lqbVar2 = go2Var.N;
                    arrayList2.add(aff.d(ws7.Y1, R.drawable.community_requests_outline_24, M02, lqbVar2 != null ? Integer.toString(lqbVar2.requests_pending) : ""));
                    String M03 = rf6.M0(2131751804, null);
                    lqb lqbVar3 = go2Var.N;
                    arrayList2.add(aff.d(ws7.Z1, R.drawable.msg_user_remove, M03, lqbVar3 != null ? Integer.toString(lqbVar3.kicked_count) : ""));
                }
                arrayList2.add(aff.G(5, pm.M(14.0f)));
                aff c2 = aff.c(ws7.b2, R.drawable.msg_groups_create, rf6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                lqb lqbVar4 = go2Var.N;
                if (lqbVar4 != null && (arrayList = lqbVar4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        eub eubVar = arrayList.get(i);
                        i++;
                        arrayList2.add(aff.x(go2Var.getMessagesController().f2(nth.n(eubVar.peer))));
                    }
                    break;
                }
                break;
        }
    }
}

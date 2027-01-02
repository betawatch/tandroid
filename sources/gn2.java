// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn2 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn2 b;

    public /* synthetic */ gn2(kn2 kn2Var, byte b) {
        this.a = b;
        this.b = kn2Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        ArrayList<kpb> arrayList;
        cob cobVar;
        byte b = this.a;
        int i = 0;
        kn2 kn2Var = this.b;
        switch (b) {
            case 0:
                bvb bvbVar = (bvb) obj2;
                if (bvbVar != null) {
                    d41.b0(kn2Var).f0(bvbVar, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(zef.l(jq7.V1, kn2Var.s));
                if (lc2.y(1, kn2Var.M)) {
                    jlb jlbVar = kn2Var.M;
                    zef c = zef.c(jq7.W1, R.drawable.outline_profile_photo, md6.M0((jlbVar == null || (cobVar = jlbVar.photo) == null || (cobVar instanceof eob)) ? 2131751774 : 2131751775, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(zef.G(2, pm.M(14.0f)));
                    arrayList2.add(zef.u(0, md6.M0(2131751797, null)));
                    arrayList2.add(zef.j(7, kn2Var.r));
                    arrayList2.add(zef.G(1, pm.M(14.0f)));
                }
                if (lc2.w(2, kn2Var.M)) {
                    arrayList2.add(zef.u(3, md6.M0(2131751795, null)));
                    zef z = zef.z(jq7.f2, md6.M0(2131751766, null), md6.M0(2131751765, null));
                    z.N(kn2Var.n);
                    arrayList2.add(z);
                    zef z2 = zef.z(jq7.g2, md6.M0(2131751764, null), md6.M0(2131751763, null));
                    z2.N(!kn2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(zef.G(4, pm.M(14.0f)));
                }
                if (lc2.N(kn2Var.M)) {
                    String M0 = md6.M0(2131751888, null);
                    nlb nlbVar = kn2Var.N;
                    arrayList2.add(zef.d(jq7.X1, R.drawable.msg_admins, M0, nlbVar != null ? Integer.toString(nlbVar.admins_count) : ""));
                    String M02 = md6.M0(2131751818, null);
                    nlb nlbVar2 = kn2Var.N;
                    arrayList2.add(zef.d(jq7.Y1, R.drawable.community_requests_outline_24, M02, nlbVar2 != null ? Integer.toString(nlbVar2.requests_pending) : ""));
                    String M03 = md6.M0(2131751804, null);
                    nlb nlbVar3 = kn2Var.N;
                    arrayList2.add(zef.d(jq7.Z1, R.drawable.msg_user_remove, M03, nlbVar3 != null ? Integer.toString(nlbVar3.kicked_count) : ""));
                }
                arrayList2.add(zef.G(5, pm.M(14.0f)));
                zef c2 = zef.c(jq7.b2, R.drawable.msg_groups_create, md6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                nlb nlbVar4 = kn2Var.N;
                if (nlbVar4 != null && (arrayList = nlbVar4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        kpb kpbVar = arrayList.get(i);
                        i++;
                        arrayList2.add(zef.x(kn2Var.getMessagesController().f2(pth.n(kpbVar.peer))));
                    }
                    break;
                }
                break;
        }
    }
}

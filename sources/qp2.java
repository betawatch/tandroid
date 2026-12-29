// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp2 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up2 b;

    public /* synthetic */ qp2(up2 up2Var, byte b) {
        this.a = b;
        this.b = up2Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        ArrayList<uzb> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    v41.b0(up2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(v6f.l(ex7.V1, up2Var.s));
                if (qe2.y(1, up2Var.M)) {
                    bxb bxbVar = up2Var.M;
                    v6f c = v6f.c(ex7.W1, R.drawable.outline_profile_photo, fj6.M0((bxbVar == null || (chatPhoto = bxbVar.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751774 : 2131751775, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(v6f.G(2, nm.M(14.0f)));
                    arrayList2.add(v6f.u(0, fj6.M0(2131751797, null)));
                    arrayList2.add(v6f.j(7, up2Var.r));
                    arrayList2.add(v6f.G(1, nm.M(14.0f)));
                }
                if (qe2.w(2, up2Var.M)) {
                    arrayList2.add(v6f.u(3, fj6.M0(2131751795, null)));
                    v6f z = v6f.z(ex7.f2, fj6.M0(2131751766, null), fj6.M0(2131751765, null));
                    z.N(up2Var.n);
                    arrayList2.add(z);
                    v6f z2 = v6f.z(ex7.g2, fj6.M0(2131751764, null), fj6.M0(2131751763, null));
                    z2.N(!up2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(v6f.G(4, nm.M(14.0f)));
                }
                if (qe2.N(up2Var.M)) {
                    String M0 = fj6.M0(2131751888, null);
                    dxb dxbVar = up2Var.N;
                    arrayList2.add(v6f.d(ex7.X1, R.drawable.msg_admins, M0, dxbVar != null ? Integer.toString(dxbVar.admins_count) : ""));
                    String M02 = fj6.M0(2131751818, null);
                    dxb dxbVar2 = up2Var.N;
                    arrayList2.add(v6f.d(ex7.Y1, R.drawable.community_requests_outline_24, M02, dxbVar2 != null ? Integer.toString(dxbVar2.requests_pending) : ""));
                    String M03 = fj6.M0(2131751804, null);
                    dxb dxbVar3 = up2Var.N;
                    arrayList2.add(v6f.d(ex7.Z1, R.drawable.msg_user_remove, M03, dxbVar3 != null ? Integer.toString(dxbVar3.kicked_count) : ""));
                }
                arrayList2.add(v6f.G(5, nm.M(14.0f)));
                v6f c2 = v6f.c(ex7.b2, R.drawable.msg_groups_create, fj6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                dxb dxbVar4 = up2Var.N;
                if (dxbVar4 != null && (arrayList = dxbVar4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        uzb uzbVar = arrayList.get(i);
                        i++;
                        arrayList2.add(v6f.x(up2Var.getMessagesController().f2(gj3.n(uzbVar.peer))));
                    }
                    break;
                }
                break;
        }
    }
}

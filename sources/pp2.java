// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp2 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp2 b;

    public /* synthetic */ pp2(tp2 tp2Var, byte b) {
        this.a = b;
        this.b = tp2Var;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        ArrayList<mxb> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        tp2 tp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    u41.b0(tp2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(d3f.l(yv7.V1, tp2Var.s));
                if (pe2.y(1, tp2Var.M)) {
                    tub tubVar = tp2Var.M;
                    d3f c = d3f.c(yv7.W1, R.drawable.outline_profile_photo, ki6.M0((tubVar == null || (chatPhoto = tubVar.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751774 : 2131751775, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(d3f.G(2, nm.M(14.0f)));
                    arrayList2.add(d3f.u(0, ki6.M0(2131751797, null)));
                    arrayList2.add(d3f.j(7, tp2Var.r));
                    arrayList2.add(d3f.G(1, nm.M(14.0f)));
                }
                if (pe2.w(2, tp2Var.M)) {
                    arrayList2.add(d3f.u(3, ki6.M0(2131751795, null)));
                    d3f z = d3f.z(yv7.f2, ki6.M0(2131751766, null), ki6.M0(2131751765, null));
                    z.N(tp2Var.n);
                    arrayList2.add(z);
                    d3f z2 = d3f.z(yv7.g2, ki6.M0(2131751764, null), ki6.M0(2131751763, null));
                    z2.N(!tp2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(d3f.G(4, nm.M(14.0f)));
                }
                if (pe2.N(tp2Var.M)) {
                    String M0 = ki6.M0(2131751888, null);
                    vub vubVar = tp2Var.N;
                    arrayList2.add(d3f.d(yv7.X1, R.drawable.msg_admins, M0, vubVar != null ? Integer.toString(vubVar.admins_count) : ""));
                    String M02 = ki6.M0(2131751818, null);
                    vub vubVar2 = tp2Var.N;
                    arrayList2.add(d3f.d(yv7.Y1, R.drawable.community_requests_outline_24, M02, vubVar2 != null ? Integer.toString(vubVar2.requests_pending) : ""));
                    String M03 = ki6.M0(2131751804, null);
                    vub vubVar3 = tp2Var.N;
                    arrayList2.add(d3f.d(yv7.Z1, R.drawable.msg_user_remove, M03, vubVar3 != null ? Integer.toString(vubVar3.kicked_count) : ""));
                }
                arrayList2.add(d3f.G(5, nm.M(14.0f)));
                d3f c2 = d3f.c(yv7.b2, R.drawable.msg_groups_create, ki6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                vub vubVar4 = tp2Var.N;
                if (vubVar4 != null && (arrayList = vubVar4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        mxb mxbVar = arrayList.get(i);
                        i++;
                        arrayList2.add(d3f.x(tp2Var.getMessagesController().f2(fj3.n(mxbVar.peer))));
                    }
                    break;
                }
                break;
        }
    }
}

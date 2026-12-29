// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip2 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np2 b;

    public /* synthetic */ ip2(np2 np2Var, byte b) {
        this.a = b;
        this.b = np2Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(v6f.l(0, np2Var.h));
                v6f c = v6f.c(1, R.drawable.msg_groups_create, fj6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(v6f.G(2, nm.M(14.0f)));
                ArrayList arrayList2 = np2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(v6f.u(3, fj6.M0(2131751892, null)));
                    ArrayList arrayList3 = np2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        bxb bxbVar = (bxb) obj3;
                        dxb P0 = np2Var.getMessagesController().P0(bxbVar.id);
                        v6f x = v6f.x(bxbVar);
                        long j = bxbVar.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<uzb> arrayList4 = P0.linked_peers;
                            M0 = fj6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = fj6.M0(2131748415, null);
                        }
                        x.n = M0;
                        arrayList.add(x);
                    }
                    break;
                }
                break;
            default:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    dr2.d(0, np2Var.b, np2Var);
                    break;
                } else {
                    v41.b0(np2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}

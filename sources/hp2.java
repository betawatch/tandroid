// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp2 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mp2 b;

    public /* synthetic */ hp2(mp2 mp2Var, byte b) {
        this.a = b;
        this.b = mp2Var;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        mp2 mp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(d3f.l(0, mp2Var.h));
                d3f c = d3f.c(1, R.drawable.msg_groups_create, ki6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(d3f.G(2, nm.M(14.0f)));
                ArrayList arrayList2 = mp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(d3f.u(3, ki6.M0(2131751892, null)));
                    ArrayList arrayList3 = mp2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        tub tubVar = (tub) obj3;
                        vub P0 = mp2Var.getMessagesController().P0(tubVar.id);
                        d3f x = d3f.x(tubVar);
                        long j = tubVar.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<mxb> arrayList4 = P0.linked_peers;
                            M0 = ki6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = ki6.M0(2131748418, null);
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
                    cr2.d(0, mp2Var.b, mp2Var);
                    break;
                } else {
                    u41.b0(mp2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}

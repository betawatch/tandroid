// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ h8c d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ jj1(int i, i01 i01Var, h8c h8cVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = i01Var;
        this.d = h8cVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = connectedbotstarref;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                i01 i01Var = (i01) obj2;
                om7 om7Var = (om7) obj;
                if (!connectedbotstarref.revoked) {
                    om7Var.run();
                    break;
                } else {
                    int i = this.b;
                    TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(connectedbotstarref.bot_id));
                    if (a2 != null) {
                        pq7.v1(i).j3(a2, 0, true, new fj1(i01Var, this.f, i, this.e, this.d, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                i01 i01Var2 = (i01) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                gw0 g = gw0.g(i2);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, hwc.h(i2).f());
                ViewGroup viewGroup = i01Var2.b;
                h8c h8cVar = this.d;
                g76 g76Var = new g76(viewGroup, h8cVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    if (tLObject instanceof TLRPC.User) {
                        j = ((TLRPC.User) tLObject).id;
                    } else {
                        if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            if (hh2.V(chat)) {
                                j = -chat.id;
                            }
                        }
                        i3 = i4;
                    }
                    h8c h8cVar2 = h8cVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    g76Var.f(tLObject, j == this.e, new dg(i2, j, i01Var2, h8cVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    h8cVar = h8cVar2;
                }
                g76Var.t = false;
                g76Var.s = (short) 0;
                g76Var.Y(5);
                g76Var.d0(cn.M(24.0f), 0.0f);
                g76Var.c0();
                break;
            default:
                tk7 tk7Var = (tk7) obj3;
                kyc kycVar = (kyc) obj;
                if (((yx1) obj2) != null && tk7Var.q1.h0) {
                    int i5 = this.b;
                    if (!pq7.v1(i5).A2()) {
                        ygb v = ygb.v(i5, false);
                        jl m = v.e ? jl.m(v.m()) : null;
                        if (!tk7Var.l1 && (m == null || m.b < tk7Var.u1.b)) {
                            long a = tk7Var.u1.a();
                            long j2 = this.e;
                            new sib(this.f, this.d, a, 13, px4.h(i5, j2), null, j2).show();
                            break;
                        } else {
                            kycVar.a(new uk7(tk7Var.u1, tk7Var.v1));
                            tk7Var.dismiss();
                            break;
                        }
                    } else {
                        i5.b(i5);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ jj1(tk7 tk7Var, yx1 yx1Var, int i, Context context, h8c h8cVar, long j, kyc kycVar) {
        this.h = tk7Var;
        this.c = yx1Var;
        this.b = i;
        this.f = context;
        this.d = h8cVar;
        this.e = j;
        this.n = kycVar;
    }

    public /* synthetic */ jj1(TL_payments.connectedBotStarRef connectedbotstarref, int i, i01 i01Var, Context context, long j, h8c h8cVar, om7 om7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = i01Var;
        this.f = context;
        this.e = j;
        this.d = h8cVar;
        this.n = om7Var;
    }
}

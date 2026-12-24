// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ k0c d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ oh1(int i, ry0 ry0Var, k0c k0cVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = ry0Var;
        this.d = k0cVar;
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
                ry0 ry0Var = (ry0) obj2;
                og7 og7Var = (og7) obj;
                if (!connectedbotstarref.revoked) {
                    og7Var.run();
                    break;
                } else {
                    int i = this.b;
                    TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(connectedbotstarref.bot_id));
                    if (Z1 != null) {
                        pk7.u1(i).h3(Z1, 0, true, new kh1(ry0Var, this.f, i, this.e, this.d, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                ry0 ry0Var2 = (ry0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                pu0 g = pu0.g(i2);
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
                arrayList.add(0, znc.h(i2).f());
                ViewGroup viewGroup = ry0Var2.b;
                k0c k0cVar = this.d;
                g16 g16Var = new g16(viewGroup, k0cVar, linearLayout, false, false, true);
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
                            if (bf2.V(chat)) {
                                j = -chat.id;
                            }
                        }
                        i3 = i4;
                    }
                    k0c k0cVar2 = k0cVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    g16Var.f(tLObject, j == this.e, new bf(i2, j, ry0Var2, k0cVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    k0cVar = k0cVar2;
                }
                g16Var.t = false;
                g16Var.s = (short) 0;
                g16Var.Y(5);
                g16Var.d0(bm.M(24.0f), 0.0f);
                g16Var.c0();
                break;
            default:
                se7 se7Var = (se7) obj3;
                cqc cqcVar = (cqc) obj;
                if (((zv1) obj2) != null && se7Var.n1.e0) {
                    int i5 = this.b;
                    if (!pk7.u1(i5).y2()) {
                        a9b v = a9b.v(i5, false);
                        ik m = v.e ? ik.m(v.m()) : null;
                        if (!se7Var.i1 && (m == null || m.b < se7Var.r1.b)) {
                            long a = se7Var.r1.a();
                            long j2 = this.e;
                            new uab(this.f, this.d, a, 13, ps4.h(i5, j2), null, j2).show();
                            break;
                        } else {
                            cqcVar.a(new te7(se7Var.r1, se7Var.s1));
                            se7Var.dismiss();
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

    public /* synthetic */ oh1(se7 se7Var, zv1 zv1Var, int i, Context context, k0c k0cVar, long j, cqc cqcVar) {
        this.h = se7Var;
        this.c = zv1Var;
        this.b = i;
        this.f = context;
        this.d = k0cVar;
        this.e = j;
        this.n = cqcVar;
    }

    public /* synthetic */ oh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, ry0 ry0Var, Context context, long j, k0c k0cVar, og7 og7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = ry0Var;
        this.f = context;
        this.e = j;
        this.d = k0cVar;
        this.n = og7Var;
    }
}

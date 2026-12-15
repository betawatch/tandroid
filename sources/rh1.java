// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ yxb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ rh1(int i, vy0 vy0Var, yxb yxbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = vy0Var;
        this.d = yxbVar;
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
                vy0 vy0Var = (vy0) obj2;
                bg7 bg7Var = (bg7) obj;
                if (!connectedbotstarref.revoked) {
                    bg7Var.run();
                    break;
                } else {
                    int i = this.b;
                    TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        lj7.s1(i).f3(X1, 0, true, new nh1(vy0Var, this.f, i, this.e, this.d, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                vy0 vy0Var2 = (vy0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                tu0 g = tu0.g(i2);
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
                arrayList.add(0, dlc.h(i2).f());
                ViewGroup viewGroup = vy0Var2.b;
                yxb yxbVar = this.d;
                s06 s06Var = new s06(viewGroup, yxbVar, linearLayout, false, false, true);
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
                    yxb yxbVar2 = yxbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    s06Var.f(tLObject, j == this.e, new bf(i2, j, vy0Var2, yxbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    yxbVar = yxbVar2;
                }
                s06Var.t = false;
                s06Var.s = (short) 0;
                s06Var.Y(5);
                s06Var.d0(bm.M(24.0f), 0.0f);
                s06Var.c0();
                break;
            default:
                od7 od7Var = (od7) obj3;
                xmc xmcVar = (xmc) obj;
                if (((gw1) obj2) != null && od7Var.n1.e0) {
                    int i5 = this.b;
                    if (!lj7.s1(i5).x2()) {
                        d7b v = d7b.v(i5, false);
                        ik m = v.e ? ik.m(v.m()) : null;
                        if (!od7Var.i1 && (m == null || m.b < od7Var.r1.b)) {
                            long a = od7Var.r1.a();
                            long j2 = this.e;
                            new y8b(this.f, this.d, a, 13, os4.h(i5, j2), null, j2).show();
                            break;
                        } else {
                            xmcVar.a(new pd7(od7Var.r1, od7Var.s1));
                            od7Var.dismiss();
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

    public /* synthetic */ rh1(od7 od7Var, gw1 gw1Var, int i, Context context, yxb yxbVar, long j, xmc xmcVar) {
        this.h = od7Var;
        this.c = gw1Var;
        this.b = i;
        this.f = context;
        this.d = yxbVar;
        this.e = j;
        this.n = xmcVar;
    }

    public /* synthetic */ rh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, vy0 vy0Var, Context context, long j, yxb yxbVar, bg7 bg7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = vy0Var;
        this.f = context;
        this.e = j;
        this.d = yxbVar;
        this.n = bg7Var;
    }
}

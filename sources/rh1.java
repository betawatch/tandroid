// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ ayb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ rh1(int i, vy0 vy0Var, ayb aybVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = vy0Var;
        this.d = aybVar;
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
                cg7 cg7Var = (cg7) obj;
                if (!connectedbotstarref.revoked) {
                    cg7Var.run();
                    break;
                } else {
                    int i = this.b;
                    TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        mj7.s1(i).f3(X1, 0, true, new nh1(vy0Var, this.f, i, this.e, this.d, (byte) 0));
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
                arrayList.add(0, glc.h(i2).f());
                ViewGroup viewGroup = vy0Var2.b;
                ayb aybVar = this.d;
                t06 t06Var = new t06(viewGroup, aybVar, linearLayout, false, false, true);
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
                    ayb aybVar2 = aybVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    t06Var.f(tLObject, j == this.e, new bf(i2, j, vy0Var2, aybVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    aybVar = aybVar2;
                }
                t06Var.t = false;
                t06Var.s = (short) 0;
                t06Var.Y(5);
                t06Var.d0(bm.M(24.0f), 0.0f);
                t06Var.c0();
                break;
            default:
                pd7 pd7Var = (pd7) obj3;
                zmc zmcVar = (zmc) obj;
                if (((gw1) obj2) != null && pd7Var.n1.e0) {
                    int i5 = this.b;
                    if (!mj7.s1(i5).x2()) {
                        e7b v = e7b.v(i5, false);
                        ik m = v.e ? ik.m(v.m()) : null;
                        if (!pd7Var.i1 && (m == null || m.b < pd7Var.r1.b)) {
                            long a = pd7Var.r1.a();
                            long j2 = this.e;
                            new z8b(this.f, this.d, a, 13, ps4.h(i5, j2), null, j2).show();
                            break;
                        } else {
                            zmcVar.a(new qd7(pd7Var.r1, pd7Var.s1));
                            pd7Var.dismiss();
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

    public /* synthetic */ rh1(pd7 pd7Var, gw1 gw1Var, int i, Context context, ayb aybVar, long j, zmc zmcVar) {
        this.h = pd7Var;
        this.c = gw1Var;
        this.b = i;
        this.f = context;
        this.d = aybVar;
        this.e = j;
        this.n = zmcVar;
    }

    public /* synthetic */ rh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, vy0 vy0Var, Context context, long j, ayb aybVar, cg7 cg7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = vy0Var;
        this.f = context;
        this.e = j;
        this.d = aybVar;
        this.n = cg7Var;
    }
}

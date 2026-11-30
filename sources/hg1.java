// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ trb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ hg1(int i, nx0 nx0Var, trb trbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = nx0Var;
        this.d = trbVar;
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
                nx0 nx0Var = (nx0) obj2;
                xb7 xb7Var = (xb7) obj;
                if (!connectedbotstarref.revoked) {
                    xb7Var.run();
                    break;
                } else {
                    int i = this.b;
                    TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        ef7.s1(i).f3(X1, 0, true, new dg1(nx0Var, this.f, i, this.e, this.d, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                nx0 nx0Var2 = (nx0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                kt0 g = kt0.g(i2);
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
                arrayList.add(0, wec.h(i2).f());
                ViewGroup viewGroup = nx0Var2.b;
                trb trbVar = this.d;
                jw5 jw5Var = new jw5(viewGroup, trbVar, linearLayout, false, false, true);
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
                            if (gd2.V(chat)) {
                                j = -chat.id;
                            }
                        }
                        i3 = i4;
                    }
                    trb trbVar2 = trbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    jw5Var.f(tLObject, j == this.e, new he(i2, j, nx0Var2, trbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    trbVar = trbVar2;
                }
                jw5Var.t = false;
                jw5Var.s = (short) 0;
                jw5Var.Y(5);
                jw5Var.d0(hl.M(24.0f), 0.0f);
                jw5Var.c0();
                break;
            default:
                j97 j97Var = (j97) obj3;
                ngc ngcVar = (ngc) obj;
                if (((cv1) obj2) != null && j97Var.r1.e0) {
                    int i5 = this.b;
                    if (!ef7.s1(i5).x2()) {
                        e1b v = e1b.v(i5, false);
                        oj m = v.e ? oj.m(v.m()) : null;
                        if (!j97Var.m1 && (m == null || m.b < j97Var.v1.b)) {
                            long a = j97Var.v1.a();
                            long j2 = this.e;
                            new x2b(this.f, this.d, a, 13, up4.i(i5, j2), null, j2).show();
                            break;
                        } else {
                            ngcVar.a(new k97(j97Var.v1, j97Var.w1));
                            j97Var.dismiss();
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

    public /* synthetic */ hg1(j97 j97Var, cv1 cv1Var, int i, Context context, trb trbVar, long j, ngc ngcVar) {
        this.h = j97Var;
        this.c = cv1Var;
        this.b = i;
        this.f = context;
        this.d = trbVar;
        this.e = j;
        this.n = ngcVar;
    }

    public /* synthetic */ hg1(TL_payments.connectedBotStarRef connectedbotstarref, int i, nx0 nx0Var, Context context, long j, trb trbVar, xb7 xb7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = nx0Var;
        this.f = context;
        this.e = j;
        this.d = trbVar;
        this.n = xb7Var;
    }
}

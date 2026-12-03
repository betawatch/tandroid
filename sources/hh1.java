// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ hh1(int i, ly0 ly0Var, stb stbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = ly0Var;
        this.d = stbVar;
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
                ly0 ly0Var = (ly0) obj2;
                dd7 dd7Var = (dd7) obj;
                if (!connectedbotstarref.revoked) {
                    dd7Var.run();
                    break;
                } else {
                    int i = this.b;
                    TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        ah7.s1(i).f3(X1, 0, true, new dh1(ly0Var, this.f, i, this.e, this.d, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                ly0 ly0Var2 = (ly0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                ju0 g = ju0.g(i2);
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
                arrayList.add(0, ygc.h(i2).f());
                ViewGroup viewGroup = ly0Var2.b;
                stb stbVar = this.d;
                dy5 dy5Var = new dy5(viewGroup, stbVar, linearLayout, false, false, true);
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
                            if (oe2.V(chat)) {
                                j = -chat.id;
                            }
                        }
                        i3 = i4;
                    }
                    stb stbVar2 = stbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    dy5Var.f(tLObject, j == this.e, new pe(i2, j, ly0Var2, stbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    stbVar = stbVar2;
                }
                dy5Var.t = false;
                dy5Var.s = (short) 0;
                dy5Var.Y(5);
                dy5Var.d0(pl.M(24.0f), 0.0f);
                dy5Var.c0();
                break;
            default:
                eb7 eb7Var = (eb7) obj3;
                qic qicVar = (qic) obj;
                if (((cw1) obj2) != null && eb7Var.n1.e0) {
                    int i5 = this.b;
                    if (!ah7.s1(i5).x2()) {
                        c3b v = c3b.v(i5, false);
                        wj m = v.e ? wj.m(v.m()) : null;
                        if (!eb7Var.i1 && (m == null || m.b < eb7Var.r1.b)) {
                            long a = eb7Var.r1.a();
                            long j2 = this.e;
                            new v4b(this.f, this.d, a, 13, lr4.i(i5, j2), null, j2).show();
                            break;
                        } else {
                            qicVar.a(new fb7(eb7Var.r1, eb7Var.s1));
                            eb7Var.dismiss();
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

    public /* synthetic */ hh1(eb7 eb7Var, cw1 cw1Var, int i, Context context, stb stbVar, long j, qic qicVar) {
        this.h = eb7Var;
        this.c = cw1Var;
        this.b = i;
        this.f = context;
        this.d = stbVar;
        this.e = j;
        this.n = qicVar;
    }

    public /* synthetic */ hh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, ly0 ly0Var, Context context, long j, stb stbVar, dd7 dd7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = ly0Var;
        this.f = context;
        this.e = j;
        this.d = stbVar;
        this.n = dd7Var;
    }
}

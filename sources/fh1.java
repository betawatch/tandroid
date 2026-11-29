// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ wqb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ fh1(int i, my0 my0Var, wqb wqbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = my0Var;
        this.d = wqbVar;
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
                my0 my0Var = (my0) obj2;
                rb7 rb7Var = (rb7) obj;
                if (!connectedbotstarref.revoked) {
                    rb7Var.run();
                    break;
                } else {
                    int i = this.b;
                    TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(connectedbotstarref.bot_id));
                    if (Y1 != null) {
                        ye7.t1(i).g3(Y1, 0, true, new bh1(my0Var, this.f, i, this.e, this.d, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                my0 my0Var2 = (my0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                ku0 g = ku0.g(i2);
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
                arrayList.add(0, aec.h(i2).f());
                ViewGroup viewGroup = my0Var2.b;
                wqb wqbVar = this.d;
                bw5 bw5Var = new bw5(viewGroup, wqbVar, linearLayout, false, false, true);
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
                            if (de2.V(chat)) {
                                j = -chat.id;
                            }
                        }
                        i3 = i4;
                    }
                    wqb wqbVar2 = wqbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    bw5Var.f(tLObject, j == this.e, new hf(i2, j, my0Var2, wqbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    wqbVar = wqbVar2;
                }
                bw5Var.t = false;
                bw5Var.s = (short) 0;
                bw5Var.W(5);
                bw5Var.b0(hm.L(24.0f), 0.0f);
                bw5Var.a0();
                break;
            default:
                d97 d97Var = (d97) obj3;
                rfc rfcVar = (rfc) obj;
                if (((zv1) obj2) != null && d97Var.r1.e0) {
                    int i5 = this.b;
                    if (!ye7.t1(i5).y2()) {
                        e0b v = e0b.v(i5, false);
                        ok m = v.e ? ok.m(v.m()) : null;
                        if (!d97Var.m1 && (m == null || m.b < d97Var.v1.b)) {
                            long a = d97Var.v1.a();
                            long j2 = this.e;
                            new x1b(this.f, this.d, a, 13, up4.i(i5, j2), null, j2).show();
                            break;
                        } else {
                            rfcVar.a(new e97(d97Var.v1, d97Var.w1));
                            d97Var.dismiss();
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

    public /* synthetic */ fh1(d97 d97Var, zv1 zv1Var, int i, Context context, wqb wqbVar, long j, rfc rfcVar) {
        this.h = d97Var;
        this.c = zv1Var;
        this.b = i;
        this.f = context;
        this.d = wqbVar;
        this.e = j;
        this.n = rfcVar;
    }

    public /* synthetic */ fh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, my0 my0Var, Context context, long j, wqb wqbVar, rb7 rb7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = my0Var;
        this.f = context;
        this.e = j;
        this.d = wqbVar;
        this.n = rb7Var;
    }
}

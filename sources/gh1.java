// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ gh1(int i, ky0 ky0Var, stb stbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = ky0Var;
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
                ky0 ky0Var = (ky0) obj2;
                rd7 rd7Var = (rd7) obj;
                if (!connectedbotstarref.revoked) {
                    rd7Var.run();
                    break;
                } else {
                    int i = this.b;
                    TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        zg7.s1(i).e3(X1, 0, true, new ch1(ky0Var, this.f, i, this.e, this.d, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                ky0 ky0Var2 = (ky0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                iu0 g = iu0.g(i2);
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
                ViewGroup viewGroup = ky0Var2.b;
                stb stbVar = this.d;
                cy5 cy5Var = new cy5(viewGroup, stbVar, linearLayout, false, false, true);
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
                            if (ne2.V(chat)) {
                                j = -chat.id;
                            }
                        }
                        i3 = i4;
                    }
                    stb stbVar2 = stbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    cy5Var.f(tLObject, j == this.e, new oe(i2, j, ky0Var2, stbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    stbVar = stbVar2;
                }
                cy5Var.t = false;
                cy5Var.s = (short) 0;
                cy5Var.Y(5);
                cy5Var.d0(ol.M(24.0f), 0.0f);
                cy5Var.c0();
                break;
            default:
                db7 db7Var = (db7) obj3;
                qic qicVar = (qic) obj;
                if (((bw1) obj2) != null && db7Var.n1.e0) {
                    int i5 = this.b;
                    if (!zg7.s1(i5).w2()) {
                        c3b v = c3b.v(i5, false);
                        vj m = v.e ? vj.m(v.m()) : null;
                        if (!db7Var.i1 && (m == null || m.b < db7Var.r1.b)) {
                            long a = db7Var.r1.a();
                            long j2 = this.e;
                            new v4b(this.f, this.d, a, 13, kr4.i(i5, j2), null, j2).show();
                            break;
                        } else {
                            qicVar.a(new eb7(db7Var.r1, db7Var.s1));
                            db7Var.dismiss();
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

    public /* synthetic */ gh1(db7 db7Var, bw1 bw1Var, int i, Context context, stb stbVar, long j, qic qicVar) {
        this.h = db7Var;
        this.c = bw1Var;
        this.b = i;
        this.f = context;
        this.d = stbVar;
        this.e = j;
        this.n = qicVar;
    }

    public /* synthetic */ gh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, ky0 ky0Var, Context context, long j, stb stbVar, rd7 rd7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = ky0Var;
        this.f = context;
        this.e = j;
        this.d = stbVar;
        this.n = rd7Var;
    }
}

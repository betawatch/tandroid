// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class c0 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        String str;
        byte b = this.a;
        int i = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                e0 e0Var = (e0) obj3;
                bfb bfbVar = (bfb) obj;
                if (bfbVar != null) {
                    e0Var.c2[i] = bfbVar;
                    e0Var.a2.O(true);
                    break;
                }
                break;
            case 1:
                pr4 pr4Var = (pr4) obj3;
                kjd kjdVar = (kjd) obj;
                if (kjdVar != null && !pr4Var.L) {
                    rd7.w1(i).o4(kjdVar.users, false);
                    rd7.w1(i).h4(kjdVar.chats, false);
                    pr4Var.k1 = kjdVar;
                    pr4Var.l1.run();
                    break;
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                jgf jgfVar = (jgf) obj2;
                szf szfVar = (szf) ((qo0) obj3).c;
                if (i == 0) {
                    jgfVar.V();
                    b bVar = szfVar.O0;
                    boolean z = (bVar == null || bVar.c.isEmpty()) ? false : true;
                    if (z) {
                        for (int i2 = 0; i2 < szfVar.O0.c.size(); i2++) {
                            arrayList.add(a9f.i((TL_wallet.walletTransaction) szfVar.O0.c.get(i2), szfVar.O0.a));
                        }
                    }
                    b bVar2 = szfVar.O0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(zef.q(-1, 37));
                        arrayList.add(zef.q(-2, 37));
                        arrayList.add(zef.q(-3, 37));
                    }
                    jgfVar.U();
                    if (z) {
                        long f = szfVar.getMessagesController().r4.F0.f();
                        if (f > 0) {
                            arrayList.add(zef.E(md6.V(null, null, 2131742441, c.y(f, false))));
                            break;
                        }
                    }
                } else {
                    u55 u55Var = szfVar.P0;
                    if (u55Var != null) {
                        ArrayList arrayList2 = u55Var.a;
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj4 = arrayList2.get(i3);
                            i3++;
                            bvd bvdVar = (bvd) obj4;
                            if (szfVar.t0.isEmpty() || ((str = bvdVar.name) != null && str.toLowerCase(Locale.ROOT).contains(szfVar.t0))) {
                                if (bvdVar.gift != null) {
                                    u1g u1gVar = szfVar.s0;
                                    int i4 = j1g.b;
                                    zef M = zef.M(j1g.class);
                                    M.v = 1;
                                    M.H = bvdVar;
                                    M.I = u1gVar;
                                    arrayList.add(M);
                                } else {
                                    int i5 = zk2.b;
                                    zef M2 = zef.M(zk2.class);
                                    M2.H = bvdVar;
                                    M2.v = 1;
                                    arrayList.add(M2);
                                }
                            }
                        }
                        if (arrayList.isEmpty() && !szfVar.t0.isEmpty()) {
                            u55 u55Var2 = szfVar.P0;
                            if (!u55Var2.i && u55Var2.g) {
                                arrayList.add(zef.s(md6.M0(2131747703, null)));
                            }
                        }
                        u55 u55Var3 = szfVar.P0;
                        if (u55Var3.i) {
                            for (int i6 = 0; i6 < 3; i6++) {
                                int i7 = bl2.b;
                                zef M3 = zef.M(bl2.class);
                                M3.v = 1;
                                M3.d = (-1) - i6;
                                arrayList.add(M3);
                            }
                            break;
                        } else if (u55Var3.m != null) {
                            arrayList.add(zef.e(-10001, md6.M0(2131745580, null)));
                            break;
                        }
                    }
                }
                break;
        }
    }
}

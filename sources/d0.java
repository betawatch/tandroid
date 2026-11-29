// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d0 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        String str;
        byte b = this.a;
        int i = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                f0 f0Var = (f0) obj3;
                TL_aicompose.aiComposeToneExample aicomposetoneexample = (TL_aicompose.aiComposeToneExample) obj;
                if (aicomposetoneexample != null) {
                    f0Var.d2[i] = aicomposetoneexample;
                    f0Var.b2.O(true);
                    break;
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                ytc ytcVar = (ytc) ((bo0) obj3).c;
                if (i == 0) {
                    nccVar.V();
                    b bVar = ytcVar.G0;
                    boolean z = (bVar == null || bVar.c.isEmpty()) ? false : true;
                    if (z) {
                        for (int i2 = 0; i2 < ytcVar.G0.c.size(); i2++) {
                            arrayList.add(k5c.i((TL_wallet.walletTransaction) ytcVar.G0.c.get(i2), ytcVar.G0.a));
                        }
                    }
                    b bVar2 = ytcVar.G0;
                    if (bVar2 != null && (bVar2.k || !bVar2.h)) {
                        arrayList.add(ebc.q(-1, 37));
                        arrayList.add(ebc.q(-2, 37));
                        arrayList.add(ebc.q(-3, 37));
                    }
                    nccVar.U();
                    if (z) {
                        long f = ytcVar.getMessagesController().m4.x0.f();
                        if (f > 0) {
                            arrayList.add(ebc.C(nd6.V(null, null, 2131742716, c.w(f, false))));
                            break;
                        }
                    }
                } else {
                    q45 q45Var = ytcVar.H0;
                    if (q45Var != null) {
                        ArrayList arrayList2 = q45Var.a;
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj4 = arrayList2.get(i3);
                            i3++;
                            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                            if (ytcVar.l0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(ytcVar.l0))) {
                                if (nftitem.gift != null) {
                                    cwc cwcVar = ytcVar.k0;
                                    int i4 = pvc.b;
                                    ebc K = ebc.K(pvc.class);
                                    K.v = 1;
                                    K.H = nftitem;
                                    K.I = cwcVar;
                                    arrayList.add(K);
                                } else {
                                    int i5 = vm2.b;
                                    ebc K2 = ebc.K(vm2.class);
                                    K2.H = nftitem;
                                    K2.v = 1;
                                    arrayList.add(K2);
                                }
                            }
                        }
                        if (arrayList.isEmpty() && !ytcVar.l0.isEmpty()) {
                            q45 q45Var2 = ytcVar.H0;
                            if (!q45Var2.i && q45Var2.g) {
                                arrayList.add(ebc.r(nd6.M0(2131747866, null)));
                            }
                        }
                        q45 q45Var3 = ytcVar.H0;
                        if (q45Var3.i) {
                            for (int i6 = 0; i6 < 3; i6++) {
                                int i7 = xm2.b;
                                ebc K3 = ebc.K(xm2.class);
                                K3.v = 1;
                                K3.d = (-1) - i6;
                                arrayList.add(K3);
                            }
                            break;
                        } else if (q45Var3.m != null) {
                            arrayList.add(ebc.e(-10001, nd6.M0(2131745747, null)));
                            break;
                        }
                    }
                }
                break;
        }
    }
}

// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d0 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // zec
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
                ccc cccVar = (ccc) obj2;
                otc otcVar = (otc) ((bn0) obj3).c;
                if (i == 0) {
                    cccVar.V();
                    b bVar = otcVar.G0;
                    boolean z = (bVar == null || bVar.c.isEmpty()) ? false : true;
                    if (z) {
                        for (int i2 = 0; i2 < otcVar.G0.c.size(); i2++) {
                            arrayList.add(a5c.i((TL_wallet.walletTransaction) otcVar.G0.c.get(i2), otcVar.G0.a));
                        }
                    }
                    b bVar2 = otcVar.G0;
                    if (bVar2 != null && (bVar2.k || !bVar2.h)) {
                        arrayList.add(tac.q(-1, 37));
                        arrayList.add(tac.q(-2, 37));
                        arrayList.add(tac.q(-3, 37));
                    }
                    cccVar.U();
                    if (z) {
                        long f = otcVar.getMessagesController().l4.x0.f();
                        if (f > 0) {
                            arrayList.add(tac.C(sc6.V(null, null, 2131742740, c.w(f, false))));
                            break;
                        }
                    }
                } else {
                    u35 u35Var = otcVar.H0;
                    if (u35Var != null) {
                        ArrayList arrayList2 = u35Var.a;
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj4 = arrayList2.get(i3);
                            i3++;
                            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                            if (otcVar.l0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(otcVar.l0))) {
                                if (nftitem.gift != null) {
                                    tvc tvcVar = otcVar.k0;
                                    int i4 = gvc.b;
                                    tac K = tac.K(gvc.class);
                                    K.v = 1;
                                    K.H = nftitem;
                                    K.I = tvcVar;
                                    arrayList.add(K);
                                } else {
                                    int i5 = xl2.b;
                                    tac K2 = tac.K(xl2.class);
                                    K2.H = nftitem;
                                    K2.v = 1;
                                    arrayList.add(K2);
                                }
                            }
                        }
                        if (arrayList.isEmpty() && !otcVar.l0.isEmpty()) {
                            u35 u35Var2 = otcVar.H0;
                            if (!u35Var2.i && u35Var2.g) {
                                arrayList.add(tac.r(sc6.M0(2131747890, null)));
                            }
                        }
                        u35 u35Var3 = otcVar.H0;
                        if (u35Var3.i) {
                            for (int i6 = 0; i6 < 3; i6++) {
                                int i7 = zl2.b;
                                tac K3 = tac.K(zl2.class);
                                K3.v = 1;
                                K3.d = (-1) - i6;
                                arrayList.add(K3);
                            }
                            break;
                        } else if (u35Var3.m != null) {
                            arrayList.add(tac.e(-10001, sc6.M0(2131745771, null)));
                            break;
                        }
                    }
                }
                break;
        }
    }
}

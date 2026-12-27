// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c0 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        String str;
        byte b = this.a;
        int i = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                e0 e0Var = (e0) obj3;
                c0c c0cVar = (c0c) obj;
                if (c0cVar != null) {
                    e0Var.c2[i] = c0cVar;
                    e0Var.a2.O(true);
                    break;
                }
                break;
            case 1:
                vz4 vz4Var = (vz4) obj3;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                if (tL_collectibleInfo != null && !vz4Var.L) {
                    wp7.w1(i).q4(tL_collectibleInfo.users, false);
                    wp7.w1(i).j4(tL_collectibleInfo.chats, false);
                    vz4Var.k1 = tL_collectibleInfo;
                    vz4Var.l1.run();
                    break;
                }
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                kce kceVar = (kce) obj2;
                bwe bweVar = (bwe) ((wp0) obj3).c;
                if (i == 0) {
                    kceVar.V();
                    b bVar = bweVar.O0;
                    boolean z = (bVar == null || bVar.c.isEmpty()) ? false : true;
                    if (z) {
                        for (int i2 = 0; i2 < bweVar.O0.c.size(); i2++) {
                            arrayList.add(y4e.i((TL_wallet.walletTransaction) bweVar.O0.c.get(i2), bweVar.O0.a));
                        }
                    }
                    b bVar2 = bweVar.O0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(zae.q(-1, 37));
                        arrayList.add(zae.q(-2, 37));
                        arrayList.add(zae.q(-3, 37));
                    }
                    kceVar.U();
                    if (z) {
                        long f = bweVar.getMessagesController().r4.E0.f();
                        if (f > 0) {
                            arrayList.add(zae.E(oo6.V(null, null, 2131742540, c.y(f, false))));
                            break;
                        }
                    }
                } else {
                    le5 le5Var = bweVar.P0;
                    if (le5Var != null) {
                        ArrayList arrayList2 = le5Var.a;
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj4 = arrayList2.get(i3);
                            i3++;
                            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                            if (bweVar.t0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(bweVar.t0))) {
                                if (nftitem.gift != null) {
                                    gye gyeVar = bweVar.s0;
                                    int i4 = sxe.b;
                                    zae M = zae.M(sxe.class);
                                    M.v = 1;
                                    M.H = nftitem;
                                    M.I = gyeVar;
                                    arrayList.add(M);
                                } else {
                                    int i5 = wp2.b;
                                    zae M2 = zae.M(wp2.class);
                                    M2.H = nftitem;
                                    M2.v = 1;
                                    arrayList.add(M2);
                                }
                            }
                        }
                        if (arrayList.isEmpty() && !bweVar.t0.isEmpty()) {
                            le5 le5Var2 = bweVar.P0;
                            if (!le5Var2.i && le5Var2.g) {
                                arrayList.add(zae.s(oo6.M0(2131747736, null)));
                            }
                        }
                        le5 le5Var3 = bweVar.P0;
                        if (le5Var3.i) {
                            for (int i6 = 0; i6 < 3; i6++) {
                                int i7 = yp2.b;
                                zae M3 = zae.M(yp2.class);
                                M3.v = 1;
                                M3.d = (-1) - i6;
                                arrayList.add(M3);
                            }
                            break;
                        } else if (le5Var3.m != null) {
                            arrayList.add(zae.e(-10001, oo6.M0(2131745613, null)));
                            break;
                        }
                    }
                }
                break;
        }
    }
}

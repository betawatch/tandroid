// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftPrice;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class kbb implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ kbb(ndb ndbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = tL_starGiftUnique;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                final jl jlVar = (jl) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = jlVar.q();
                TLMethod_payments_updateStarGiftPrice tLMethod_payments_updateStarGiftPrice = new TLMethod_payments_updateStarGiftPrice();
                final ndb ndbVar = this.b;
                tLMethod_payments_updateStarGiftPrice.stargift = ndbVar.t1();
                tLMethod_payments_updateStarGiftPrice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ndbVar.a);
                final byte b = 1;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(tLMethod_payments_updateStarGiftPrice, new RequestDelegate() { // from class: hab
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b2 = 0;
                        switch (b) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final ndb ndbVar2 = ndbVar;
                                final Runnable runnable2 = runnable;
                                if (!z) {
                                    if (tL_error != null) {
                                        cn.g3(new Runnable() { // from class: rab
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                ndb ndbVar3 = ndbVar2;
                                                switch (b3) {
                                                    case 0:
                                                        ndbVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        ndbVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                } else {
                                    cq7.w1(ndbVar2.a).e4((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final jl jlVar2 = jlVar;
                                    cn.g3(new Runnable() { // from class: qab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            kl klVar = kl.a;
                                            kl klVar2 = kl.b;
                                            Runnable runnable3 = runnable2;
                                            jl jlVar3 = jlVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            ndb ndbVar3 = ndbVar2;
                                            switch (b4) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = jlVar3.a == klVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(jlVar3.e(klVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(jlVar3.e(klVar2).q());
                                                    ndbVar3.Z1.setResellPrice(jlVar3);
                                                    fa9 fa9Var = ndbVar3.o3;
                                                    if (fa9Var != null) {
                                                        fa9Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = jlVar3.a == klVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(jlVar3.e(klVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(jlVar3.e(klVar2).q());
                                                    ndbVar3.Z1.setResellPrice(jlVar3);
                                                    fa9 fa9Var2 = ndbVar3.o3;
                                                    if (fa9Var2 != null) {
                                                        fa9Var2.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    ndbVar3.j().Q(R.raw.contact_check, 36, uo6.a0(null, null, 2131749899, ndbVar3.r1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final ndb ndbVar3 = ndbVar;
                                final Runnable runnable3 = runnable;
                                if (!z2) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            cn.g3(new Runnable() { // from class: rab
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    ndb ndbVar32 = ndbVar3;
                                                    switch (b32) {
                                                        case 0:
                                                            ndbVar32.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            ndbVar32.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            break;
                                        } else {
                                            cn.g3(new wxa(ndbVar3, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 2));
                                            break;
                                        }
                                    }
                                } else {
                                    cq7.w1(ndbVar3.a).e4((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final jl jlVar3 = jlVar;
                                    cn.g3(new Runnable() { // from class: qab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            kl klVar = kl.a;
                                            kl klVar2 = kl.b;
                                            Runnable runnable32 = runnable3;
                                            jl jlVar32 = jlVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            ndb ndbVar32 = ndbVar3;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = jlVar32.a == klVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jlVar32.e(klVar2).q());
                                                    ndbVar32.Z1.setResellPrice(jlVar32);
                                                    fa9 fa9Var = ndbVar32.o3;
                                                    if (fa9Var != null) {
                                                        fa9Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = jlVar32.a == klVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jlVar32.e(klVar2).q());
                                                    ndbVar32.Z1.setResellPrice(jlVar32);
                                                    fa9 fa9Var2 = ndbVar32.o3;
                                                    if (fa9Var2 != null) {
                                                        fa9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    ndbVar32.j().Q(R.raw.contact_check, 36, uo6.a0(null, null, 2131749899, ndbVar32.r1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                cxc cxcVar = (cxc) obj;
                Boolean bool = (Boolean) obj2;
                ndb ndbVar2 = this.b;
                xt9 xt9Var = ndbVar2.X2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (xt9Var == null) {
                    xt9 xt9Var2 = new xt9(ndbVar2.a, tL_starGiftUnique2.gift_id);
                    ndbVar2.X2 = xt9Var2;
                    xt9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    kcb[] kcbVarArr = ndbVar2.Z1.Q.n;
                    if (i >= kcbVarArr.length) {
                        yt9 yt9Var = new yt9(ndbVar2.getContext(), tL_starGiftUnique2.title, ndbVar2.X2);
                        yt9Var.e2.addAll(hashSet);
                        yt9Var.g2.O(true);
                        yt9Var.f2 = bool.booleanValue();
                        yt9Var.Y1.set(cn.W2(uo6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        yt9Var.c2 = new ea2(cxcVar, (byte) 4);
                        yt9Var.d2 = new er1(ndbVar2, cxcVar, (byte) 2);
                        yt9Var.a2 = new cab(ndbVar2, (byte) 1);
                        yt9Var.b2 = new u9b(ndbVar2, (byte) 5);
                        yt9Var.show();
                        break;
                    } else {
                        TL_stars.StarGift starGift = kcbVarArr[i].r;
                        if ((starGift != null ? starGift : null) != null) {
                            if (starGift == null) {
                                starGift = null;
                            }
                            hashSet.add(Long.valueOf(starGift.id));
                        }
                        i++;
                    }
                }
            default:
                final jl jlVar2 = (jl) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = jlVar2.q();
                TLMethod_payments_updateStarGiftPrice tLMethod_payments_updateStarGiftPrice2 = new TLMethod_payments_updateStarGiftPrice();
                final ndb ndbVar3 = this.b;
                tLMethod_payments_updateStarGiftPrice2.stargift = ndbVar3.t1();
                tLMethod_payments_updateStarGiftPrice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(ndbVar3.a);
                final byte b2 = 0;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(tLMethod_payments_updateStarGiftPrice2, new RequestDelegate() { // from class: hab
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b22 = 0;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final ndb ndbVar22 = ndbVar3;
                                final Runnable runnable22 = runnable2;
                                if (!z) {
                                    if (tL_error != null) {
                                        cn.g3(new Runnable() { // from class: rab
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                ndb ndbVar32 = ndbVar22;
                                                switch (b32) {
                                                    case 0:
                                                        ndbVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        ndbVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                } else {
                                    cq7.w1(ndbVar22.a).e4((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final jl jlVar22 = jlVar2;
                                    cn.g3(new Runnable() { // from class: qab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b3;
                                            kl klVar = kl.a;
                                            kl klVar2 = kl.b;
                                            Runnable runnable32 = runnable22;
                                            jl jlVar32 = jlVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            ndb ndbVar32 = ndbVar22;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = jlVar32.a == klVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jlVar32.e(klVar2).q());
                                                    ndbVar32.Z1.setResellPrice(jlVar32);
                                                    fa9 fa9Var = ndbVar32.o3;
                                                    if (fa9Var != null) {
                                                        fa9Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = jlVar32.a == klVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jlVar32.e(klVar2).q());
                                                    ndbVar32.Z1.setResellPrice(jlVar32);
                                                    fa9 fa9Var2 = ndbVar32.o3;
                                                    if (fa9Var2 != null) {
                                                        fa9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    ndbVar32.j().Q(R.raw.contact_check, 36, uo6.a0(null, null, 2131749899, ndbVar32.r1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final ndb ndbVar32 = ndbVar3;
                                final Runnable runnable3 = runnable2;
                                if (!z2) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            cn.g3(new Runnable() { // from class: rab
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    ndb ndbVar322 = ndbVar32;
                                                    switch (b32) {
                                                        case 0:
                                                            ndbVar322.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            ndbVar322.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            break;
                                        } else {
                                            cn.g3(new wxa(ndbVar32, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 2));
                                            break;
                                        }
                                    }
                                } else {
                                    cq7.w1(ndbVar32.a).e4((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final jl jlVar3 = jlVar2;
                                    cn.g3(new Runnable() { // from class: qab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            kl klVar = kl.a;
                                            kl klVar2 = kl.b;
                                            Runnable runnable32 = runnable3;
                                            jl jlVar32 = jlVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            ndb ndbVar322 = ndbVar32;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = jlVar32.a == klVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(jlVar32.e(klVar2).q());
                                                    ndbVar322.Z1.setResellPrice(jlVar32);
                                                    fa9 fa9Var = ndbVar322.o3;
                                                    if (fa9Var != null) {
                                                        fa9Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = jlVar32.a == klVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(jlVar32.e(klVar2).q());
                                                    ndbVar322.Z1.setResellPrice(jlVar32);
                                                    fa9 fa9Var2 = ndbVar322.o3;
                                                    if (fa9Var2 != null) {
                                                        fa9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    ndbVar322.j().Q(R.raw.contact_check, 36, uo6.a0(null, null, 2131749899, ndbVar322.r1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}

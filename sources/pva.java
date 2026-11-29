// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pva implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ pva(sxa sxaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = tL_starGiftUnique;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                final ok okVar = (ok) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = okVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final sxa sxaVar = this.b;
                updatestargiftprice.stargift = sxaVar.v1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(sxaVar.a);
                final byte b = 0;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() { // from class: pua
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b2 = 0;
                        switch (b) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final sxa sxaVar2 = sxaVar;
                                final Runnable runnable2 = runnable;
                                if (!z) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            hm.c3(new Runnable() { // from class: yua
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    Runnable runnable3 = runnable2;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    sxa sxaVar3 = sxaVar2;
                                                    switch (b3) {
                                                        case 0:
                                                            sxaVar3.j().g0(tL_error2, false);
                                                            if (runnable3 != null) {
                                                                runnable3.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            sxaVar3.j().g0(tL_error2, false);
                                                            if (runnable3 != null) {
                                                                runnable3.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            break;
                                        } else {
                                            hm.c3(new as6(sxaVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 26));
                                            break;
                                        }
                                    }
                                } else {
                                    ye7.t1(sxaVar2.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final ok okVar2 = okVar;
                                    hm.c3(new Runnable() { // from class: xua
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            pk pkVar = pk.a;
                                            pk pkVar2 = pk.b;
                                            Runnable runnable3 = runnable2;
                                            ok okVar3 = okVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            sxa sxaVar3 = sxaVar2;
                                            switch (b4) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = okVar3.a == pkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(okVar3.e(pkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(okVar3.e(pkVar2).q());
                                                    sxaVar3.a2.setResellPrice(okVar3);
                                                    gw8 gw8Var = sxaVar3.i3;
                                                    if (gw8Var != null) {
                                                        gw8Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    sxaVar3.j().Q(R.raw.contact_check, 36, nd6.a0(null, null, 2131749948, sxaVar3.t1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = okVar3.a == pkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(okVar3.e(pkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(okVar3.e(pkVar2).q());
                                                    sxaVar3.a2.setResellPrice(okVar3);
                                                    gw8 gw8Var2 = sxaVar3.i3;
                                                    if (gw8Var2 != null) {
                                                        gw8Var2.run();
                                                    }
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
                                break;
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final sxa sxaVar3 = sxaVar;
                                final Runnable runnable3 = runnable;
                                if (!z2) {
                                    if (tL_error != null) {
                                        final byte b4 = 1;
                                        hm.c3(new Runnable() { // from class: yua
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                sxa sxaVar32 = sxaVar3;
                                                switch (b32) {
                                                    case 0:
                                                        sxaVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        sxaVar32.j().g0(tL_error2, false);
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
                                    ye7.t1(sxaVar3.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final ok okVar3 = okVar;
                                    hm.c3(new Runnable() { // from class: xua
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            pk pkVar = pk.a;
                                            pk pkVar2 = pk.b;
                                            Runnable runnable32 = runnable3;
                                            ok okVar32 = okVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            sxa sxaVar32 = sxaVar3;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = okVar32.a == pkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(okVar32.e(pkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(okVar32.e(pkVar2).q());
                                                    sxaVar32.a2.setResellPrice(okVar32);
                                                    gw8 gw8Var = sxaVar32.i3;
                                                    if (gw8Var != null) {
                                                        gw8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    sxaVar32.j().Q(R.raw.contact_check, 36, nd6.a0(null, null, 2131749948, sxaVar32.t1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = okVar32.a == pkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(okVar32.e(pkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(okVar32.e(pkVar2).q());
                                                    sxaVar32.a2.setResellPrice(okVar32);
                                                    gw8 gw8Var2 = sxaVar32.i3;
                                                    if (gw8Var2 != null) {
                                                        gw8Var2.run();
                                                    }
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
                                break;
                        }
                    }
                });
                break;
            case 1:
                rfc rfcVar = (rfc) obj;
                Boolean bool = (Boolean) obj2;
                sxa sxaVar2 = this.b;
                fg9 fg9Var = sxaVar2.R2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (fg9Var == null) {
                    fg9 fg9Var2 = new fg9(sxaVar2.a, tL_starGiftUnique2.gift_id);
                    sxaVar2.R2 = fg9Var2;
                    fg9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    pwa[] pwaVarArr = sxaVar2.a2.N.n;
                    if (i >= pwaVarArr.length) {
                        gg9 gg9Var = new gg9(sxaVar2.getContext(), tL_starGiftUnique2.title, sxaVar2.R2);
                        gg9Var.b2.addAll(hashSet);
                        gg9Var.d2.O(true);
                        gg9Var.c2 = bool.booleanValue();
                        gg9Var.Z1.set(hm.S2(nd6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        gg9Var.a2 = new p72(rfcVar, (byte) 4);
                        gg9Var.show();
                        break;
                    } else {
                        TL_stars.StarGift starGift = pwaVarArr[i].h;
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
                final ok okVar2 = (ok) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = okVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final sxa sxaVar3 = this.b;
                updatestargiftprice2.stargift = sxaVar3.v1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(sxaVar3.a);
                final byte b2 = 1;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() { // from class: pua
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b22 = 0;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final sxa sxaVar22 = sxaVar3;
                                final Runnable runnable22 = runnable2;
                                if (!z) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            hm.c3(new Runnable() { // from class: yua
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b22;
                                                    Runnable runnable32 = runnable22;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    sxa sxaVar32 = sxaVar22;
                                                    switch (b32) {
                                                        case 0:
                                                            sxaVar32.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            sxaVar32.j().g0(tL_error2, false);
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
                                            hm.c3(new as6(sxaVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 26));
                                            break;
                                        }
                                    }
                                } else {
                                    ye7.t1(sxaVar22.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final ok okVar22 = okVar2;
                                    hm.c3(new Runnable() { // from class: xua
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b3;
                                            pk pkVar = pk.a;
                                            pk pkVar2 = pk.b;
                                            Runnable runnable32 = runnable22;
                                            ok okVar32 = okVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            sxa sxaVar32 = sxaVar22;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = okVar32.a == pkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(okVar32.e(pkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(okVar32.e(pkVar2).q());
                                                    sxaVar32.a2.setResellPrice(okVar32);
                                                    gw8 gw8Var = sxaVar32.i3;
                                                    if (gw8Var != null) {
                                                        gw8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    sxaVar32.j().Q(R.raw.contact_check, 36, nd6.a0(null, null, 2131749948, sxaVar32.t1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = okVar32.a == pkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(okVar32.e(pkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(okVar32.e(pkVar2).q());
                                                    sxaVar32.a2.setResellPrice(okVar32);
                                                    gw8 gw8Var2 = sxaVar32.i3;
                                                    if (gw8Var2 != null) {
                                                        gw8Var2.run();
                                                    }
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
                                break;
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final sxa sxaVar32 = sxaVar3;
                                final Runnable runnable3 = runnable2;
                                if (!z2) {
                                    if (tL_error != null) {
                                        final byte b4 = 1;
                                        hm.c3(new Runnable() { // from class: yua
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                sxa sxaVar322 = sxaVar32;
                                                switch (b32) {
                                                    case 0:
                                                        sxaVar322.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        sxaVar322.j().g0(tL_error2, false);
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
                                    ye7.t1(sxaVar32.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final ok okVar3 = okVar2;
                                    hm.c3(new Runnable() { // from class: xua
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            pk pkVar = pk.a;
                                            pk pkVar2 = pk.b;
                                            Runnable runnable32 = runnable3;
                                            ok okVar32 = okVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            sxa sxaVar322 = sxaVar32;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = okVar32.a == pkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(okVar32.e(pkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(okVar32.e(pkVar2).q());
                                                    sxaVar322.a2.setResellPrice(okVar32);
                                                    gw8 gw8Var = sxaVar322.i3;
                                                    if (gw8Var != null) {
                                                        gw8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    sxaVar322.j().Q(R.raw.contact_check, 36, nd6.a0(null, null, 2131749948, sxaVar322.t1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = okVar32.a == pkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(okVar32.e(pkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(okVar32.e(pkVar2).q());
                                                    sxaVar322.a2.setResellPrice(okVar32);
                                                    gw8 gw8Var2 = sxaVar322.i3;
                                                    if (gw8Var2 != null) {
                                                        gw8Var2.run();
                                                    }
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
                                break;
                        }
                    }
                });
                break;
        }
    }
}

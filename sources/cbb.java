// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cbb implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ cbb(hdb hdbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = tL_starGiftUnique;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                final hl hlVar = (hl) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = hlVar.q();
                xdd xddVar = new xdd();
                final hdb hdbVar = this.b;
                xddVar.stargift = hdbVar.t1();
                xddVar.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hdbVar.a);
                final byte b = 1;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(xddVar, new RequestDelegate() { // from class: z9b
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b2 = 0;
                        switch (b) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final hdb hdbVar2 = hdbVar;
                                final Runnable runnable2 = runnable;
                                if (!z) {
                                    if (tL_error != null) {
                                        an.h3(new Runnable() { // from class: jab
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                hdb hdbVar3 = hdbVar2;
                                                switch (b3) {
                                                    case 0:
                                                        hdbVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        hdbVar3.j().g0(tL_error2, false);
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
                                    wp7.w1(hdbVar2.a).f4((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final hl hlVar2 = hlVar;
                                    an.h3(new Runnable() { // from class: iab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            il ilVar = il.a;
                                            il ilVar2 = il.b;
                                            Runnable runnable3 = runnable2;
                                            hl hlVar3 = hlVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            hdb hdbVar3 = hdbVar2;
                                            switch (b4) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = hlVar3.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(hlVar3.e(ilVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(hlVar3.e(ilVar2).q());
                                                    hdbVar3.Z1.setResellPrice(hlVar3);
                                                    ba9 ba9Var = hdbVar3.o3;
                                                    if (ba9Var != null) {
                                                        ba9Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = hlVar3.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(hlVar3.e(ilVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(hlVar3.e(ilVar2).q());
                                                    hdbVar3.Z1.setResellPrice(hlVar3);
                                                    ba9 ba9Var2 = hdbVar3.o3;
                                                    if (ba9Var2 != null) {
                                                        ba9Var2.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    hdbVar3.j().Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131749899, hdbVar3.r1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final hdb hdbVar3 = hdbVar;
                                final Runnable runnable3 = runnable;
                                if (!z2) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            an.h3(new Runnable() { // from class: jab
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    hdb hdbVar32 = hdbVar3;
                                                    switch (b32) {
                                                        case 0:
                                                            hdbVar32.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            hdbVar32.j().g0(tL_error2, false);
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
                                            an.h3(new oxa(hdbVar3, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 2));
                                            break;
                                        }
                                    }
                                } else {
                                    wp7.w1(hdbVar3.a).f4((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final hl hlVar3 = hlVar;
                                    an.h3(new Runnable() { // from class: iab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            il ilVar = il.a;
                                            il ilVar2 = il.b;
                                            Runnable runnable32 = runnable3;
                                            hl hlVar32 = hlVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            hdb hdbVar32 = hdbVar3;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = hlVar32.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(hlVar32.e(ilVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(hlVar32.e(ilVar2).q());
                                                    hdbVar32.Z1.setResellPrice(hlVar32);
                                                    ba9 ba9Var = hdbVar32.o3;
                                                    if (ba9Var != null) {
                                                        ba9Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = hlVar32.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(hlVar32.e(ilVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(hlVar32.e(ilVar2).q());
                                                    hdbVar32.Z1.setResellPrice(hlVar32);
                                                    ba9 ba9Var2 = hdbVar32.o3;
                                                    if (ba9Var2 != null) {
                                                        ba9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    hdbVar32.j().Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131749899, hdbVar32.r1())).j();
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
                ege egeVar = (ege) obj;
                Boolean bool = (Boolean) obj2;
                hdb hdbVar2 = this.b;
                tt9 tt9Var = hdbVar2.X2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (tt9Var == null) {
                    tt9 tt9Var2 = new tt9(hdbVar2.a, tL_starGiftUnique2.gift_id);
                    hdbVar2.X2 = tt9Var2;
                    tt9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    ecb[] ecbVarArr = hdbVar2.Z1.Q.n;
                    if (i >= ecbVarArr.length) {
                        ut9 ut9Var = new ut9(hdbVar2.getContext(), tL_starGiftUnique2.title, hdbVar2.X2);
                        ut9Var.e2.addAll(hashSet);
                        ut9Var.g2.O(true);
                        ut9Var.f2 = bool.booleanValue();
                        ut9Var.Y1.set(an.X2(oo6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        ut9Var.c2 = new y92(egeVar, (byte) 4);
                        ut9Var.d2 = new zq1(hdbVar2, egeVar, (byte) 2);
                        ut9Var.a2 = new v9b(hdbVar2, (byte) 1);
                        ut9Var.b2 = new n9b(hdbVar2, (byte) 5);
                        ut9Var.show();
                        break;
                    } else {
                        TL_stars.StarGift starGift = ecbVarArr[i].r;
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
                final hl hlVar2 = (hl) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = hlVar2.q();
                xdd xddVar2 = new xdd();
                final hdb hdbVar3 = this.b;
                xddVar2.stargift = hdbVar3.t1();
                xddVar2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(hdbVar3.a);
                final byte b2 = 0;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(xddVar2, new RequestDelegate() { // from class: z9b
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b22 = 0;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final hdb hdbVar22 = hdbVar3;
                                final Runnable runnable22 = runnable2;
                                if (!z) {
                                    if (tL_error != null) {
                                        an.h3(new Runnable() { // from class: jab
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                hdb hdbVar32 = hdbVar22;
                                                switch (b32) {
                                                    case 0:
                                                        hdbVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        hdbVar32.j().g0(tL_error2, false);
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
                                    wp7.w1(hdbVar22.a).f4((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final hl hlVar22 = hlVar2;
                                    an.h3(new Runnable() { // from class: iab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b3;
                                            il ilVar = il.a;
                                            il ilVar2 = il.b;
                                            Runnable runnable32 = runnable22;
                                            hl hlVar32 = hlVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            hdb hdbVar32 = hdbVar22;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = hlVar32.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(hlVar32.e(ilVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(hlVar32.e(ilVar2).q());
                                                    hdbVar32.Z1.setResellPrice(hlVar32);
                                                    ba9 ba9Var = hdbVar32.o3;
                                                    if (ba9Var != null) {
                                                        ba9Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = hlVar32.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(hlVar32.e(ilVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(hlVar32.e(ilVar2).q());
                                                    hdbVar32.Z1.setResellPrice(hlVar32);
                                                    ba9 ba9Var2 = hdbVar32.o3;
                                                    if (ba9Var2 != null) {
                                                        ba9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    hdbVar32.j().Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131749899, hdbVar32.r1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final hdb hdbVar32 = hdbVar3;
                                final Runnable runnable3 = runnable2;
                                if (!z2) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            an.h3(new Runnable() { // from class: jab
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    hdb hdbVar322 = hdbVar32;
                                                    switch (b32) {
                                                        case 0:
                                                            hdbVar322.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            hdbVar322.j().g0(tL_error2, false);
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
                                            an.h3(new oxa(hdbVar32, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 2));
                                            break;
                                        }
                                    }
                                } else {
                                    wp7.w1(hdbVar32.a).f4((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final hl hlVar3 = hlVar2;
                                    an.h3(new Runnable() { // from class: iab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            il ilVar = il.a;
                                            il ilVar2 = il.b;
                                            Runnable runnable32 = runnable3;
                                            hl hlVar32 = hlVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            hdb hdbVar322 = hdbVar32;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = hlVar32.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(hlVar32.e(ilVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(hlVar32.e(ilVar2).q());
                                                    hdbVar322.Z1.setResellPrice(hlVar32);
                                                    ba9 ba9Var = hdbVar322.o3;
                                                    if (ba9Var != null) {
                                                        ba9Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = hlVar32.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(hlVar32.e(ilVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(hlVar32.e(ilVar2).q());
                                                    hdbVar322.Z1.setResellPrice(hlVar32);
                                                    ba9 ba9Var2 = hdbVar322.o3;
                                                    if (ba9Var2 != null) {
                                                        ba9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    hdbVar322.j().Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131749899, hdbVar322.r1())).j();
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

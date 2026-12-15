// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q2b implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ q2b(v4b v4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                final ik ikVar = (ik) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = ikVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final v4b v4bVar = this.b;
                updatestargiftprice.stargift = v4bVar.q1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(v4bVar.a);
                final byte b = 0;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() { // from class: l1b
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b2 = 0;
                        switch (b) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final v4b v4bVar2 = v4bVar;
                                final Runnable runnable2 = runnable;
                                if (!z) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            bm.f3(new Runnable() { // from class: a2b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    Runnable runnable3 = runnable2;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    v4b v4bVar3 = v4bVar2;
                                                    switch (b3) {
                                                        case 0:
                                                            v4bVar3.j().g0(tL_error2, false);
                                                            if (runnable3 != null) {
                                                                runnable3.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            v4bVar3.j().g0(tL_error2, false);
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
                                            bm.f3(new kw6(v4bVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 27));
                                            break;
                                        }
                                    }
                                } else {
                                    oj7.s1(v4bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final ik ikVar2 = ikVar;
                                    bm.f3(new Runnable() { // from class: z1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable3 = runnable2;
                                            ik ikVar3 = ikVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            v4b v4bVar3 = v4bVar2;
                                            switch (b4) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = ikVar3.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(ikVar3.e(jkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ikVar3.e(jkVar2).q());
                                                    v4bVar3.W1.setResellPrice(ikVar3);
                                                    y29 y29Var = v4bVar3.i3;
                                                    if (y29Var != null) {
                                                        y29Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    v4bVar3.j().Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131749970, v4bVar3.o1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = ikVar3.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar3.e(jkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ikVar3.e(jkVar2).q());
                                                    v4bVar3.W1.setResellPrice(ikVar3);
                                                    y29 y29Var2 = v4bVar3.i3;
                                                    if (y29Var2 != null) {
                                                        y29Var2.run();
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
                                final v4b v4bVar3 = v4bVar;
                                final Runnable runnable3 = runnable;
                                if (!z2) {
                                    if (tL_error != null) {
                                        final byte b4 = 1;
                                        bm.f3(new Runnable() { // from class: a2b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                v4b v4bVar32 = v4bVar3;
                                                switch (b32) {
                                                    case 0:
                                                        v4bVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        v4bVar32.j().g0(tL_error2, false);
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
                                    oj7.s1(v4bVar3.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final ik ikVar3 = ikVar;
                                    bm.f3(new Runnable() { // from class: z1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable32 = runnable3;
                                            ik ikVar32 = ikVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            v4b v4bVar32 = v4bVar3;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    v4bVar32.W1.setResellPrice(ikVar32);
                                                    y29 y29Var = v4bVar32.i3;
                                                    if (y29Var != null) {
                                                        y29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    v4bVar32.j().Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131749970, v4bVar32.o1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    v4bVar32.W1.setResellPrice(ikVar32);
                                                    y29 y29Var2 = v4bVar32.i3;
                                                    if (y29Var2 != null) {
                                                        y29Var2.run();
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
                cnc cncVar = (cnc) obj;
                Boolean bool = (Boolean) obj2;
                v4b v4bVar2 = this.b;
                im9 im9Var = v4bVar2.R2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (im9Var == null) {
                    im9 im9Var2 = new im9(v4bVar2.a, tL_starGiftUnique2.gift_id);
                    v4bVar2.R2 = im9Var2;
                    im9Var2.a();
                }
                HashSet hashSet = new HashSet();
                byte b2 = 0;
                int i = 0;
                while (true) {
                    r3b[] r3bVarArr = v4bVar2.W1.N.n;
                    if (i >= r3bVarArr.length) {
                        jm9 jm9Var = new jm9(v4bVar2.getContext(), tL_starGiftUnique2.title, v4bVar2.R2);
                        jm9Var.b2.addAll(hashSet);
                        jm9Var.d2.O(true);
                        jm9Var.c2 = bool.booleanValue();
                        jm9Var.V1.set(bm.V2(ki6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        jm9Var.Z1 = new g82(cncVar, (byte) 4);
                        jm9Var.a2 = new op1(v4bVar2, cncVar, (byte) 2);
                        jm9Var.X1 = new o1b(v4bVar2, b2);
                        jm9Var.Y1 = new d1b(v4bVar2, (byte) 5);
                        jm9Var.show();
                        break;
                    } else {
                        TL_stars.StarGift starGift = r3bVarArr[i].r;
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
                final ik ikVar2 = (ik) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = ikVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final v4b v4bVar3 = this.b;
                updatestargiftprice2.stargift = v4bVar3.q1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(v4bVar3.a);
                final byte b3 = 1;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() { // from class: l1b
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b22 = 0;
                        switch (b3) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final v4b v4bVar22 = v4bVar3;
                                final Runnable runnable22 = runnable2;
                                if (!z) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            bm.f3(new Runnable() { // from class: a2b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b22;
                                                    Runnable runnable32 = runnable22;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    v4b v4bVar32 = v4bVar22;
                                                    switch (b32) {
                                                        case 0:
                                                            v4bVar32.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            v4bVar32.j().g0(tL_error2, false);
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
                                            bm.f3(new kw6(v4bVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 27));
                                            break;
                                        }
                                    }
                                } else {
                                    oj7.s1(v4bVar22.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b32 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final ik ikVar22 = ikVar2;
                                    bm.f3(new Runnable() { // from class: z1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b32;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable32 = runnable22;
                                            ik ikVar32 = ikVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            v4b v4bVar32 = v4bVar22;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    v4bVar32.W1.setResellPrice(ikVar32);
                                                    y29 y29Var = v4bVar32.i3;
                                                    if (y29Var != null) {
                                                        y29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    v4bVar32.j().Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131749970, v4bVar32.o1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    v4bVar32.W1.setResellPrice(ikVar32);
                                                    y29 y29Var2 = v4bVar32.i3;
                                                    if (y29Var2 != null) {
                                                        y29Var2.run();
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
                                final v4b v4bVar32 = v4bVar3;
                                final Runnable runnable3 = runnable2;
                                if (!z2) {
                                    if (tL_error != null) {
                                        final byte b4 = 1;
                                        bm.f3(new Runnable() { // from class: a2b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b322 = b4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                v4b v4bVar322 = v4bVar32;
                                                switch (b322) {
                                                    case 0:
                                                        v4bVar322.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        v4bVar322.j().g0(tL_error2, false);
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
                                    oj7.s1(v4bVar32.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final ik ikVar3 = ikVar2;
                                    bm.f3(new Runnable() { // from class: z1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable32 = runnable3;
                                            ik ikVar32 = ikVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            v4b v4bVar322 = v4bVar32;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    v4bVar322.W1.setResellPrice(ikVar32);
                                                    y29 y29Var = v4bVar322.i3;
                                                    if (y29Var != null) {
                                                        y29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    v4bVar322.j().Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131749970, v4bVar322.o1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    v4bVar322.W1.setResellPrice(ikVar32);
                                                    y29 y29Var2 = v4bVar322.i3;
                                                    if (y29Var2 != null) {
                                                        y29Var2.run();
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

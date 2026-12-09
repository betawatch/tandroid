// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f1b implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ f1b(h3b h3bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                final ik ikVar = (ik) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = ikVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final h3b h3bVar = this.b;
                updatestargiftprice.stargift = h3bVar.p1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h3bVar.a);
                final byte b = 1;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() { // from class: e0b
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b2 = 0;
                        switch (b) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final h3b h3bVar2 = h3bVar;
                                final Runnable runnable2 = runnable;
                                if (!z) {
                                    if (tL_error != null) {
                                        bm.f3(new Runnable() { // from class: p0b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                h3b h3bVar3 = h3bVar2;
                                                switch (b3) {
                                                    case 0:
                                                        h3bVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        h3bVar3.j().g0(tL_error2, false);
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
                                    xi7.s1(h3bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final ik ikVar2 = ikVar;
                                    bm.f3(new Runnable() { // from class: o0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable3 = runnable2;
                                            ik ikVar3 = ikVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            h3b h3bVar3 = h3bVar2;
                                            switch (b4) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = ikVar3.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(ikVar3.e(jkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ikVar3.e(jkVar2).q());
                                                    h3bVar3.W1.setResellPrice(ikVar3);
                                                    a29 a29Var = h3bVar3.f3;
                                                    if (a29Var != null) {
                                                        a29Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = ikVar3.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar3.e(jkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ikVar3.e(jkVar2).q());
                                                    h3bVar3.W1.setResellPrice(ikVar3);
                                                    a29 a29Var2 = h3bVar3.f3;
                                                    if (a29Var2 != null) {
                                                        a29Var2.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    h3bVar3.j().Q(R.raw.contact_check, 36, kh6.a0(null, null, 2131749973, h3bVar3.n1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final h3b h3bVar3 = h3bVar;
                                final Runnable runnable3 = runnable;
                                if (!z2) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            bm.f3(new Runnable() { // from class: p0b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    h3b h3bVar32 = h3bVar3;
                                                    switch (b32) {
                                                        case 0:
                                                            h3bVar32.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            h3bVar32.j().g0(tL_error2, false);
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
                                            bm.f3(new vv6(h3bVar3, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 27));
                                            break;
                                        }
                                    }
                                } else {
                                    xi7.s1(h3bVar3.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final ik ikVar3 = ikVar;
                                    bm.f3(new Runnable() { // from class: o0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable32 = runnable3;
                                            ik ikVar32 = ikVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            h3b h3bVar32 = h3bVar3;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    h3bVar32.W1.setResellPrice(ikVar32);
                                                    a29 a29Var = h3bVar32.f3;
                                                    if (a29Var != null) {
                                                        a29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    h3bVar32.W1.setResellPrice(ikVar32);
                                                    a29 a29Var2 = h3bVar32.f3;
                                                    if (a29Var2 != null) {
                                                        a29Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    h3bVar32.j().Q(R.raw.contact_check, 36, kh6.a0(null, null, 2131749973, h3bVar32.n1())).j();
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
                glc glcVar = (glc) obj;
                Boolean bool = (Boolean) obj2;
                h3b h3bVar2 = this.b;
                hl9 hl9Var = h3bVar2.O2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (hl9Var == null) {
                    hl9 hl9Var2 = new hl9(h3bVar2.a, tL_starGiftUnique2.gift_id);
                    h3bVar2.O2 = hl9Var2;
                    hl9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    e2b[] e2bVarArr = h3bVar2.W1.N.n;
                    if (i >= e2bVarArr.length) {
                        il9 il9Var = new il9(h3bVar2.getContext(), tL_starGiftUnique2.title, h3bVar2.O2);
                        il9Var.X1.addAll(hashSet);
                        il9Var.Z1.O(true);
                        il9Var.Y1 = bool.booleanValue();
                        il9Var.V1.set(bm.V2(kh6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        il9Var.W1 = new j82(glcVar, (byte) 4);
                        il9Var.show();
                        break;
                    } else {
                        TL_stars.StarGift starGift = e2bVarArr[i].h;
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
                final h3b h3bVar3 = this.b;
                updatestargiftprice2.stargift = h3bVar3.p1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(h3bVar3.a);
                final byte b2 = 0;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() { // from class: e0b
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b22 = 0;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final h3b h3bVar22 = h3bVar3;
                                final Runnable runnable22 = runnable2;
                                if (!z) {
                                    if (tL_error != null) {
                                        bm.f3(new Runnable() { // from class: p0b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                h3b h3bVar32 = h3bVar22;
                                                switch (b32) {
                                                    case 0:
                                                        h3bVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        h3bVar32.j().g0(tL_error2, false);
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
                                    xi7.s1(h3bVar22.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final ik ikVar22 = ikVar2;
                                    bm.f3(new Runnable() { // from class: o0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b3;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable32 = runnable22;
                                            ik ikVar32 = ikVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            h3b h3bVar32 = h3bVar22;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    h3bVar32.W1.setResellPrice(ikVar32);
                                                    a29 a29Var = h3bVar32.f3;
                                                    if (a29Var != null) {
                                                        a29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    h3bVar32.W1.setResellPrice(ikVar32);
                                                    a29 a29Var2 = h3bVar32.f3;
                                                    if (a29Var2 != null) {
                                                        a29Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    h3bVar32.j().Q(R.raw.contact_check, 36, kh6.a0(null, null, 2131749973, h3bVar32.n1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final h3b h3bVar32 = h3bVar3;
                                final Runnable runnable3 = runnable2;
                                if (!z2) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            bm.f3(new Runnable() { // from class: p0b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    h3b h3bVar322 = h3bVar32;
                                                    switch (b32) {
                                                        case 0:
                                                            h3bVar322.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            h3bVar322.j().g0(tL_error2, false);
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
                                            bm.f3(new vv6(h3bVar32, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 27));
                                            break;
                                        }
                                    }
                                } else {
                                    xi7.s1(h3bVar32.a).Z3((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final ik ikVar3 = ikVar2;
                                    bm.f3(new Runnable() { // from class: o0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable32 = runnable3;
                                            ik ikVar32 = ikVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            h3b h3bVar322 = h3bVar32;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    h3bVar322.W1.setResellPrice(ikVar32);
                                                    a29 a29Var = h3bVar322.f3;
                                                    if (a29Var != null) {
                                                        a29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = ikVar32.a == jkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    h3bVar322.W1.setResellPrice(ikVar32);
                                                    a29 a29Var2 = h3bVar322.f3;
                                                    if (a29Var2 != null) {
                                                        a29Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    h3bVar322.j().Q(R.raw.contact_check, 36, kh6.a0(null, null, 2131749973, h3bVar322.n1())).j();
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

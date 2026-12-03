// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nya implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ nya(p0b p0bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                final vj vjVar = (vj) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = vjVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final p0b p0bVar = this.b;
                updatestargiftprice.stargift = p0bVar.p1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(p0bVar.a);
                final byte b = 0;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() { // from class: lxa
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b2 = 0;
                        switch (b) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final p0b p0bVar2 = p0bVar;
                                final Runnable runnable2 = runnable;
                                if (!z) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            ol.d3(new Runnable() { // from class: uxa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    Runnable runnable3 = runnable2;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    p0b p0bVar3 = p0bVar2;
                                                    switch (b3) {
                                                        case 0:
                                                            p0bVar3.j().g0(tL_error2, false);
                                                            if (runnable3 != null) {
                                                                runnable3.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            p0bVar3.j().g0(tL_error2, false);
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
                                            ol.d3(new yt6(p0bVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 26));
                                            break;
                                        }
                                    }
                                } else {
                                    yg7.s1(p0bVar2.a).X3((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final vj vjVar2 = vjVar;
                                    ol.d3(new Runnable() { // from class: txa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            wj wjVar = wj.a;
                                            wj wjVar2 = wj.b;
                                            Runnable runnable3 = runnable2;
                                            vj vjVar3 = vjVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            p0b p0bVar3 = p0bVar2;
                                            switch (b4) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = vjVar3.a == wjVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(vjVar3.e(wjVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(vjVar3.e(wjVar2).q());
                                                    p0bVar3.W1.setResellPrice(vjVar3);
                                                    zy8 zy8Var = p0bVar3.e3;
                                                    if (zy8Var != null) {
                                                        zy8Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    p0bVar3.j().Q(R.raw.contact_check, 36, of6.a0(null, null, 2131749972, p0bVar3.n1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = vjVar3.a == wjVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(vjVar3.e(wjVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(vjVar3.e(wjVar2).q());
                                                    p0bVar3.W1.setResellPrice(vjVar3);
                                                    zy8 zy8Var2 = p0bVar3.e3;
                                                    if (zy8Var2 != null) {
                                                        zy8Var2.run();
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
                                final p0b p0bVar3 = p0bVar;
                                final Runnable runnable3 = runnable;
                                if (!z2) {
                                    if (tL_error != null) {
                                        final byte b4 = 1;
                                        ol.d3(new Runnable() { // from class: uxa
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                p0b p0bVar32 = p0bVar3;
                                                switch (b32) {
                                                    case 0:
                                                        p0bVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        p0bVar32.j().g0(tL_error2, false);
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
                                    yg7.s1(p0bVar3.a).X3((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final vj vjVar3 = vjVar;
                                    ol.d3(new Runnable() { // from class: txa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            wj wjVar = wj.a;
                                            wj wjVar2 = wj.b;
                                            Runnable runnable32 = runnable3;
                                            vj vjVar32 = vjVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            p0b p0bVar32 = p0bVar3;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = vjVar32.a == wjVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(vjVar32.e(wjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(vjVar32.e(wjVar2).q());
                                                    p0bVar32.W1.setResellPrice(vjVar32);
                                                    zy8 zy8Var = p0bVar32.e3;
                                                    if (zy8Var != null) {
                                                        zy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    p0bVar32.j().Q(R.raw.contact_check, 36, of6.a0(null, null, 2131749972, p0bVar32.n1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = vjVar32.a == wjVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(vjVar32.e(wjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(vjVar32.e(wjVar2).q());
                                                    p0bVar32.W1.setResellPrice(vjVar32);
                                                    zy8 zy8Var2 = p0bVar32.e3;
                                                    if (zy8Var2 != null) {
                                                        zy8Var2.run();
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
                pic picVar = (pic) obj;
                Boolean bool = (Boolean) obj2;
                p0b p0bVar2 = this.b;
                vi9 vi9Var = p0bVar2.N2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (vi9Var == null) {
                    vi9 vi9Var2 = new vi9(p0bVar2.a, tL_starGiftUnique2.gift_id);
                    p0bVar2.N2 = vi9Var2;
                    vi9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    mza[] mzaVarArr = p0bVar2.W1.N.n;
                    if (i >= mzaVarArr.length) {
                        wi9 wi9Var = new wi9(p0bVar2.getContext(), tL_starGiftUnique2.title, p0bVar2.N2);
                        wi9Var.X1.addAll(hashSet);
                        wi9Var.Z1.O(true);
                        wi9Var.Y1 = bool.booleanValue();
                        wi9Var.V1.set(ol.T2(of6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        wi9Var.W1 = new a82(picVar, (byte) 4);
                        wi9Var.show();
                        break;
                    } else {
                        TL_stars.StarGift starGift = mzaVarArr[i].h;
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
                final vj vjVar2 = (vj) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = vjVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final p0b p0bVar3 = this.b;
                updatestargiftprice2.stargift = p0bVar3.p1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(p0bVar3.a);
                final byte b2 = 1;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() { // from class: lxa
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b22 = 0;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final p0b p0bVar22 = p0bVar3;
                                final Runnable runnable22 = runnable2;
                                if (!z) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            ol.d3(new Runnable() { // from class: uxa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b22;
                                                    Runnable runnable32 = runnable22;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    p0b p0bVar32 = p0bVar22;
                                                    switch (b32) {
                                                        case 0:
                                                            p0bVar32.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            p0bVar32.j().g0(tL_error2, false);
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
                                            ol.d3(new yt6(p0bVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 26));
                                            break;
                                        }
                                    }
                                } else {
                                    yg7.s1(p0bVar22.a).X3((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final vj vjVar22 = vjVar2;
                                    ol.d3(new Runnable() { // from class: txa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b3;
                                            wj wjVar = wj.a;
                                            wj wjVar2 = wj.b;
                                            Runnable runnable32 = runnable22;
                                            vj vjVar32 = vjVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            p0b p0bVar32 = p0bVar22;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = vjVar32.a == wjVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(vjVar32.e(wjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(vjVar32.e(wjVar2).q());
                                                    p0bVar32.W1.setResellPrice(vjVar32);
                                                    zy8 zy8Var = p0bVar32.e3;
                                                    if (zy8Var != null) {
                                                        zy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    p0bVar32.j().Q(R.raw.contact_check, 36, of6.a0(null, null, 2131749972, p0bVar32.n1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = vjVar32.a == wjVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(vjVar32.e(wjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(vjVar32.e(wjVar2).q());
                                                    p0bVar32.W1.setResellPrice(vjVar32);
                                                    zy8 zy8Var2 = p0bVar32.e3;
                                                    if (zy8Var2 != null) {
                                                        zy8Var2.run();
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
                                final p0b p0bVar32 = p0bVar3;
                                final Runnable runnable3 = runnable2;
                                if (!z2) {
                                    if (tL_error != null) {
                                        final byte b4 = 1;
                                        ol.d3(new Runnable() { // from class: uxa
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                p0b p0bVar322 = p0bVar32;
                                                switch (b32) {
                                                    case 0:
                                                        p0bVar322.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        p0bVar322.j().g0(tL_error2, false);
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
                                    yg7.s1(p0bVar32.a).X3((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final vj vjVar3 = vjVar2;
                                    ol.d3(new Runnable() { // from class: txa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            wj wjVar = wj.a;
                                            wj wjVar2 = wj.b;
                                            Runnable runnable32 = runnable3;
                                            vj vjVar32 = vjVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            p0b p0bVar322 = p0bVar32;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = vjVar32.a == wjVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(vjVar32.e(wjVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(vjVar32.e(wjVar2).q());
                                                    p0bVar322.W1.setResellPrice(vjVar32);
                                                    zy8 zy8Var = p0bVar322.e3;
                                                    if (zy8Var != null) {
                                                        zy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    p0bVar322.j().Q(R.raw.contact_check, 36, of6.a0(null, null, 2131749972, p0bVar322.n1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = vjVar32.a == wjVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(vjVar32.e(wjVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(vjVar32.e(wjVar2).q());
                                                    p0bVar322.W1.setResellPrice(vjVar32);
                                                    zy8 zy8Var2 = p0bVar322.e3;
                                                    if (zy8Var2 != null) {
                                                        zy8Var2.run();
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

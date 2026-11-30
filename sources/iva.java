// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iva implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ iva(kxa kxaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = tL_starGiftUnique;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                final nj njVar = (nj) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = njVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final kxa kxaVar = this.b;
                updatestargiftprice.stargift = kxaVar.v1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(kxaVar.a);
                final byte b = 0;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() { // from class: gua
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b2 = 0;
                        switch (b) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final kxa kxaVar2 = kxaVar;
                                final Runnable runnable2 = runnable;
                                if (!z) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            gl.d3(new Runnable() { // from class: pua
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    Runnable runnable3 = runnable2;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    kxa kxaVar3 = kxaVar2;
                                                    switch (b3) {
                                                        case 0:
                                                            kxaVar3.j().g0(tL_error2, false);
                                                            if (runnable3 != null) {
                                                                runnable3.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            kxaVar3.j().g0(tL_error2, false);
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
                                            gl.d3(new fr6(kxaVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 26));
                                            break;
                                        }
                                    }
                                } else {
                                    ce7.s1(kxaVar2.a).Y3((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final nj njVar2 = njVar;
                                    gl.d3(new Runnable() { // from class: oua
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            oj ojVar = oj.a;
                                            oj ojVar2 = oj.b;
                                            Runnable runnable3 = runnable2;
                                            nj njVar3 = njVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            kxa kxaVar3 = kxaVar2;
                                            switch (b4) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = njVar3.a == ojVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(njVar3.e(ojVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(njVar3.e(ojVar2).q());
                                                    kxaVar3.a2.setResellPrice(njVar3);
                                                    wv8 wv8Var = kxaVar3.i3;
                                                    if (wv8Var != null) {
                                                        wv8Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    kxaVar3.j().Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131749972, kxaVar3.t1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = njVar3.a == ojVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(njVar3.e(ojVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(njVar3.e(ojVar2).q());
                                                    kxaVar3.a2.setResellPrice(njVar3);
                                                    wv8 wv8Var2 = kxaVar3.i3;
                                                    if (wv8Var2 != null) {
                                                        wv8Var2.run();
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
                                final kxa kxaVar3 = kxaVar;
                                final Runnable runnable3 = runnable;
                                if (!z2) {
                                    if (tL_error != null) {
                                        final byte b4 = 1;
                                        gl.d3(new Runnable() { // from class: pua
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                kxa kxaVar32 = kxaVar3;
                                                switch (b32) {
                                                    case 0:
                                                        kxaVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        kxaVar32.j().g0(tL_error2, false);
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
                                    ce7.s1(kxaVar3.a).Y3((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final nj njVar3 = njVar;
                                    gl.d3(new Runnable() { // from class: oua
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            oj ojVar = oj.a;
                                            oj ojVar2 = oj.b;
                                            Runnable runnable32 = runnable3;
                                            nj njVar32 = njVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            kxa kxaVar32 = kxaVar3;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = njVar32.a == ojVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(njVar32.e(ojVar2).q());
                                                    kxaVar32.a2.setResellPrice(njVar32);
                                                    wv8 wv8Var = kxaVar32.i3;
                                                    if (wv8Var != null) {
                                                        wv8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    kxaVar32.j().Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131749972, kxaVar32.t1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = njVar32.a == ojVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(njVar32.e(ojVar2).q());
                                                    kxaVar32.a2.setResellPrice(njVar32);
                                                    wv8 wv8Var2 = kxaVar32.i3;
                                                    if (wv8Var2 != null) {
                                                        wv8Var2.run();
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
                gfc gfcVar = (gfc) obj;
                Boolean bool = (Boolean) obj2;
                kxa kxaVar2 = this.b;
                vf9 vf9Var = kxaVar2.R2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (vf9Var == null) {
                    vf9 vf9Var2 = new vf9(kxaVar2.a, tL_starGiftUnique2.gift_id);
                    kxaVar2.R2 = vf9Var2;
                    vf9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    hwa[] hwaVarArr = kxaVar2.a2.N.n;
                    if (i >= hwaVarArr.length) {
                        wf9 wf9Var = new wf9(kxaVar2.getContext(), tL_starGiftUnique2.title, kxaVar2.R2);
                        wf9Var.b2.addAll(hashSet);
                        wf9Var.d2.O(true);
                        wf9Var.c2 = bool.booleanValue();
                        wf9Var.Z1.set(gl.T2(sc6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        wf9Var.a2 = new s62(gfcVar, (byte) 4);
                        wf9Var.show();
                        break;
                    } else {
                        TL_stars.StarGift starGift = hwaVarArr[i].h;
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
                final nj njVar2 = (nj) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = njVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final kxa kxaVar3 = this.b;
                updatestargiftprice2.stargift = kxaVar3.v1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(kxaVar3.a);
                final byte b2 = 1;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() { // from class: gua
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b22 = 0;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final kxa kxaVar22 = kxaVar3;
                                final Runnable runnable22 = runnable2;
                                if (!z) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            gl.d3(new Runnable() { // from class: pua
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b22;
                                                    Runnable runnable32 = runnable22;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    kxa kxaVar32 = kxaVar22;
                                                    switch (b32) {
                                                        case 0:
                                                            kxaVar32.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            kxaVar32.j().g0(tL_error2, false);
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
                                            gl.d3(new fr6(kxaVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 26));
                                            break;
                                        }
                                    }
                                } else {
                                    ce7.s1(kxaVar22.a).Y3((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final nj njVar22 = njVar2;
                                    gl.d3(new Runnable() { // from class: oua
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b3;
                                            oj ojVar = oj.a;
                                            oj ojVar2 = oj.b;
                                            Runnable runnable32 = runnable22;
                                            nj njVar32 = njVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            kxa kxaVar32 = kxaVar22;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = njVar32.a == ojVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(njVar32.e(ojVar2).q());
                                                    kxaVar32.a2.setResellPrice(njVar32);
                                                    wv8 wv8Var = kxaVar32.i3;
                                                    if (wv8Var != null) {
                                                        wv8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    kxaVar32.j().Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131749972, kxaVar32.t1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = njVar32.a == ojVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(njVar32.e(ojVar2).q());
                                                    kxaVar32.a2.setResellPrice(njVar32);
                                                    wv8 wv8Var2 = kxaVar32.i3;
                                                    if (wv8Var2 != null) {
                                                        wv8Var2.run();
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
                                final kxa kxaVar32 = kxaVar3;
                                final Runnable runnable3 = runnable2;
                                if (!z2) {
                                    if (tL_error != null) {
                                        final byte b4 = 1;
                                        gl.d3(new Runnable() { // from class: pua
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                kxa kxaVar322 = kxaVar32;
                                                switch (b32) {
                                                    case 0:
                                                        kxaVar322.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        kxaVar322.j().g0(tL_error2, false);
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
                                    ce7.s1(kxaVar32.a).Y3((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final nj njVar3 = njVar2;
                                    gl.d3(new Runnable() { // from class: oua
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            oj ojVar = oj.a;
                                            oj ojVar2 = oj.b;
                                            Runnable runnable32 = runnable3;
                                            nj njVar32 = njVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            kxa kxaVar322 = kxaVar32;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = njVar32.a == ojVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(njVar32.e(ojVar2).q());
                                                    kxaVar322.a2.setResellPrice(njVar32);
                                                    wv8 wv8Var = kxaVar322.i3;
                                                    if (wv8Var != null) {
                                                        wv8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    kxaVar322.j().Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131749972, kxaVar322.t1())).j();
                                                    break;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = njVar32.a == ojVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(njVar32.e(ojVar2).q());
                                                    kxaVar322.a2.setResellPrice(njVar32);
                                                    wv8 wv8Var2 = kxaVar322.i3;
                                                    if (wv8Var2 != null) {
                                                        wv8Var2.run();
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

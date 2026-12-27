// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bcb implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ bcb(geb gebVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = tL_starGiftUnique;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                final hl hlVar = (hl) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = hlVar.q();
                hfd hfdVar = new hfd();
                final geb gebVar = this.b;
                hfdVar.stargift = gebVar.t1();
                hfdVar.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(gebVar.a);
                final byte b = 1;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(hfdVar, new RequestDelegate() { // from class: yab
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b2 = 0;
                        switch (b) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final geb gebVar2 = gebVar;
                                final Runnable runnable2 = runnable;
                                if (!z) {
                                    if (tL_error != null) {
                                        an.h3(new Runnable() { // from class: ibb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                geb gebVar3 = gebVar2;
                                                switch (b3) {
                                                    case 0:
                                                        gebVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        gebVar3.j().g0(tL_error2, false);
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
                                    kq7.w1(gebVar2.a).f4((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final hl hlVar2 = hlVar;
                                    an.h3(new Runnable() { // from class: hbb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            il ilVar = il.a;
                                            il ilVar2 = il.b;
                                            Runnable runnable3 = runnable2;
                                            hl hlVar3 = hlVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            geb gebVar3 = gebVar2;
                                            switch (b4) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = hlVar3.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(hlVar3.e(ilVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(hlVar3.e(ilVar2).q());
                                                    gebVar3.Z1.setResellPrice(hlVar3);
                                                    ab9 ab9Var = gebVar3.o3;
                                                    if (ab9Var != null) {
                                                        ab9Var.run();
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
                                                    gebVar3.Z1.setResellPrice(hlVar3);
                                                    ab9 ab9Var2 = gebVar3.o3;
                                                    if (ab9Var2 != null) {
                                                        ab9Var2.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    gebVar3.j().Q(R.raw.contact_check, 36, qo6.a0(null, null, 2131749899, gebVar3.r1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final geb gebVar3 = gebVar;
                                final Runnable runnable3 = runnable;
                                if (!z2) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            an.h3(new Runnable() { // from class: ibb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    geb gebVar32 = gebVar3;
                                                    switch (b32) {
                                                        case 0:
                                                            gebVar32.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            gebVar32.j().g0(tL_error2, false);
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
                                            an.h3(new nya(gebVar3, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 2));
                                            break;
                                        }
                                    }
                                } else {
                                    kq7.w1(gebVar3.a).f4((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final hl hlVar3 = hlVar;
                                    an.h3(new Runnable() { // from class: hbb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            il ilVar = il.a;
                                            il ilVar2 = il.b;
                                            Runnable runnable32 = runnable3;
                                            hl hlVar32 = hlVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            geb gebVar32 = gebVar3;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = hlVar32.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(hlVar32.e(ilVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(hlVar32.e(ilVar2).q());
                                                    gebVar32.Z1.setResellPrice(hlVar32);
                                                    ab9 ab9Var = gebVar32.o3;
                                                    if (ab9Var != null) {
                                                        ab9Var.run();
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
                                                    gebVar32.Z1.setResellPrice(hlVar32);
                                                    ab9 ab9Var2 = gebVar32.o3;
                                                    if (ab9Var2 != null) {
                                                        ab9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    gebVar32.j().Q(R.raw.contact_check, 36, qo6.a0(null, null, 2131749899, gebVar32.r1())).j();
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
                qhe qheVar = (qhe) obj;
                Boolean bool = (Boolean) obj2;
                geb gebVar2 = this.b;
                su9 su9Var = gebVar2.X2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (su9Var == null) {
                    su9 su9Var2 = new su9(gebVar2.a, tL_starGiftUnique2.gift_id);
                    gebVar2.X2 = su9Var2;
                    su9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    ddb[] ddbVarArr = gebVar2.Z1.Q.n;
                    if (i >= ddbVarArr.length) {
                        tu9 tu9Var = new tu9(gebVar2.getContext(), tL_starGiftUnique2.title, gebVar2.X2);
                        tu9Var.e2.addAll(hashSet);
                        tu9Var.g2.O(true);
                        tu9Var.f2 = bool.booleanValue();
                        tu9Var.Y1.set(an.X2(qo6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        tu9Var.c2 = new z92(qheVar, (byte) 4);
                        tu9Var.d2 = new ar1(gebVar2, qheVar, (byte) 2);
                        tu9Var.a2 = new uab(gebVar2, (byte) 1);
                        tu9Var.b2 = new mab(gebVar2, (byte) 5);
                        tu9Var.show();
                        break;
                    } else {
                        TL_stars.StarGift starGift = ddbVarArr[i].r;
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
                hfd hfdVar2 = new hfd();
                final geb gebVar3 = this.b;
                hfdVar2.stargift = gebVar3.t1();
                hfdVar2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(gebVar3.a);
                final byte b2 = 0;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(hfdVar2, new RequestDelegate() { // from class: yab
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b22 = 0;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final geb gebVar22 = gebVar3;
                                final Runnable runnable22 = runnable2;
                                if (!z) {
                                    if (tL_error != null) {
                                        an.h3(new Runnable() { // from class: ibb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                geb gebVar32 = gebVar22;
                                                switch (b32) {
                                                    case 0:
                                                        gebVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        gebVar32.j().g0(tL_error2, false);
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
                                    kq7.w1(gebVar22.a).f4((TLRPC.Updates) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final hl hlVar22 = hlVar2;
                                    an.h3(new Runnable() { // from class: hbb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b3;
                                            il ilVar = il.a;
                                            il ilVar2 = il.b;
                                            Runnable runnable32 = runnable22;
                                            hl hlVar32 = hlVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            geb gebVar32 = gebVar22;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = hlVar32.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(hlVar32.e(ilVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(hlVar32.e(ilVar2).q());
                                                    gebVar32.Z1.setResellPrice(hlVar32);
                                                    ab9 ab9Var = gebVar32.o3;
                                                    if (ab9Var != null) {
                                                        ab9Var.run();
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
                                                    gebVar32.Z1.setResellPrice(hlVar32);
                                                    ab9 ab9Var2 = gebVar32.o3;
                                                    if (ab9Var2 != null) {
                                                        ab9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    gebVar32.j().Q(R.raw.contact_check, 36, qo6.a0(null, null, 2131749899, gebVar32.r1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final geb gebVar32 = gebVar3;
                                final Runnable runnable3 = runnable2;
                                if (!z2) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            an.h3(new Runnable() { // from class: ibb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    geb gebVar322 = gebVar32;
                                                    switch (b32) {
                                                        case 0:
                                                            gebVar322.j().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            gebVar322.j().g0(tL_error2, false);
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
                                            an.h3(new nya(gebVar32, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 2));
                                            break;
                                        }
                                    }
                                } else {
                                    kq7.w1(gebVar32.a).f4((TLRPC.Updates) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final hl hlVar3 = hlVar2;
                                    an.h3(new Runnable() { // from class: hbb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            il ilVar = il.a;
                                            il ilVar2 = il.b;
                                            Runnable runnable32 = runnable3;
                                            hl hlVar32 = hlVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            geb gebVar322 = gebVar32;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = hlVar32.a == ilVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(hlVar32.e(ilVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(hlVar32.e(ilVar2).q());
                                                    gebVar322.Z1.setResellPrice(hlVar32);
                                                    ab9 ab9Var = gebVar322.o3;
                                                    if (ab9Var != null) {
                                                        ab9Var.run();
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
                                                    gebVar322.Z1.setResellPrice(hlVar32);
                                                    ab9 ab9Var2 = gebVar322.o3;
                                                    if (ab9Var2 != null) {
                                                        ab9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    gebVar322.j().Q(R.raw.contact_check, 36, qo6.a0(null, null, 2131749899, gebVar322.r1())).j();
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

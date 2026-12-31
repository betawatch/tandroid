// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b30 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ b30(e40 e40Var, boolean z, z77 z77Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = e40Var;
        this.b = z;
        this.f = z77Var;
        this.c = z2;
        this.g = runnable;
        this.d = j;
        this.h = document;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                final e40 e40Var = (e40) callback;
                z77 z77Var = (z77) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (jxbVar != null) {
                    if (!nf4.r(jxbVar.text)) {
                        pm.h3(new c30(e40Var, jxbVar, (byte) 1));
                    } else if (!this.b && z77Var.j1() >= 0) {
                        if (z77.E0(z77Var.k) < 0) {
                            final int j1 = z77Var.j1();
                            u2e u2eVar = new u2e();
                            u2eVar.channel = gg7.w1(e40Var.a).j1(-z77.E0(z77Var.k));
                            u2eVar.id.add(gg7.l1(j1));
                            final byte b2 = 1;
                            ConnectionsManager.getInstance(e40Var.a).sendRequest(u2eVar, new RequestDelegate() { // from class: d30
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar2) {
                                    byte b3 = b2;
                                    fac facVar = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = j1;
                                    final e40 e40Var2 = e40Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b3) {
                                        case 0:
                                            if (!(tLObject2 instanceof pnd)) {
                                                if (jxbVar2 != null) {
                                                    pm.h3(new c30(e40Var2, jxbVar2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                pnd pndVar = (pnd) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < pndVar.messages.size()) {
                                                        if (pndVar.messages.get(i2).id == i) {
                                                            facVar = pndVar.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (facVar == null) {
                                                    pm.h3(new Runnable() { // from class: f30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            e40 e40Var3 = e40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    e40Var2.H0(new z77(e40Var2.a, facVar, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof pnd)) {
                                                if (jxbVar2 != null) {
                                                    pm.h3(new c30(e40Var2, jxbVar2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                pnd pndVar2 = (pnd) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < pndVar2.messages.size()) {
                                                        if (pndVar2.messages.get(i3).id == i) {
                                                            facVar = pndVar2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (facVar == null) {
                                                    pm.h3(new Runnable() { // from class: f30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            e40 e40Var3 = e40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    e40Var2.H0(new z77(e40Var2.a, facVar, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            final int j12 = z77Var.j1();
                            zae zaeVar = new zae();
                            zaeVar.id.add(gg7.l1(j12));
                            final byte b3 = 0;
                            ConnectionsManager.getInstance(e40Var.a).sendRequest(zaeVar, new RequestDelegate() { // from class: d30
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, jxb jxbVar2) {
                                    byte b32 = b3;
                                    fac facVar = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = j12;
                                    final e40 e40Var2 = e40Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b32) {
                                        case 0:
                                            if (!(tLObject2 instanceof pnd)) {
                                                if (jxbVar2 != null) {
                                                    pm.h3(new c30(e40Var2, jxbVar2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                pnd pndVar = (pnd) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < pndVar.messages.size()) {
                                                        if (pndVar.messages.get(i2).id == i) {
                                                            facVar = pndVar.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (facVar == null) {
                                                    pm.h3(new Runnable() { // from class: f30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            e40 e40Var3 = e40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    e40Var2.H0(new z77(e40Var2.a, facVar, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof pnd)) {
                                                if (jxbVar2 != null) {
                                                    pm.h3(new c30(e40Var2, jxbVar2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                pnd pndVar2 = (pnd) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < pndVar2.messages.size()) {
                                                        if (pndVar2.messages.get(i3).id == i) {
                                                            facVar = pndVar2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (facVar == null) {
                                                    pm.h3(new Runnable() { // from class: f30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            e40 e40Var3 = e40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    e40Var2.H0(new z77(e40Var2.a, facVar, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        pm.h3(new c30(e40Var, jxbVar, (byte) 0));
                        break;
                    }
                }
                pm.h3(new ef2(e40Var, this.d, z, document, runnable));
                break;
            default:
                final uo8 uo8Var = (uo8) callback;
                final gg7 gg7Var = (gg7) obj3;
                final h3e h3eVar = (h3e) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                pm.h3(new Runnable() { // from class: to8
                    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x00de  */
                    /* JADX WARN: Removed duplicated region for block: B:48:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        int i;
                        uo8 uo8Var2 = uo8.this;
                        int i2 = uo8Var2.b;
                        pgf pgfVar = uo8Var2.c;
                        uo8Var2.O = -1;
                        boolean z4 = false;
                        uo8Var2.w = false;
                        uo8Var2.L.setLoading(false);
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof pnd;
                        long j2 = j;
                        if (!z5) {
                            jxb jxbVar2 = jxbVar;
                            if (jxbVar2 == null || !jxbVar2.text.startsWith("FLOOD_WAIT_") || !jxbVar2.text.contains("_OR_STARS_")) {
                                if (jxbVar2 != null) {
                                    if ("PREMIUM_ACCOUNT_REQUIRED".equalsIgnoreCase(jxbVar2.text)) {
                                        uo8Var2.d();
                                        pgfVar.j3.O(true);
                                        return;
                                    } else {
                                        if ("BALANCE_TOO_LOW".equalsIgnoreCase(jxbVar2.text)) {
                                            uo8Var2.d();
                                            pgfVar.j3.O(true);
                                            l0b.v(i2, false).n(new uu(uo8Var2, j2, (byte) 28), true, true);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            Matcher matcher = Pattern.compile("FLOOD_WAIT_(\\d+)_OR_STARS_(\\d+)").matcher(jxbVar2.text);
                            if (matcher == null || !matcher.matches()) {
                                return;
                            }
                            int parseInt = Integer.parseInt(matcher.group(1));
                            int parseInt2 = Integer.parseInt(matcher.group(2));
                            mtc mtcVar = uo8Var2.d;
                            if (mtcVar != null) {
                                mtcVar.flags |= 2;
                                mtcVar.wait_till = connectionsManager.getCurrentTime() + parseInt;
                                uo8Var2.d.stars_amount = parseInt2;
                            }
                            uo8Var2.d();
                            pgfVar.j3.O(true);
                            return;
                        }
                        pnd pndVar = (pnd) tLObject2;
                        ArrayList<s8d> arrayList = pndVar.users;
                        gg7 gg7Var2 = gg7Var;
                        gg7Var2.o4(arrayList, false);
                        gg7Var2.h4(pndVar.chats, false);
                        mtc mtcVar2 = pndVar.search_flood;
                        if (mtcVar2 != null) {
                            uo8Var2.d = mtcVar2;
                        }
                        boolean z6 = z2;
                        ArrayList arrayList2 = z6 ? uo8Var2.e : uo8Var2.n;
                        boolean isEmpty = arrayList2.isEmpty();
                        ArrayList<fac> arrayList3 = pndVar.messages;
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            fac facVar = arrayList3.get(i3);
                            i3++;
                            z77 z77Var2 = new z77(i2, facVar, z4, z4);
                            if (!z6) {
                                z77Var2.a6(h3eVar.query, true);
                            }
                            arrayList2.add(z77Var2);
                            z4 = false;
                        }
                        if (!z6) {
                            if (!(pndVar instanceof tnd)) {
                                if (pndVar instanceof rnd) {
                                    i = 0;
                                    uo8Var2.r = 0;
                                    uo8Var2.s = true;
                                } else {
                                    i = 0;
                                    if (pndVar instanceof qnd) {
                                        uo8Var2.r = 0;
                                        uo8Var2.s = true;
                                    }
                                }
                                uo8Var2.d();
                                if (isEmpty) {
                                    pgfVar.B0(i);
                                }
                                pgfVar.j3.O(true);
                                if (!arrayList2.isEmpty() && (!z6 ? !uo8Var2.s : !uo8Var2.h)) {
                                    pm.h3(new pv6(uo8Var2, z6, arrayList2, (byte) 15));
                                }
                                if (z3 || j2 <= 0 || z6) {
                                    return;
                                }
                                c50.w(rf6.H(',', "SearchPaidStars", (int) j2), j41.b0(uo8Var2.a), R.raw.stars_topup, 36);
                                return;
                            }
                            uo8Var2.r = pndVar.next_rate;
                            uo8Var2.s = (pndVar.flags & 1) == 0;
                            i = 0;
                            uo8Var2.d();
                            if (isEmpty) {
                            }
                            pgfVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                                pm.h3(new pv6(uo8Var2, z6, arrayList2, (byte) 15));
                            }
                            if (z3) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (pndVar instanceof tnd) {
                            uo8Var2.f = pndVar.next_rate;
                            uo8Var2.h = (pndVar.flags & 1) == 0;
                            i = 0;
                            uo8Var2.d();
                            if (isEmpty) {
                            }
                            pgfVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (pndVar instanceof rnd) {
                                i = 0;
                                uo8Var2.f = 0;
                                uo8Var2.h = true;
                            } else {
                                i = 0;
                                if (pndVar instanceof qnd) {
                                    uo8Var2.f = 0;
                                    uo8Var2.h = true;
                                }
                            }
                            uo8Var2.d();
                            if (isEmpty) {
                            }
                            pgfVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                            }
                            if (z3) {
                            }
                        }
                    }
                });
                break;
        }
    }

    public /* synthetic */ b30(uo8 uo8Var, gg7 gg7Var, boolean z, h3e h3eVar, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = uo8Var;
        this.f = gg7Var;
        this.b = z;
        this.g = h3eVar;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}

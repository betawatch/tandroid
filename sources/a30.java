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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a30 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ a30(d40 d40Var, boolean z, n57 n57Var, boolean z2, Runnable runnable, long j, dsb dsbVar) {
        this.e = d40Var;
        this.b = z;
        this.f = n57Var;
        this.c = z2;
        this.g = runnable;
        this.d = j;
        this.h = dsbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                final d40 d40Var = (d40) callback;
                n57 n57Var = (n57) obj3;
                final Runnable runnable = (Runnable) obj2;
                dsb dsbVar = (dsb) obj;
                final boolean z = this.c;
                if (bvbVar != null) {
                    if (!ud4.r(bvbVar.text)) {
                        pm.h3(new b30(d40Var, bvbVar, (byte) 1));
                    } else if (!this.b && n57Var.j1() >= 0) {
                        if (n57.E0(n57Var.k) < 0) {
                            final int j1 = n57Var.j1();
                            z2e z2eVar = new z2e();
                            z2eVar.channel = rd7.w1(d40Var.a).j1(-n57.E0(n57Var.k));
                            z2eVar.id.add(rd7.l1(j1));
                            final byte b2 = 1;
                            ConnectionsManager.getInstance(d40Var.a).sendRequest(z2eVar, new RequestDelegate() { // from class: c30
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar2) {
                                    byte b3 = b2;
                                    a9c a9cVar = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = j1;
                                    final d40 d40Var2 = d40Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b3) {
                                        case 0:
                                            if (!(tLObject2 instanceof und)) {
                                                if (bvbVar2 != null) {
                                                    pm.h3(new b30(d40Var2, bvbVar2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                und undVar = (und) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < undVar.messages.size()) {
                                                        if (undVar.messages.get(i2).id == i) {
                                                            a9cVar = undVar.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (a9cVar == null) {
                                                    pm.h3(new Runnable() { // from class: e30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            d40 d40Var3 = d40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new d41((FrameLayout) d40Var3.b, d40Var3.K0).t(md6.a0(null, null, 2131743229, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new d41((FrameLayout) d40Var3.b, d40Var3.K0).t(md6.a0(null, null, 2131743229, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    d40Var2.H0(new n57(d40Var2.a, a9cVar, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof und)) {
                                                if (bvbVar2 != null) {
                                                    pm.h3(new b30(d40Var2, bvbVar2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                und undVar2 = (und) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < undVar2.messages.size()) {
                                                        if (undVar2.messages.get(i3).id == i) {
                                                            a9cVar = undVar2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (a9cVar == null) {
                                                    pm.h3(new Runnable() { // from class: e30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            d40 d40Var3 = d40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new d41((FrameLayout) d40Var3.b, d40Var3.K0).t(md6.a0(null, null, 2131743229, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new d41((FrameLayout) d40Var3.b, d40Var3.K0).t(md6.a0(null, null, 2131743229, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    d40Var2.H0(new n57(d40Var2.a, a9cVar, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            final int j12 = n57Var.j1();
                            ebe ebeVar = new ebe();
                            ebeVar.id.add(rd7.l1(j12));
                            final byte b3 = 0;
                            ConnectionsManager.getInstance(d40Var.a).sendRequest(ebeVar, new RequestDelegate() { // from class: c30
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, bvb bvbVar2) {
                                    byte b32 = b3;
                                    a9c a9cVar = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = j12;
                                    final d40 d40Var2 = d40Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b32) {
                                        case 0:
                                            if (!(tLObject2 instanceof und)) {
                                                if (bvbVar2 != null) {
                                                    pm.h3(new b30(d40Var2, bvbVar2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                und undVar = (und) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < undVar.messages.size()) {
                                                        if (undVar.messages.get(i2).id == i) {
                                                            a9cVar = undVar.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (a9cVar == null) {
                                                    pm.h3(new Runnable() { // from class: e30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            d40 d40Var3 = d40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new d41((FrameLayout) d40Var3.b, d40Var3.K0).t(md6.a0(null, null, 2131743229, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new d41((FrameLayout) d40Var3.b, d40Var3.K0).t(md6.a0(null, null, 2131743229, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    d40Var2.H0(new n57(d40Var2.a, a9cVar, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof und)) {
                                                if (bvbVar2 != null) {
                                                    pm.h3(new b30(d40Var2, bvbVar2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                und undVar2 = (und) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < undVar2.messages.size()) {
                                                        if (undVar2.messages.get(i3).id == i) {
                                                            a9cVar = undVar2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (a9cVar == null) {
                                                    pm.h3(new Runnable() { // from class: e30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            d40 d40Var3 = d40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new d41((FrameLayout) d40Var3.b, d40Var3.K0).t(md6.a0(null, null, 2131743229, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new d41((FrameLayout) d40Var3.b, d40Var3.K0).t(md6.a0(null, null, 2131743229, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    d40Var2.H0(new n57(d40Var2.a, a9cVar, false, true), z2, runnable2, true);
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
                        pm.h3(new b30(d40Var, bvbVar, (byte) 0));
                        break;
                    }
                }
                pm.h3(new je2(d40Var, this.d, z, dsbVar, runnable));
                break;
            default:
                final ul8 ul8Var = (ul8) callback;
                final rd7 rd7Var = (rd7) obj3;
                final m3e m3eVar = (m3e) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                pm.h3(new Runnable() { // from class: tl8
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
                        ul8 ul8Var2 = ul8.this;
                        int i2 = ul8Var2.b;
                        ogf ogfVar = ul8Var2.c;
                        ul8Var2.O = -1;
                        boolean z4 = false;
                        ul8Var2.w = false;
                        ul8Var2.L.setLoading(false);
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof und;
                        long j2 = j;
                        if (!z5) {
                            bvb bvbVar2 = bvbVar;
                            if (bvbVar2 == null || !bvbVar2.text.startsWith("FLOOD_WAIT_") || !bvbVar2.text.contains("_OR_STARS_")) {
                                if (bvbVar2 != null) {
                                    if ("PREMIUM_ACCOUNT_REQUIRED".equalsIgnoreCase(bvbVar2.text)) {
                                        ul8Var2.d();
                                        ogfVar.j3.O(true);
                                        return;
                                    } else {
                                        if ("BALANCE_TOO_LOW".equalsIgnoreCase(bvbVar2.text)) {
                                            ul8Var2.d();
                                            ogfVar.j3.O(true);
                                            nva.v(i2, false).n(new uu(ul8Var2, j2, (byte) 28), true, true);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            Matcher matcher = Pattern.compile("FLOOD_WAIT_(\\d+)_OR_STARS_(\\d+)").matcher(bvbVar2.text);
                            if (matcher == null || !matcher.matches()) {
                                return;
                            }
                            int parseInt = Integer.parseInt(matcher.group(1));
                            int parseInt2 = Integer.parseInt(matcher.group(2));
                            etc etcVar = ul8Var2.d;
                            if (etcVar != null) {
                                etcVar.flags |= 2;
                                etcVar.wait_till = connectionsManager.getCurrentTime() + parseInt;
                                ul8Var2.d.stars_amount = parseInt2;
                            }
                            ul8Var2.d();
                            ogfVar.j3.O(true);
                            return;
                        }
                        und undVar = (und) tLObject2;
                        ArrayList<w8d> arrayList = undVar.users;
                        rd7 rd7Var2 = rd7Var;
                        rd7Var2.o4(arrayList, false);
                        rd7Var2.h4(undVar.chats, false);
                        etc etcVar2 = undVar.search_flood;
                        if (etcVar2 != null) {
                            ul8Var2.d = etcVar2;
                        }
                        boolean z6 = z2;
                        ArrayList arrayList2 = z6 ? ul8Var2.e : ul8Var2.n;
                        boolean isEmpty = arrayList2.isEmpty();
                        ArrayList<a9c> arrayList3 = undVar.messages;
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            a9c a9cVar = arrayList3.get(i3);
                            i3++;
                            n57 n57Var2 = new n57(i2, a9cVar, z4, z4);
                            if (!z6) {
                                n57Var2.a6(m3eVar.query, true);
                            }
                            arrayList2.add(n57Var2);
                            z4 = false;
                        }
                        if (!z6) {
                            if (!(undVar instanceof ynd)) {
                                if (undVar instanceof wnd) {
                                    i = 0;
                                    ul8Var2.r = 0;
                                    ul8Var2.s = true;
                                } else {
                                    i = 0;
                                    if (undVar instanceof vnd) {
                                        ul8Var2.r = 0;
                                        ul8Var2.s = true;
                                    }
                                }
                                ul8Var2.d();
                                if (isEmpty) {
                                    ogfVar.B0(i);
                                }
                                ogfVar.j3.O(true);
                                if (!arrayList2.isEmpty() && (!z6 ? !ul8Var2.s : !ul8Var2.h)) {
                                    pm.h3(new pq6(ul8Var2, z6, arrayList2, (byte) 15));
                                }
                                if (z3 || j2 <= 0 || z6) {
                                    return;
                                }
                                b50.w(md6.H(',', "SearchPaidStars", (int) j2), d41.b0(ul8Var2.a), R.raw.stars_topup, 36);
                                return;
                            }
                            ul8Var2.r = undVar.next_rate;
                            ul8Var2.s = (undVar.flags & 1) == 0;
                            i = 0;
                            ul8Var2.d();
                            if (isEmpty) {
                            }
                            ogfVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                                pm.h3(new pq6(ul8Var2, z6, arrayList2, (byte) 15));
                            }
                            if (z3) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (undVar instanceof ynd) {
                            ul8Var2.f = undVar.next_rate;
                            ul8Var2.h = (undVar.flags & 1) == 0;
                            i = 0;
                            ul8Var2.d();
                            if (isEmpty) {
                            }
                            ogfVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (undVar instanceof wnd) {
                                i = 0;
                                ul8Var2.f = 0;
                                ul8Var2.h = true;
                            } else {
                                i = 0;
                                if (undVar instanceof vnd) {
                                    ul8Var2.f = 0;
                                    ul8Var2.h = true;
                                }
                            }
                            ul8Var2.d();
                            if (isEmpty) {
                            }
                            ogfVar.j3.O(true);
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

    public /* synthetic */ a30(ul8 ul8Var, rd7 rd7Var, boolean z, m3e m3eVar, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = ul8Var;
        this.f = rd7Var;
        this.b = z;
        this.g = m3eVar;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}

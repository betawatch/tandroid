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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g30 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ g30(j40 j40Var, boolean z, xa7 xa7Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = j40Var;
        this.b = z;
        this.f = xa7Var;
        this.c = z2;
        this.g = runnable;
        this.d = j;
        this.h = document;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                final j40 j40Var = (j40) callback;
                xa7 xa7Var = (xa7) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (!qh4.r(tL_error.text)) {
                        nm.h3(new h30(j40Var, tL_error, (byte) 1));
                    } else if (!this.b && xa7Var.j1() >= 0) {
                        if (xa7.E0(xa7Var.k) < 0) {
                            final int j1 = xa7Var.j1();
                            xqd xqdVar = new xqd();
                            xqdVar.channel = gj7.w1(j40Var.a).j1(-xa7.E0(xa7Var.k));
                            xqdVar.id.add(gj7.l1(j1));
                            final byte b2 = 1;
                            ConnectionsManager.getInstance(j40Var.a).sendRequest(xqdVar, new RequestDelegate() { // from class: i30
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b3 = b2;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = j1;
                                    final j40 j40Var2 = j40Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b3) {
                                        case 0:
                                            if (!(tLObject2 instanceof pcd)) {
                                                if (tL_error2 != null) {
                                                    nm.h3(new h30(j40Var2, tL_error2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                pcd pcdVar = (pcd) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < pcdVar.messages.size()) {
                                                        if (pcdVar.messages.get(i2).id == i) {
                                                            message = pcdVar.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    nm.h3(new Runnable() { // from class: k30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            j40 j40Var3 = j40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    j40Var2.H0(new xa7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof pcd)) {
                                                if (tL_error2 != null) {
                                                    nm.h3(new h30(j40Var2, tL_error2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                pcd pcdVar2 = (pcd) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < pcdVar2.messages.size()) {
                                                        if (pcdVar2.messages.get(i3).id == i) {
                                                            message = pcdVar2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    nm.h3(new Runnable() { // from class: k30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            j40 j40Var3 = j40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    j40Var2.H0(new xa7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            final int j12 = xa7Var.j1();
                            bzd bzdVar = new bzd();
                            bzdVar.id.add(gj7.l1(j12));
                            final byte b3 = 0;
                            ConnectionsManager.getInstance(j40Var.a).sendRequest(bzdVar, new RequestDelegate() { // from class: i30
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b32 = b3;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = j12;
                                    final j40 j40Var2 = j40Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b32) {
                                        case 0:
                                            if (!(tLObject2 instanceof pcd)) {
                                                if (tL_error2 != null) {
                                                    nm.h3(new h30(j40Var2, tL_error2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                pcd pcdVar = (pcd) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < pcdVar.messages.size()) {
                                                        if (pcdVar.messages.get(i2).id == i) {
                                                            message = pcdVar.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    nm.h3(new Runnable() { // from class: k30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            j40 j40Var3 = j40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    j40Var2.H0(new xa7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof pcd)) {
                                                if (tL_error2 != null) {
                                                    nm.h3(new h30(j40Var2, tL_error2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                pcd pcdVar2 = (pcd) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < pcdVar2.messages.size()) {
                                                        if (pcdVar2.messages.get(i3).id == i) {
                                                            message = pcdVar2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    nm.h3(new Runnable() { // from class: k30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            j40 j40Var3 = j40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    j40Var2.H0(new xa7(j40Var2.a, message, false, true), z2, runnable2, true);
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
                        nm.h3(new h30(j40Var, tL_error, (byte) 0));
                        break;
                    }
                }
                nm.h3(new kg2(j40Var, this.d, z, document, runnable));
                break;
            default:
                final zr8 zr8Var = (zr8) callback;
                final gj7 gj7Var = (gj7) obj3;
                final krd krdVar = (krd) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                nm.h3(new Runnable() { // from class: yr8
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
                        zr8 zr8Var2 = zr8.this;
                        int i2 = zr8Var2.b;
                        t4f t4fVar = zr8Var2.c;
                        zr8Var2.O = -1;
                        boolean z4 = false;
                        zr8Var2.w = false;
                        zr8Var2.L.setLoading(false);
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof pcd;
                        long j2 = j;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 == null || !tL_error2.text.startsWith("FLOOD_WAIT_") || !tL_error2.text.contains("_OR_STARS_")) {
                                if (tL_error2 != null) {
                                    if ("PREMIUM_ACCOUNT_REQUIRED".equalsIgnoreCase(tL_error2.text)) {
                                        zr8Var2.d();
                                        t4fVar.j3.O(true);
                                        return;
                                    } else {
                                        if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error2.text)) {
                                            zr8Var2.d();
                                            t4fVar.j3.O(true);
                                            o5b.v(i2, false).n(new tu(zr8Var2, j2, (byte) 27), true, true);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            Matcher matcher = Pattern.compile("FLOOD_WAIT_(\\d+)_OR_STARS_(\\d+)").matcher(tL_error2.text);
                            if (matcher == null || !matcher.matches()) {
                                return;
                            }
                            int parseInt = Integer.parseInt(matcher.group(1));
                            int parseInt2 = Integer.parseInt(matcher.group(2));
                            lmc lmcVar = zr8Var2.d;
                            if (lmcVar != null) {
                                lmcVar.flags |= 2;
                                lmcVar.wait_till = connectionsManager.getCurrentTime() + parseInt;
                                zr8Var2.d.stars_amount = parseInt2;
                            }
                            zr8Var2.d();
                            t4fVar.j3.O(true);
                            return;
                        }
                        pcd pcdVar = (pcd) tLObject2;
                        ArrayList<qzc> arrayList = pcdVar.users;
                        gj7 gj7Var2 = gj7Var;
                        gj7Var2.q4(arrayList, false);
                        gj7Var2.j4(pcdVar.chats, false);
                        lmc lmcVar2 = pcdVar.search_flood;
                        if (lmcVar2 != null) {
                            zr8Var2.d = lmcVar2;
                        }
                        boolean z6 = z2;
                        ArrayList arrayList2 = z6 ? zr8Var2.e : zr8Var2.n;
                        boolean isEmpty = arrayList2.isEmpty();
                        ArrayList<TLRPC.Message> arrayList3 = pcdVar.messages;
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList3.get(i3);
                            i3++;
                            xa7 xa7Var2 = new xa7(i2, message, z4, z4);
                            if (!z6) {
                                xa7Var2.Z5(krdVar.query, true);
                            }
                            arrayList2.add(xa7Var2);
                            z4 = false;
                        }
                        if (!z6) {
                            if (!(pcdVar instanceof tcd)) {
                                if (pcdVar instanceof rcd) {
                                    i = 0;
                                    zr8Var2.r = 0;
                                    zr8Var2.s = true;
                                } else {
                                    i = 0;
                                    if (pcdVar instanceof qcd) {
                                        zr8Var2.r = 0;
                                        zr8Var2.s = true;
                                    }
                                }
                                zr8Var2.d();
                                if (isEmpty) {
                                    t4fVar.B0(i);
                                }
                                t4fVar.j3.O(true);
                                if (!arrayList2.isEmpty() && (!z6 ? !zr8Var2.s : !zr8Var2.h)) {
                                    nm.h3(new dy6(zr8Var2, z6, arrayList2, (byte) 15));
                                }
                                if (z3 || j2 <= 0 || z6) {
                                    return;
                                }
                                h50.w(ki6.H(',', "SearchPaidStars", (int) j2), u41.b0(zr8Var2.a), R.raw.stars_topup, 36);
                                return;
                            }
                            zr8Var2.r = pcdVar.next_rate;
                            zr8Var2.s = (pcdVar.flags & 1) == 0;
                            i = 0;
                            zr8Var2.d();
                            if (isEmpty) {
                            }
                            t4fVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                                nm.h3(new dy6(zr8Var2, z6, arrayList2, (byte) 15));
                            }
                            if (z3) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (pcdVar instanceof tcd) {
                            zr8Var2.f = pcdVar.next_rate;
                            zr8Var2.h = (pcdVar.flags & 1) == 0;
                            i = 0;
                            zr8Var2.d();
                            if (isEmpty) {
                            }
                            t4fVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (pcdVar instanceof rcd) {
                                i = 0;
                                zr8Var2.f = 0;
                                zr8Var2.h = true;
                            } else {
                                i = 0;
                                if (pcdVar instanceof qcd) {
                                    zr8Var2.f = 0;
                                    zr8Var2.h = true;
                                }
                            }
                            zr8Var2.d();
                            if (isEmpty) {
                            }
                            t4fVar.j3.O(true);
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

    public /* synthetic */ g30(zr8 zr8Var, gj7 gj7Var, boolean z, krd krdVar, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = zr8Var;
        this.f = gj7Var;
        this.b = z;
        this.g = krdVar;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}

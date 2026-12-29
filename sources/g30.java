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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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

    public /* synthetic */ g30(j40 j40Var, boolean z, dc7 dc7Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = j40Var;
        this.b = z;
        this.f = dc7Var;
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
                dc7 dc7Var = (dc7) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (!rh4.r(tL_error.text)) {
                        nm.h3(new h30(j40Var, tL_error, (byte) 1));
                    } else if (!this.b && dc7Var.j1() >= 0) {
                        if (dc7.E0(dc7Var.k) < 0) {
                            final int j1 = dc7Var.j1();
                            std stdVar = new std();
                            stdVar.channel = mk7.w1(j40Var.a).j1(-dc7.E0(dc7Var.k));
                            stdVar.id.add(mk7.l1(j1));
                            final byte b2 = 1;
                            ConnectionsManager.getInstance(j40Var.a).sendRequest(stdVar, new RequestDelegate() { // from class: i30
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
                                            if (!(tLObject2 instanceof ifd)) {
                                                if (tL_error2 != null) {
                                                    nm.h3(new h30(j40Var2, tL_error2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                ifd ifdVar = (ifd) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < ifdVar.messages.size()) {
                                                        if (ifdVar.messages.get(i2).id == i) {
                                                            message = ifdVar.messages.get(i2);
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
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    j40Var2.H0(new dc7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof ifd)) {
                                                if (tL_error2 != null) {
                                                    nm.h3(new h30(j40Var2, tL_error2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                ifd ifdVar2 = (ifd) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < ifdVar2.messages.size()) {
                                                        if (ifdVar2.messages.get(i3).id == i) {
                                                            message = ifdVar2.messages.get(i3);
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
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    j40Var2.H0(new dc7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            final int j12 = dc7Var.j1();
                            y1e y1eVar = new y1e();
                            y1eVar.id.add(mk7.l1(j12));
                            final byte b3 = 0;
                            ConnectionsManager.getInstance(j40Var.a).sendRequest(y1eVar, new RequestDelegate() { // from class: i30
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
                                            if (!(tLObject2 instanceof ifd)) {
                                                if (tL_error2 != null) {
                                                    nm.h3(new h30(j40Var2, tL_error2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                ifd ifdVar = (ifd) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < ifdVar.messages.size()) {
                                                        if (ifdVar.messages.get(i2).id == i) {
                                                            message = ifdVar.messages.get(i2);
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
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    j40Var2.H0(new dc7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof ifd)) {
                                                if (tL_error2 != null) {
                                                    nm.h3(new h30(j40Var2, tL_error2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                ifd ifdVar2 = (ifd) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < ifdVar2.messages.size()) {
                                                        if (ifdVar2.messages.get(i3).id == i) {
                                                            message = ifdVar2.messages.get(i3);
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
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    j40Var2.H0(new dc7(j40Var2.a, message, false, true), z2, runnable2, true);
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
                nm.h3(new lg2(j40Var, this.d, z, document, runnable));
                break;
            default:
                final rt8 rt8Var = (rt8) callback;
                final mk7 mk7Var = (mk7) obj3;
                final fud fudVar = (fud) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                nm.h3(new Runnable() { // from class: qt8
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
                        rt8 rt8Var2 = rt8.this;
                        int i2 = rt8Var2.b;
                        l8f l8fVar = rt8Var2.c;
                        rt8Var2.O = -1;
                        boolean z4 = false;
                        rt8Var2.w = false;
                        rt8Var2.L.setLoading(false);
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof ifd;
                        long j2 = j;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 == null || !tL_error2.text.startsWith("FLOOD_WAIT_") || !tL_error2.text.contains("_OR_STARS_")) {
                                if (tL_error2 != null) {
                                    if ("PREMIUM_ACCOUNT_REQUIRED".equalsIgnoreCase(tL_error2.text)) {
                                        rt8Var2.d();
                                        l8fVar.j3.O(true);
                                        return;
                                    } else {
                                        if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error2.text)) {
                                            rt8Var2.d();
                                            l8fVar.j3.O(true);
                                            h7b.v(i2, false).n(new tu(rt8Var2, j2, (byte) 28), true, true);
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
                            dpc dpcVar = rt8Var2.d;
                            if (dpcVar != null) {
                                dpcVar.flags |= 2;
                                dpcVar.wait_till = connectionsManager.getCurrentTime() + parseInt;
                                rt8Var2.d.stars_amount = parseInt2;
                            }
                            rt8Var2.d();
                            l8fVar.j3.O(true);
                            return;
                        }
                        ifd ifdVar = (ifd) tLObject2;
                        ArrayList<k2d> arrayList = ifdVar.users;
                        mk7 mk7Var2 = mk7Var;
                        mk7Var2.o4(arrayList, false);
                        mk7Var2.h4(ifdVar.chats, false);
                        dpc dpcVar2 = ifdVar.search_flood;
                        if (dpcVar2 != null) {
                            rt8Var2.d = dpcVar2;
                        }
                        boolean z6 = z2;
                        ArrayList arrayList2 = z6 ? rt8Var2.e : rt8Var2.n;
                        boolean isEmpty = arrayList2.isEmpty();
                        ArrayList<TLRPC.Message> arrayList3 = ifdVar.messages;
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList3.get(i3);
                            i3++;
                            dc7 dc7Var2 = new dc7(i2, message, z4, z4);
                            if (!z6) {
                                dc7Var2.a6(fudVar.query, true);
                            }
                            arrayList2.add(dc7Var2);
                            z4 = false;
                        }
                        if (!z6) {
                            if (!(ifdVar instanceof mfd)) {
                                if (ifdVar instanceof kfd) {
                                    i = 0;
                                    rt8Var2.r = 0;
                                    rt8Var2.s = true;
                                } else {
                                    i = 0;
                                    if (ifdVar instanceof jfd) {
                                        rt8Var2.r = 0;
                                        rt8Var2.s = true;
                                    }
                                }
                                rt8Var2.d();
                                if (isEmpty) {
                                    l8fVar.B0(i);
                                }
                                l8fVar.j3.O(true);
                                if (!arrayList2.isEmpty() && (!z6 ? !rt8Var2.s : !rt8Var2.h)) {
                                    nm.h3(new kz6(rt8Var2, z6, arrayList2, (byte) 15));
                                }
                                if (z3 || j2 <= 0 || z6) {
                                    return;
                                }
                                h50.w(fj6.H(',', "SearchPaidStars", (int) j2), v41.b0(rt8Var2.a), R.raw.stars_topup, 36);
                                return;
                            }
                            rt8Var2.r = ifdVar.next_rate;
                            rt8Var2.s = (ifdVar.flags & 1) == 0;
                            i = 0;
                            rt8Var2.d();
                            if (isEmpty) {
                            }
                            l8fVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                                nm.h3(new kz6(rt8Var2, z6, arrayList2, (byte) 15));
                            }
                            if (z3) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (ifdVar instanceof mfd) {
                            rt8Var2.f = ifdVar.next_rate;
                            rt8Var2.h = (ifdVar.flags & 1) == 0;
                            i = 0;
                            rt8Var2.d();
                            if (isEmpty) {
                            }
                            l8fVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (ifdVar instanceof kfd) {
                                i = 0;
                                rt8Var2.f = 0;
                                rt8Var2.h = true;
                            } else {
                                i = 0;
                                if (ifdVar instanceof jfd) {
                                    rt8Var2.f = 0;
                                    rt8Var2.h = true;
                                }
                            }
                            rt8Var2.d();
                            if (isEmpty) {
                            }
                            l8fVar.j3.O(true);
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

    public /* synthetic */ g30(rt8 rt8Var, mk7 mk7Var, boolean z, fud fudVar, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = rt8Var;
        this.f = mk7Var;
        this.b = z;
        this.g = fudVar;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}

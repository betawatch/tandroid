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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v30 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ v30(y40 y40Var, boolean z, hh7 hh7Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = y40Var;
        this.b = z;
        this.f = hh7Var;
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
                final y40 y40Var = (y40) callback;
                hh7 hh7Var = (hh7) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (!il4.r(tL_error.text)) {
                        an.h3(new w30(y40Var, tL_error, (byte) 1));
                    } else if (!this.b && hh7Var.i1() >= 0) {
                        if (hh7.E0(hh7Var.k) < 0) {
                            final int i1 = hh7Var.i1();
                            mxc mxcVar = new mxc();
                            mxcVar.channel = wp7.w1(y40Var.a).j1(-hh7.E0(hh7Var.k));
                            mxcVar.id.add(wp7.l1(i1));
                            final byte b2 = 1;
                            ConnectionsManager.getInstance(y40Var.a).sendRequest(mxcVar, new RequestDelegate() { // from class: x30
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b3 = b2;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = i1;
                                    final y40 y40Var2 = y40Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b3) {
                                        case 0:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    an.h3(new w30(y40Var2, tL_error2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < messages_messages.messages.size()) {
                                                        if (messages_messages.messages.get(i2).id == i) {
                                                            message = messages_messages.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    an.h3(new Runnable() { // from class: z30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            y40 y40Var3 = y40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new w51((FrameLayout) y40Var3.b, y40Var3.K0).t(oo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new w51((FrameLayout) y40Var3.b, y40Var3.K0).t(oo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    y40Var2.H0(new hh7(y40Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    an.h3(new w30(y40Var2, tL_error2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < messages_messages2.messages.size()) {
                                                        if (messages_messages2.messages.get(i3).id == i) {
                                                            message = messages_messages2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    an.h3(new Runnable() { // from class: z30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            y40 y40Var3 = y40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new w51((FrameLayout) y40Var3.b, y40Var3.K0).t(oo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new w51((FrameLayout) y40Var3.b, y40Var3.K0).t(oo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    y40Var2.H0(new hh7(y40Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            final int i12 = hh7Var.i1();
                            s5d s5dVar = new s5d();
                            s5dVar.id.add(wp7.l1(i12));
                            final byte b3 = 0;
                            ConnectionsManager.getInstance(y40Var.a).sendRequest(s5dVar, new RequestDelegate() { // from class: x30
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b32 = b3;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = i12;
                                    final y40 y40Var2 = y40Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b32) {
                                        case 0:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    an.h3(new w30(y40Var2, tL_error2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < messages_messages.messages.size()) {
                                                        if (messages_messages.messages.get(i2).id == i) {
                                                            message = messages_messages.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    an.h3(new Runnable() { // from class: z30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            y40 y40Var3 = y40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new w51((FrameLayout) y40Var3.b, y40Var3.K0).t(oo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new w51((FrameLayout) y40Var3.b, y40Var3.K0).t(oo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    y40Var2.H0(new hh7(y40Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    an.h3(new w30(y40Var2, tL_error2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < messages_messages2.messages.size()) {
                                                        if (messages_messages2.messages.get(i3).id == i) {
                                                            message = messages_messages2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    an.h3(new Runnable() { // from class: z30
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            y40 y40Var3 = y40Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new w51((FrameLayout) y40Var3.b, y40Var3.K0).t(oo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new w51((FrameLayout) y40Var3.b, y40Var3.K0).t(oo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    y40Var2.H0(new hh7(y40Var2.a, message, false, true), z2, runnable2, true);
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
                        an.h3(new w30(y40Var, tL_error, (byte) 0));
                        break;
                    }
                }
                an.h3(new vi2(y40Var, this.d, z, document, runnable));
                break;
            default:
                final kz8 kz8Var = (kz8) callback;
                final wp7 wp7Var = (wp7) obj3;
                final zxc zxcVar = (zxc) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                an.h3(new Runnable() { // from class: jz8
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
                        kz8 kz8Var2 = kz8.this;
                        int i2 = kz8Var2.b;
                        qce qceVar = kz8Var2.c;
                        kz8Var2.O = -1;
                        boolean z4 = false;
                        kz8Var2.w = false;
                        kz8Var2.L.setLoading(false);
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.messages_Messages;
                        long j2 = j;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 == null || !tL_error2.text.startsWith("FLOOD_WAIT_") || !tL_error2.text.contains("_OR_STARS_")) {
                                if (tL_error2 != null) {
                                    if ("PREMIUM_ACCOUNT_REQUIRED".equalsIgnoreCase(tL_error2.text)) {
                                        kz8Var2.d();
                                        qceVar.j3.O(true);
                                        return;
                                    } else {
                                        if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error2.text)) {
                                            kz8Var2.d();
                                            qceVar.j3.O(true);
                                            tfb.v(i2, false).n(new hv(kz8Var2, j2, (byte) 27), true, true);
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
                            TLRPC.SearchPostsFlood searchPostsFlood = kz8Var2.d;
                            if (searchPostsFlood != null) {
                                searchPostsFlood.flags |= 2;
                                searchPostsFlood.wait_till = connectionsManager.getCurrentTime() + parseInt;
                                kz8Var2.d.stars_amount = parseInt2;
                            }
                            kz8Var2.d();
                            qceVar.j3.O(true);
                            return;
                        }
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        ArrayList<TLRPC.User> arrayList = messages_messages.users;
                        wp7 wp7Var2 = wp7Var;
                        wp7Var2.q4(arrayList, false);
                        wp7Var2.j4(messages_messages.chats, false);
                        TLRPC.SearchPostsFlood searchPostsFlood2 = messages_messages.search_flood;
                        if (searchPostsFlood2 != null) {
                            kz8Var2.d = searchPostsFlood2;
                        }
                        boolean z6 = z2;
                        ArrayList arrayList2 = z6 ? kz8Var2.e : kz8Var2.n;
                        boolean isEmpty = arrayList2.isEmpty();
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList3.get(i3);
                            i3++;
                            hh7 hh7Var2 = new hh7(i2, message, z4, z4);
                            if (!z6) {
                                hh7Var2.Y5(zxcVar.query, true);
                            }
                            arrayList2.add(hh7Var2);
                            z4 = false;
                        }
                        if (!z6) {
                            if (!(messages_messages instanceof TLRPC.TL_messages_messagesSlice)) {
                                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                                    i = 0;
                                    kz8Var2.r = 0;
                                    kz8Var2.s = true;
                                } else {
                                    i = 0;
                                    if (messages_messages instanceof TLRPC.TL_messages_channelMessages) {
                                        kz8Var2.r = 0;
                                        kz8Var2.s = true;
                                    }
                                }
                                kz8Var2.d();
                                if (isEmpty) {
                                    qceVar.B0(i);
                                }
                                qceVar.j3.O(true);
                                if (!arrayList2.isEmpty() && (!z6 ? !kz8Var2.s : !kz8Var2.h)) {
                                    an.h3(new k47(kz8Var2, z6, arrayList2, (byte) 15));
                                }
                                if (z3 || j2 <= 0 || z6) {
                                    return;
                                }
                                w50.w(oo6.H(',', "SearchPaidStars", (int) j2), w51.b0(kz8Var2.a), R.raw.stars_topup, 36);
                                return;
                            }
                            kz8Var2.r = messages_messages.next_rate;
                            kz8Var2.s = (messages_messages.flags & 1) == 0;
                            i = 0;
                            kz8Var2.d();
                            if (isEmpty) {
                            }
                            qceVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                                an.h3(new k47(kz8Var2, z6, arrayList2, (byte) 15));
                            }
                            if (z3) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                            kz8Var2.f = messages_messages.next_rate;
                            kz8Var2.h = (messages_messages.flags & 1) == 0;
                            i = 0;
                            kz8Var2.d();
                            if (isEmpty) {
                            }
                            qceVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (messages_messages instanceof TLRPC.TL_messages_messages) {
                                i = 0;
                                kz8Var2.f = 0;
                                kz8Var2.h = true;
                            } else {
                                i = 0;
                                if (messages_messages instanceof TLRPC.TL_messages_channelMessages) {
                                    kz8Var2.f = 0;
                                    kz8Var2.h = true;
                                }
                            }
                            kz8Var2.d();
                            if (isEmpty) {
                            }
                            qceVar.j3.O(true);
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

    public /* synthetic */ v30(kz8 kz8Var, wp7 wp7Var, boolean z, zxc zxcVar, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = kz8Var;
        this.f = wp7Var;
        this.b = z;
        this.g = zxcVar;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}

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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i20 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ i20(l30 l30Var, boolean z, k97 k97Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = l30Var;
        this.b = z;
        this.f = k97Var;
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
                final l30 l30Var = (l30) callback;
                k97 k97Var = (k97) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (!eg4.r(tL_error.text)) {
                        ul.e3(new j20(l30Var, tL_error, (byte) 1));
                    } else if (!this.b && k97Var.f1() >= 0) {
                        if (k97.B0(k97Var.k) < 0) {
                            final int f1 = k97Var.f1();
                            TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                            tL_channels_getMessages.channel = qh7.s1(l30Var.a).h1(-k97.B0(k97Var.k));
                            tL_channels_getMessages.id.add(Integer.valueOf(f1));
                            final byte b2 = 1;
                            ConnectionsManager.getInstance(l30Var.a).sendRequest(tL_channels_getMessages, new RequestDelegate() { // from class: k20
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b3 = b2;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = f1;
                                    final l30 l30Var2 = l30Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b3) {
                                        case 0:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    ul.e3(new j20(l30Var2, tL_error2, (byte) 3));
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
                                                    ul.e3(new Runnable() { // from class: m20
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            l30 l30Var3 = l30Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    l30Var2.G0(new k97(l30Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    ul.e3(new j20(l30Var2, tL_error2, (byte) 2));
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
                                                    ul.e3(new Runnable() { // from class: m20
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            l30 l30Var3 = l30Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    l30Var2.G0(new k97(l30Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            final int f12 = k97Var.f1();
                            TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                            tL_messages_getMessages.id.add(Integer.valueOf(f12));
                            final byte b3 = 0;
                            ConnectionsManager.getInstance(l30Var.a).sendRequest(tL_messages_getMessages, new RequestDelegate() { // from class: k20
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b32 = b3;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = f12;
                                    final l30 l30Var2 = l30Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b32) {
                                        case 0:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    ul.e3(new j20(l30Var2, tL_error2, (byte) 3));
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
                                                    ul.e3(new Runnable() { // from class: m20
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            l30 l30Var3 = l30Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    l30Var2.G0(new k97(l30Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    ul.e3(new j20(l30Var2, tL_error2, (byte) 2));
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
                                                    ul.e3(new Runnable() { // from class: m20
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            l30 l30Var3 = l30Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    l30Var2.G0(new k97(l30Var2.a, message, false, true), z2, runnable2, true);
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
                        ul.e3(new j20(l30Var, tL_error, (byte) 0));
                        break;
                    }
                }
                ul.e3(new mg2(l30Var, this.d, z, document, runnable));
                break;
            default:
                final iq8 iq8Var = (iq8) callback;
                final qh7 qh7Var = (qh7) obj3;
                final TLRPC.TL_channels_searchPosts tL_channels_searchPosts = (TLRPC.TL_channels_searchPosts) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                ul.e3(new Runnable() { // from class: hq8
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
                        iq8 iq8Var2 = iq8.this;
                        int i2 = iq8Var2.b;
                        mhc mhcVar = iq8Var2.c;
                        iq8Var2.L = -1;
                        boolean z4 = false;
                        iq8Var2.w = false;
                        iq8Var2.I.setLoading(false);
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.messages_Messages;
                        long j2 = j;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 == null || !tL_error2.text.startsWith("FLOOD_WAIT_") || !tL_error2.text.contains("_OR_STARS_")) {
                                if (tL_error2 != null) {
                                    if ("PREMIUM_ACCOUNT_REQUIRED".equalsIgnoreCase(tL_error2.text)) {
                                        iq8Var2.d();
                                        mhcVar.h3.O(true);
                                        return;
                                    } else {
                                        if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error2.text)) {
                                            iq8Var2.d();
                                            mhcVar.h3.O(true);
                                            x4b.v(i2, false).n(new bu(iq8Var2, j2, (byte) 27), true, true);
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
                            TLRPC.SearchPostsFlood searchPostsFlood = iq8Var2.d;
                            if (searchPostsFlood != null) {
                                searchPostsFlood.flags |= 2;
                                searchPostsFlood.wait_till = connectionsManager.getCurrentTime() + parseInt;
                                iq8Var2.d.stars_amount = parseInt2;
                            }
                            iq8Var2.d();
                            mhcVar.h3.O(true);
                            return;
                        }
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        ArrayList<TLRPC.User> arrayList = messages_messages.users;
                        qh7 qh7Var2 = qh7Var;
                        qh7Var2.k4(arrayList, false);
                        qh7Var2.d4(messages_messages.chats, false);
                        TLRPC.SearchPostsFlood searchPostsFlood2 = messages_messages.search_flood;
                        if (searchPostsFlood2 != null) {
                            iq8Var2.d = searchPostsFlood2;
                        }
                        boolean z6 = z2;
                        ArrayList arrayList2 = z6 ? iq8Var2.e : iq8Var2.n;
                        boolean isEmpty = arrayList2.isEmpty();
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList3.get(i3);
                            i3++;
                            k97 k97Var2 = new k97(i2, message, z4, z4);
                            if (!z6) {
                                k97Var2.L5(tL_channels_searchPosts.query, true);
                            }
                            arrayList2.add(k97Var2);
                            z4 = false;
                        }
                        if (!z6) {
                            if (!(messages_messages instanceof TLRPC.TL_messages_messagesSlice)) {
                                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                                    i = 0;
                                    iq8Var2.r = 0;
                                    iq8Var2.s = true;
                                } else {
                                    i = 0;
                                    if (messages_messages instanceof TLRPC.TL_messages_channelMessages) {
                                        iq8Var2.r = 0;
                                        iq8Var2.s = true;
                                    }
                                }
                                iq8Var2.d();
                                if (isEmpty) {
                                    mhcVar.z0(i);
                                }
                                mhcVar.h3.O(true);
                                if (!arrayList2.isEmpty() && (!z6 ? !iq8Var2.s : !iq8Var2.h)) {
                                    ul.e3(new jw6(iq8Var2, z6, arrayList2, (byte) 15));
                                }
                                if (z3 || j2 <= 0 || z6) {
                                    return;
                                }
                                f10.v(fg6.H(',', "SearchPaidStars", (int) j2), h41.b0(iq8Var2.a), R.raw.stars_topup, 36);
                                return;
                            }
                            iq8Var2.r = messages_messages.next_rate;
                            iq8Var2.s = (messages_messages.flags & 1) == 0;
                            i = 0;
                            iq8Var2.d();
                            if (isEmpty) {
                            }
                            mhcVar.h3.O(true);
                            if (!arrayList2.isEmpty()) {
                                ul.e3(new jw6(iq8Var2, z6, arrayList2, (byte) 15));
                            }
                            if (z3) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                            iq8Var2.f = messages_messages.next_rate;
                            iq8Var2.h = (messages_messages.flags & 1) == 0;
                            i = 0;
                            iq8Var2.d();
                            if (isEmpty) {
                            }
                            mhcVar.h3.O(true);
                            if (!arrayList2.isEmpty()) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (messages_messages instanceof TLRPC.TL_messages_messages) {
                                i = 0;
                                iq8Var2.f = 0;
                                iq8Var2.h = true;
                            } else {
                                i = 0;
                                if (messages_messages instanceof TLRPC.TL_messages_channelMessages) {
                                    iq8Var2.f = 0;
                                    iq8Var2.h = true;
                                }
                            }
                            iq8Var2.d();
                            if (isEmpty) {
                            }
                            mhcVar.h3.O(true);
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

    public /* synthetic */ i20(iq8 iq8Var, qh7 qh7Var, boolean z, TLRPC.TL_channels_searchPosts tL_channels_searchPosts, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = iq8Var;
        this.f = qh7Var;
        this.b = z;
        this.g = tL_channels_searchPosts;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}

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
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.tlgen.TLMethod_messages_getMessages;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m20 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ m20(p30 p30Var, boolean z, fc7 fc7Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = p30Var;
        this.b = z;
        this.f = fc7Var;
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
                final p30 p30Var = (p30) callback;
                fc7 fc7Var = (fc7) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (!vg4.r(tL_error.text)) {
                        bm.g3(new n20(p30Var, tL_error, (byte) 1));
                    } else if (!this.b && fc7Var.i1() >= 0) {
                        if (fc7.E0(fc7Var.k) < 0) {
                            final int i1 = fc7Var.i1();
                            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                            tLMethod_channels_getMessages.channel = pk7.u1(p30Var.a).h1(-fc7.E0(fc7Var.k));
                            tLMethod_channels_getMessages.id.add(pk7.j1(i1));
                            final byte b2 = 1;
                            ConnectionsManager.getInstance(p30Var.a).sendRequest(tLMethod_channels_getMessages, new RequestDelegate() { // from class: o20
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b3 = b2;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = i1;
                                    final p30 p30Var2 = p30Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b3) {
                                        case 0:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    bm.g3(new n20(p30Var2, tL_error2, (byte) 3));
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
                                                    bm.g3(new Runnable() { // from class: q20
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            p30 p30Var3 = p30Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    p30Var2.H0(new fc7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    bm.g3(new n20(p30Var2, tL_error2, (byte) 2));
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
                                                    bm.g3(new Runnable() { // from class: q20
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            p30 p30Var3 = p30Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    p30Var2.H0(new fc7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            final int i12 = fc7Var.i1();
                            TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                            tLMethod_messages_getMessages.id.add(pk7.j1(i12));
                            final byte b3 = 0;
                            ConnectionsManager.getInstance(p30Var.a).sendRequest(tLMethod_messages_getMessages, new RequestDelegate() { // from class: o20
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b32 = b3;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = i12;
                                    final p30 p30Var2 = p30Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b32) {
                                        case 0:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    bm.g3(new n20(p30Var2, tL_error2, (byte) 3));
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
                                                    bm.g3(new Runnable() { // from class: q20
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            p30 p30Var3 = p30Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    p30Var2.H0(new fc7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    bm.g3(new n20(p30Var2, tL_error2, (byte) 2));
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
                                                    bm.g3(new Runnable() { // from class: q20
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            p30 p30Var3 = p30Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new j41((FrameLayout) p30Var3.b, p30Var3.H0).t(wi6.a0(null, null, 2131743355, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    p30Var2.H0(new fc7(p30Var2.a, message, false, true), z2, runnable2, true);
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
                        bm.g3(new n20(p30Var, tL_error, (byte) 0));
                        break;
                    }
                }
                bm.g3(new yg2(p30Var, this.d, z, document, runnable));
                break;
            default:
                final zt8 zt8Var = (zt8) callback;
                final pk7 pk7Var = (pk7) obj3;
                final TLMethod_channels_searchPosts tLMethod_channels_searchPosts = (TLMethod_channels_searchPosts) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                bm.g3(new Runnable() { // from class: yt8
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
                        zt8 zt8Var2 = zt8.this;
                        int i2 = zt8Var2.b;
                        pmc pmcVar = zt8Var2.c;
                        zt8Var2.L = -1;
                        boolean z4 = false;
                        zt8Var2.w = false;
                        zt8Var2.I.setLoading(false);
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.messages_Messages;
                        long j2 = j;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 == null || !tL_error2.text.startsWith("FLOOD_WAIT_") || !tL_error2.text.contains("_OR_STARS_")) {
                                if (tL_error2 != null) {
                                    if ("PREMIUM_ACCOUNT_REQUIRED".equalsIgnoreCase(tL_error2.text)) {
                                        zt8Var2.d();
                                        pmcVar.g3.O(true);
                                        return;
                                    } else {
                                        if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error2.text)) {
                                            zt8Var2.d();
                                            pmcVar.g3.O(true);
                                            a9b.v(i2, false).n(new hu(zt8Var2, j2, (byte) 29), true, true);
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
                            TLRPC.SearchPostsFlood searchPostsFlood = zt8Var2.d;
                            if (searchPostsFlood != null) {
                                searchPostsFlood.flags |= 2;
                                searchPostsFlood.wait_till = connectionsManager.getCurrentTime() + parseInt;
                                zt8Var2.d.stars_amount = parseInt2;
                            }
                            zt8Var2.d();
                            pmcVar.g3.O(true);
                            return;
                        }
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        ArrayList<TLRPC.User> arrayList = messages_messages.users;
                        pk7 pk7Var2 = pk7Var;
                        pk7Var2.m4(arrayList, false);
                        pk7Var2.f4(messages_messages.chats, false);
                        TLRPC.SearchPostsFlood searchPostsFlood2 = messages_messages.search_flood;
                        if (searchPostsFlood2 != null) {
                            zt8Var2.d = searchPostsFlood2;
                        }
                        boolean z6 = z2;
                        ArrayList arrayList2 = z6 ? zt8Var2.e : zt8Var2.n;
                        boolean isEmpty = arrayList2.isEmpty();
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList3.get(i3);
                            i3++;
                            fc7 fc7Var2 = new fc7(i2, message, z4, z4);
                            if (!z6) {
                                fc7Var2.W5(tLMethod_channels_searchPosts.query, true);
                            }
                            arrayList2.add(fc7Var2);
                            z4 = false;
                        }
                        if (!z6) {
                            if (!(messages_messages instanceof TLRPC.TL_messages_messagesSlice)) {
                                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                                    i = 0;
                                    zt8Var2.r = 0;
                                    zt8Var2.s = true;
                                } else {
                                    i = 0;
                                    if (messages_messages instanceof TLRPC.TL_messages_channelMessages) {
                                        zt8Var2.r = 0;
                                        zt8Var2.s = true;
                                    }
                                }
                                zt8Var2.d();
                                if (isEmpty) {
                                    pmcVar.B0(i);
                                }
                                pmcVar.g3.O(true);
                                if (!arrayList2.isEmpty() && (!z6 ? !zt8Var2.s : !zt8Var2.h)) {
                                    bm.g3(new kz6(zt8Var2, z6, arrayList2, (byte) 14));
                                }
                                if (z3 || j2 <= 0 || z6) {
                                    return;
                                }
                                o40.w(wi6.H(',', "SearchPaidStars", (int) j2), j41.b0(zt8Var2.a), R.raw.stars_topup, 36);
                                return;
                            }
                            zt8Var2.r = messages_messages.next_rate;
                            zt8Var2.s = (messages_messages.flags & 1) == 0;
                            i = 0;
                            zt8Var2.d();
                            if (isEmpty) {
                            }
                            pmcVar.g3.O(true);
                            if (!arrayList2.isEmpty()) {
                                bm.g3(new kz6(zt8Var2, z6, arrayList2, (byte) 14));
                            }
                            if (z3) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                            zt8Var2.f = messages_messages.next_rate;
                            zt8Var2.h = (messages_messages.flags & 1) == 0;
                            i = 0;
                            zt8Var2.d();
                            if (isEmpty) {
                            }
                            pmcVar.g3.O(true);
                            if (!arrayList2.isEmpty()) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (messages_messages instanceof TLRPC.TL_messages_messages) {
                                i = 0;
                                zt8Var2.f = 0;
                                zt8Var2.h = true;
                            } else {
                                i = 0;
                                if (messages_messages instanceof TLRPC.TL_messages_channelMessages) {
                                    zt8Var2.f = 0;
                                    zt8Var2.h = true;
                                }
                            }
                            zt8Var2.d();
                            if (isEmpty) {
                            }
                            pmcVar.g3.O(true);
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

    public /* synthetic */ m20(zt8 zt8Var, pk7 pk7Var, boolean z, TLMethod_channels_searchPosts tLMethod_channels_searchPosts, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = zt8Var;
        this.f = pk7Var;
        this.b = z;
        this.g = tLMethod_channels_searchPosts;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}

// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u79 {
    public static volatile u79[] g = new u79[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public u79(int i) {
        this.a = i;
    }

    public static u79 f(int i) {
        u79 u79Var;
        u79 u79Var2 = g[i];
        if (u79Var2 != null) {
            return u79Var2;
        }
        synchronized (h[i]) {
            u79Var = g[i];
            if (u79Var == null) {
                u79[] u79VarArr = g;
                u79 u79Var3 = new u79(i);
                u79VarArr[i] = u79Var3;
                u79Var = u79Var3;
            }
        }
        return u79Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        t79 t79Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                t79Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            t79Var = (t79) obj;
            if (TextUtils.equals(str, t79Var.b)) {
                break;
            }
        }
        if (t79Var != null) {
            arrayList.remove(t79Var);
            rt7.f(this.a).k(rt7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final t79 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t79 t79Var = (t79) obj;
            if (t79Var.a == j) {
                return t79Var;
            }
        }
        return null;
    }

    public final t79 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t79 t79Var = (t79) obj;
            if (TextUtils.equals(str, t79Var.b)) {
                return t79Var;
            }
        }
        return null;
    }

    public final ArrayList e() {
        ArrayList arrayList = this.d;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            if (!g(((t79) arrayList2.get(i)).b)) {
                arrayList.add((t79) arrayList2.get(i));
            }
            i++;
        }
    }

    public final void h() {
        i(null, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b0, code lost:
    
        throw new java.lang.NumberFormatException("Too large for unsigned long: ".concat(r11.toString()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Runnable runnable, boolean z) {
        long j;
        TLRPC.Message message;
        if (this.e || this.f) {
            return;
        }
        int i = 1;
        this.e = true;
        int i2 = this.a;
        if (z) {
            ak7 a0 = ak7.a0(i2);
            a0.a.b(new ke7((Object) this, (Object) a0, nic.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLRPC.TL_messages_getQuickReplies tL_messages_getQuickReplies = new TLRPC.TL_messages_getQuickReplies();
        tL_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplies, new p55(this, (byte) 25));
                return;
            }
            t79 t79Var = (t79) arrayList.get(i4);
            long r = sw6.r(tL_messages_getQuickReplies.hash, t79Var.a);
            tL_messages_getQuickReplies.hash = r;
            String str = t79Var.b;
            if (str == null) {
                j = 0;
            } else {
                int i5 = 16;
                String substring = Utilities.a(str).substring(i3, 16);
                int length = substring.length();
                if (length == 0) {
                    throw new NumberFormatException("empty string");
                }
                int i6 = (substring.charAt(i3) != '+' || length <= i) ? i3 : i;
                long j2 = 0;
                while (i6 < length) {
                    int digit = Character.digit(substring.charAt(i6), i5);
                    if (digit == -1) {
                        throw new NumberFormatException(substring.toString());
                    }
                    if (j2 < 0 || j2 > 1152921504606846975L || (j2 == 1152921504606846975L && digit > 15)) {
                        break loop0;
                    }
                    j2 = (j2 << 4) + digit;
                    i6++;
                    length = length;
                    i5 = 16;
                }
                j = j2;
            }
            long r2 = sw6.r(r, j);
            tL_messages_getQuickReplies.hash = r2;
            long r3 = sw6.r(r2, t79Var.e == null ? 0L : r0.f1());
            tL_messages_getQuickReplies.hash = r3;
            e97 e97Var = t79Var.e;
            if (e97Var == null || (message = e97Var.k) == null || (message.flags & 32768) == 0) {
                tL_messages_getQuickReplies.hash = sw6.r(r3, 0L);
            } else {
                tL_messages_getQuickReplies.hash = sw6.r(r3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new g86((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: r79
                public final /* synthetic */ u79 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    t79 t79Var;
                    byte b3 = b2;
                    u79 u79Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = u79Var.a;
                            t79 c = u79Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                u79Var.b.remove(c);
                                u79Var.a(c.b);
                                int i3 = c.a;
                                ak7 a0 = ak7.a0(i2);
                                a0.a.b(new ph7(a0, i3, (byte) 5));
                                u79Var.l();
                                rt7.f(i2).k(rt7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            u79 u79Var2 = this.b;
                            int i4 = u79Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            t79 c2 = u79Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    u79Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                e97 e97Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(e97Var != null ? e97Var.f1() : c2.d)) && c2.e != null) {
                                    u79Var2.l();
                                    rt7.f(i4).k(rt7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = nic.h(i4).e();
                                    ak7 a02 = ak7.a0(i4);
                                    a02.a.b(new s79(u79Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = u79Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        t79Var = null;
                                    } else if (((t79) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        t79Var = (t79) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (t79Var == null) {
                                    t79Var = new t79();
                                }
                                t79Var.a = tL_quickReply.shortcut_id;
                                t79Var.b = tL_quickReply.shortcut;
                                t79Var.f = tL_quickReply.count;
                                t79Var.c = i5;
                                t79Var.d = tL_quickReply.top_message;
                                e97 e97Var2 = t79Var.e;
                                if (e97Var2 != null && e97Var2.f1() != tL_quickReply.top_message) {
                                    t79Var.e = null;
                                }
                                arrayList3.add(t79Var);
                                u79Var.a(t79Var.b);
                            }
                            u79Var.l();
                            rt7.f(u79Var.a).k(rt7.H1, new Object[0]);
                            break;
                        default:
                            u79 u79Var3 = this.b;
                            ArrayList arrayList5 = u79Var3.b;
                            int i7 = u79Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            t79 c3 = u79Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                e97 e97Var3 = c3.e;
                                if (e97Var3 != null && e97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = nic.h(i7).e();
                                    ak7 a03 = ak7.a0(i7);
                                    a03.a.b(new s79(u79Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                t79 t79Var2 = new t79();
                                t79Var2.a = tL_quickReply2.shortcut_id;
                                t79Var2.b = tL_quickReply2.shortcut;
                                t79Var2.f = tL_quickReply2.count;
                                t79Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((t79) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(t79Var2);
                                u79Var3.a(t79Var2.b);
                            }
                            u79Var3.l();
                            rt7.f(i7).k(rt7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: r79
                public final /* synthetic */ u79 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    t79 t79Var;
                    byte b32 = b3;
                    u79 u79Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = u79Var.a;
                            t79 c = u79Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                u79Var.b.remove(c);
                                u79Var.a(c.b);
                                int i3 = c.a;
                                ak7 a0 = ak7.a0(i2);
                                a0.a.b(new ph7(a0, i3, (byte) 5));
                                u79Var.l();
                                rt7.f(i2).k(rt7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            u79 u79Var2 = this.b;
                            int i4 = u79Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            t79 c2 = u79Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    u79Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                e97 e97Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(e97Var != null ? e97Var.f1() : c2.d)) && c2.e != null) {
                                    u79Var2.l();
                                    rt7.f(i4).k(rt7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = nic.h(i4).e();
                                    ak7 a02 = ak7.a0(i4);
                                    a02.a.b(new s79(u79Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = u79Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        t79Var = null;
                                    } else if (((t79) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        t79Var = (t79) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (t79Var == null) {
                                    t79Var = new t79();
                                }
                                t79Var.a = tL_quickReply.shortcut_id;
                                t79Var.b = tL_quickReply.shortcut;
                                t79Var.f = tL_quickReply.count;
                                t79Var.c = i5;
                                t79Var.d = tL_quickReply.top_message;
                                e97 e97Var2 = t79Var.e;
                                if (e97Var2 != null && e97Var2.f1() != tL_quickReply.top_message) {
                                    t79Var.e = null;
                                }
                                arrayList3.add(t79Var);
                                u79Var.a(t79Var.b);
                            }
                            u79Var.l();
                            rt7.f(u79Var.a).k(rt7.H1, new Object[0]);
                            break;
                        default:
                            u79 u79Var3 = this.b;
                            ArrayList arrayList5 = u79Var3.b;
                            int i7 = u79Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            t79 c3 = u79Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                e97 e97Var3 = c3.e;
                                if (e97Var3 != null && e97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = nic.h(i7).e();
                                    ak7 a03 = ak7.a0(i7);
                                    a03.a.b(new s79(u79Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                t79 t79Var2 = new t79();
                                t79Var2.a = tL_quickReply2.shortcut_id;
                                t79Var2.b = tL_quickReply2.shortcut;
                                t79Var2.f = tL_quickReply2.count;
                                t79Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((t79) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(t79Var2);
                                u79Var3.a(t79Var2.b);
                            }
                            u79Var3.l();
                            rt7.f(i7).k(rt7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: r79
                public final /* synthetic */ u79 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    t79 t79Var;
                    byte b32 = b4;
                    u79 u79Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = u79Var.a;
                            t79 c = u79Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                u79Var.b.remove(c);
                                u79Var.a(c.b);
                                int i3 = c.a;
                                ak7 a0 = ak7.a0(i2);
                                a0.a.b(new ph7(a0, i3, (byte) 5));
                                u79Var.l();
                                rt7.f(i2).k(rt7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            u79 u79Var2 = this.b;
                            int i4 = u79Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            t79 c2 = u79Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    u79Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                e97 e97Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(e97Var != null ? e97Var.f1() : c2.d)) && c2.e != null) {
                                    u79Var2.l();
                                    rt7.f(i4).k(rt7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = nic.h(i4).e();
                                    ak7 a02 = ak7.a0(i4);
                                    a02.a.b(new s79(u79Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = u79Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        t79Var = null;
                                    } else if (((t79) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        t79Var = (t79) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (t79Var == null) {
                                    t79Var = new t79();
                                }
                                t79Var.a = tL_quickReply.shortcut_id;
                                t79Var.b = tL_quickReply.shortcut;
                                t79Var.f = tL_quickReply.count;
                                t79Var.c = i5;
                                t79Var.d = tL_quickReply.top_message;
                                e97 e97Var2 = t79Var.e;
                                if (e97Var2 != null && e97Var2.f1() != tL_quickReply.top_message) {
                                    t79Var.e = null;
                                }
                                arrayList3.add(t79Var);
                                u79Var.a(t79Var.b);
                            }
                            u79Var.l();
                            rt7.f(u79Var.a).k(rt7.H1, new Object[0]);
                            break;
                        default:
                            u79 u79Var3 = this.b;
                            ArrayList arrayList5 = u79Var3.b;
                            int i7 = u79Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            t79 c3 = u79Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                e97 e97Var3 = c3.e;
                                if (e97Var3 != null && e97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = nic.h(i7).e();
                                    ak7 a03 = ak7.a0(i7);
                                    a03.a.b(new s79(u79Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                t79 t79Var2 = new t79();
                                t79Var2.a = tL_quickReply2.shortcut_id;
                                t79Var2.b = tL_quickReply2.shortcut;
                                t79Var2.f = tL_quickReply2.count;
                                t79Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((t79) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(t79Var2);
                                u79Var3.a(t79Var2.b);
                            }
                            u79Var3.l();
                            rt7.f(i7).k(rt7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: r79
            public final /* synthetic */ u79 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                t79 t79Var;
                byte b32 = b;
                u79 u79Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = u79Var.a;
                        t79 c = u79Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            u79Var.b.remove(c);
                            u79Var.a(c.b);
                            int i3 = c.a;
                            ak7 a0 = ak7.a0(i2);
                            a0.a.b(new ph7(a0, i3, (byte) 5));
                            u79Var.l();
                            rt7.f(i2).k(rt7.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        u79 u79Var2 = this.b;
                        int i4 = u79Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        t79 c2 = u79Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                u79Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            e97 e97Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(e97Var != null ? e97Var.f1() : c2.d)) && c2.e != null) {
                                u79Var2.l();
                                rt7.f(i4).k(rt7.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = nic.h(i4).e();
                                ak7 a02 = ak7.a0(i4);
                                a02.a.b(new s79(u79Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = u79Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    t79Var = null;
                                } else if (((t79) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    t79Var = (t79) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (t79Var == null) {
                                t79Var = new t79();
                            }
                            t79Var.a = tL_quickReply.shortcut_id;
                            t79Var.b = tL_quickReply.shortcut;
                            t79Var.f = tL_quickReply.count;
                            t79Var.c = i5;
                            t79Var.d = tL_quickReply.top_message;
                            e97 e97Var2 = t79Var.e;
                            if (e97Var2 != null && e97Var2.f1() != tL_quickReply.top_message) {
                                t79Var.e = null;
                            }
                            arrayList3.add(t79Var);
                            u79Var.a(t79Var.b);
                        }
                        u79Var.l();
                        rt7.f(u79Var.a).k(rt7.H1, new Object[0]);
                        break;
                    default:
                        u79 u79Var3 = this.b;
                        ArrayList arrayList5 = u79Var3.b;
                        int i7 = u79Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        t79 c3 = u79Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            e97 e97Var3 = c3.e;
                            if (e97Var3 != null && e97Var3.f1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = nic.h(i7).e();
                                ak7 a03 = ak7.a0(i7);
                                a03.a.b(new s79(u79Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            t79 t79Var2 = new t79();
                            t79Var2.a = tL_quickReply2.shortcut_id;
                            t79Var2.b = tL_quickReply2.shortcut;
                            t79Var2.f = tL_quickReply2.count;
                            t79Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((t79) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(t79Var2);
                            u79Var3.a(t79Var2.b);
                        }
                        u79Var3.l();
                        rt7.f(i7).k(rt7.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        t79 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new ng2((byte) 7));
        l();
        rt7.f(i2).k(rt7.H1, new Object[0]);
    }

    public final void l() {
        ak7 a0 = ak7.a0(this.a);
        a0.a.b(new qy8(this, a0, (byte) 19));
    }
}

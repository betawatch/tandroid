// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p49 {
    public static volatile p49[] g = new p49[4];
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

    public p49(int i) {
        this.a = i;
    }

    public static p49 f(int i) {
        p49 p49Var;
        p49 p49Var2 = g[i];
        if (p49Var2 != null) {
            return p49Var2;
        }
        synchronized (h[i]) {
            p49Var = g[i];
            if (p49Var == null) {
                p49[] p49VarArr = g;
                p49 p49Var3 = new p49(i);
                p49VarArr[i] = p49Var3;
                p49Var = p49Var3;
            }
        }
        return p49Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        o49 o49Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                o49Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            o49Var = (o49) obj;
            if (TextUtils.equals(str, o49Var.b)) {
                break;
            }
        }
        if (o49Var != null) {
            arrayList.remove(o49Var);
            lq7.f(this.a).k(lq7.F1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final o49 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o49 o49Var = (o49) obj;
            if (o49Var.a == j) {
                return o49Var;
            }
        }
        return null;
    }

    public final o49 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o49 o49Var = (o49) obj;
            if (TextUtils.equals(str, o49Var.b)) {
                return o49Var;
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
            if (!g(((o49) arrayList2.get(i)).b)) {
                arrayList.add((o49) arrayList2.get(i));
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
            uh7 a0 = uh7.a0(i2);
            a0.a.c(new lc7((Object) this, (Object) a0, wec.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLRPC.TL_messages_getQuickReplies tL_messages_getQuickReplies = new TLRPC.TL_messages_getQuickReplies();
        tL_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplies, new o35(this, (byte) 23));
                return;
            }
            o49 o49Var = (o49) arrayList.get(i4);
            long r = qu6.r(tL_messages_getQuickReplies.hash, o49Var.a);
            tL_messages_getQuickReplies.hash = r;
            String str = o49Var.b;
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
            long r2 = qu6.r(r, j);
            tL_messages_getQuickReplies.hash = r2;
            long r3 = qu6.r(r2, o49Var.e == null ? 0L : r0.e1());
            tL_messages_getQuickReplies.hash = r3;
            a77 a77Var = o49Var.e;
            if (a77Var == null || (message = a77Var.k) == null || (message.flags & 32768) == 0) {
                tL_messages_getQuickReplies.hash = qu6.r(r3, 0L);
            } else {
                tL_messages_getQuickReplies.hash = qu6.r(r3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new d66((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 23));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: m49
                public final /* synthetic */ p49 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o49 o49Var;
                    byte b3 = b2;
                    p49 p49Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = p49Var.a;
                            o49 c = p49Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                p49Var.b.remove(c);
                                p49Var.a(c.b);
                                int i3 = c.a;
                                uh7 a0 = uh7.a0(i2);
                                a0.a.c(new lf7(a0, i3, (byte) 5));
                                p49Var.l();
                                lq7.f(i2).k(lq7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            p49 p49Var2 = this.b;
                            int i4 = p49Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            o49 c2 = p49Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    p49Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                a77 a77Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(a77Var != null ? a77Var.e1() : c2.d)) && c2.e != null) {
                                    p49Var2.l();
                                    lq7.f(i4).k(lq7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = wec.h(i4).e();
                                    uh7 a02 = uh7.a0(i4);
                                    a02.a.c(new n49(p49Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = p49Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        o49Var = null;
                                    } else if (((o49) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        o49Var = (o49) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (o49Var == null) {
                                    o49Var = new o49();
                                }
                                o49Var.a = tL_quickReply.shortcut_id;
                                o49Var.b = tL_quickReply.shortcut;
                                o49Var.f = tL_quickReply.count;
                                o49Var.c = i5;
                                o49Var.d = tL_quickReply.top_message;
                                a77 a77Var2 = o49Var.e;
                                if (a77Var2 != null && a77Var2.e1() != tL_quickReply.top_message) {
                                    o49Var.e = null;
                                }
                                arrayList3.add(o49Var);
                                p49Var.a(o49Var.b);
                            }
                            p49Var.l();
                            lq7.f(p49Var.a).k(lq7.F1, new Object[0]);
                            break;
                        default:
                            p49 p49Var3 = this.b;
                            ArrayList arrayList5 = p49Var3.b;
                            int i7 = p49Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            o49 c3 = p49Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                a77 a77Var3 = c3.e;
                                if (a77Var3 != null && a77Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = wec.h(i7).e();
                                    uh7 a03 = uh7.a0(i7);
                                    a03.a.c(new n49(p49Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                o49 o49Var2 = new o49();
                                o49Var2.a = tL_quickReply2.shortcut_id;
                                o49Var2.b = tL_quickReply2.shortcut;
                                o49Var2.f = tL_quickReply2.count;
                                o49Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((o49) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(o49Var2);
                                p49Var3.a(o49Var2.b);
                            }
                            p49Var3.l();
                            lq7.f(i7).k(lq7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: m49
                public final /* synthetic */ p49 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o49 o49Var;
                    byte b32 = b3;
                    p49 p49Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = p49Var.a;
                            o49 c = p49Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                p49Var.b.remove(c);
                                p49Var.a(c.b);
                                int i3 = c.a;
                                uh7 a0 = uh7.a0(i2);
                                a0.a.c(new lf7(a0, i3, (byte) 5));
                                p49Var.l();
                                lq7.f(i2).k(lq7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            p49 p49Var2 = this.b;
                            int i4 = p49Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            o49 c2 = p49Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    p49Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                a77 a77Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(a77Var != null ? a77Var.e1() : c2.d)) && c2.e != null) {
                                    p49Var2.l();
                                    lq7.f(i4).k(lq7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = wec.h(i4).e();
                                    uh7 a02 = uh7.a0(i4);
                                    a02.a.c(new n49(p49Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = p49Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        o49Var = null;
                                    } else if (((o49) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        o49Var = (o49) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (o49Var == null) {
                                    o49Var = new o49();
                                }
                                o49Var.a = tL_quickReply.shortcut_id;
                                o49Var.b = tL_quickReply.shortcut;
                                o49Var.f = tL_quickReply.count;
                                o49Var.c = i5;
                                o49Var.d = tL_quickReply.top_message;
                                a77 a77Var2 = o49Var.e;
                                if (a77Var2 != null && a77Var2.e1() != tL_quickReply.top_message) {
                                    o49Var.e = null;
                                }
                                arrayList3.add(o49Var);
                                p49Var.a(o49Var.b);
                            }
                            p49Var.l();
                            lq7.f(p49Var.a).k(lq7.F1, new Object[0]);
                            break;
                        default:
                            p49 p49Var3 = this.b;
                            ArrayList arrayList5 = p49Var3.b;
                            int i7 = p49Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            o49 c3 = p49Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                a77 a77Var3 = c3.e;
                                if (a77Var3 != null && a77Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = wec.h(i7).e();
                                    uh7 a03 = uh7.a0(i7);
                                    a03.a.c(new n49(p49Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                o49 o49Var2 = new o49();
                                o49Var2.a = tL_quickReply2.shortcut_id;
                                o49Var2.b = tL_quickReply2.shortcut;
                                o49Var2.f = tL_quickReply2.count;
                                o49Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((o49) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(o49Var2);
                                p49Var3.a(o49Var2.b);
                            }
                            p49Var3.l();
                            lq7.f(i7).k(lq7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: m49
                public final /* synthetic */ p49 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o49 o49Var;
                    byte b32 = b4;
                    p49 p49Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = p49Var.a;
                            o49 c = p49Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                p49Var.b.remove(c);
                                p49Var.a(c.b);
                                int i3 = c.a;
                                uh7 a0 = uh7.a0(i2);
                                a0.a.c(new lf7(a0, i3, (byte) 5));
                                p49Var.l();
                                lq7.f(i2).k(lq7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            p49 p49Var2 = this.b;
                            int i4 = p49Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            o49 c2 = p49Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    p49Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                a77 a77Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(a77Var != null ? a77Var.e1() : c2.d)) && c2.e != null) {
                                    p49Var2.l();
                                    lq7.f(i4).k(lq7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = wec.h(i4).e();
                                    uh7 a02 = uh7.a0(i4);
                                    a02.a.c(new n49(p49Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = p49Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        o49Var = null;
                                    } else if (((o49) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        o49Var = (o49) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (o49Var == null) {
                                    o49Var = new o49();
                                }
                                o49Var.a = tL_quickReply.shortcut_id;
                                o49Var.b = tL_quickReply.shortcut;
                                o49Var.f = tL_quickReply.count;
                                o49Var.c = i5;
                                o49Var.d = tL_quickReply.top_message;
                                a77 a77Var2 = o49Var.e;
                                if (a77Var2 != null && a77Var2.e1() != tL_quickReply.top_message) {
                                    o49Var.e = null;
                                }
                                arrayList3.add(o49Var);
                                p49Var.a(o49Var.b);
                            }
                            p49Var.l();
                            lq7.f(p49Var.a).k(lq7.F1, new Object[0]);
                            break;
                        default:
                            p49 p49Var3 = this.b;
                            ArrayList arrayList5 = p49Var3.b;
                            int i7 = p49Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            o49 c3 = p49Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                a77 a77Var3 = c3.e;
                                if (a77Var3 != null && a77Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = wec.h(i7).e();
                                    uh7 a03 = uh7.a0(i7);
                                    a03.a.c(new n49(p49Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                o49 o49Var2 = new o49();
                                o49Var2.a = tL_quickReply2.shortcut_id;
                                o49Var2.b = tL_quickReply2.shortcut;
                                o49Var2.f = tL_quickReply2.count;
                                o49Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((o49) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(o49Var2);
                                p49Var3.a(o49Var2.b);
                            }
                            p49Var3.l();
                            lq7.f(i7).k(lq7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: m49
            public final /* synthetic */ p49 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                o49 o49Var;
                byte b32 = b;
                p49 p49Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = p49Var.a;
                        o49 c = p49Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            p49Var.b.remove(c);
                            p49Var.a(c.b);
                            int i3 = c.a;
                            uh7 a0 = uh7.a0(i2);
                            a0.a.c(new lf7(a0, i3, (byte) 5));
                            p49Var.l();
                            lq7.f(i2).k(lq7.F1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        p49 p49Var2 = this.b;
                        int i4 = p49Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        o49 c2 = p49Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                p49Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            a77 a77Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(a77Var != null ? a77Var.e1() : c2.d)) && c2.e != null) {
                                p49Var2.l();
                                lq7.f(i4).k(lq7.F1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = wec.h(i4).e();
                                uh7 a02 = uh7.a0(i4);
                                a02.a.c(new n49(p49Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = p49Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    o49Var = null;
                                } else if (((o49) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    o49Var = (o49) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (o49Var == null) {
                                o49Var = new o49();
                            }
                            o49Var.a = tL_quickReply.shortcut_id;
                            o49Var.b = tL_quickReply.shortcut;
                            o49Var.f = tL_quickReply.count;
                            o49Var.c = i5;
                            o49Var.d = tL_quickReply.top_message;
                            a77 a77Var2 = o49Var.e;
                            if (a77Var2 != null && a77Var2.e1() != tL_quickReply.top_message) {
                                o49Var.e = null;
                            }
                            arrayList3.add(o49Var);
                            p49Var.a(o49Var.b);
                        }
                        p49Var.l();
                        lq7.f(p49Var.a).k(lq7.F1, new Object[0]);
                        break;
                    default:
                        p49 p49Var3 = this.b;
                        ArrayList arrayList5 = p49Var3.b;
                        int i7 = p49Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        o49 c3 = p49Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            a77 a77Var3 = c3.e;
                            if (a77Var3 != null && a77Var3.e1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = wec.h(i7).e();
                                uh7 a03 = uh7.a0(i7);
                                a03.a.c(new n49(p49Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            o49 o49Var2 = new o49();
                            o49Var2.a = tL_quickReply2.shortcut_id;
                            o49Var2.b = tL_quickReply2.shortcut;
                            o49Var2.f = tL_quickReply2.count;
                            o49Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((o49) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(o49Var2);
                            p49Var3.a(o49Var2.b);
                        }
                        p49Var3.l();
                        lq7.f(i7).k(lq7.F1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        o49 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new hf2((byte) 7));
        l();
        lq7.f(i2).k(lq7.F1, new Object[0]);
    }

    public final void l() {
        uh7 a0 = uh7.a0(this.a);
        a0.a.c(new c39(this, a0, (byte) 8));
    }
}

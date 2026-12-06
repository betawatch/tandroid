// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d89 {
    public static volatile d89[] g = new d89[4];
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

    public d89(int i) {
        this.a = i;
    }

    public static d89 f(int i) {
        d89 d89Var;
        d89 d89Var2 = g[i];
        if (d89Var2 != null) {
            return d89Var2;
        }
        synchronized (h[i]) {
            d89Var = g[i];
            if (d89Var == null) {
                d89[] d89VarArr = g;
                d89 d89Var3 = new d89(i);
                d89VarArr[i] = d89Var3;
                d89Var = d89Var3;
            }
        }
        return d89Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        c89 c89Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c89Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            c89Var = (c89) obj;
            if (TextUtils.equals(str, c89Var.b)) {
                break;
            }
        }
        if (c89Var != null) {
            arrayList.remove(c89Var);
            yt7.f(this.a).k(yt7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final c89 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c89 c89Var = (c89) obj;
            if (c89Var.a == j) {
                return c89Var;
            }
        }
        return null;
    }

    public final c89 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c89 c89Var = (c89) obj;
            if (TextUtils.equals(str, c89Var.b)) {
                return c89Var;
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
            if (!g(((c89) arrayList2.get(i)).b)) {
                arrayList.add((c89) arrayList2.get(i));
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
            gk7 a0 = gk7.a0(i2);
            a0.a.b(new ye7((Object) this, (Object) a0, uic.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLRPC.TL_messages_getQuickReplies tL_messages_getQuickReplies = new TLRPC.TL_messages_getQuickReplies();
        tL_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplies, new v55(this, (byte) 24));
                return;
            }
            c89 c89Var = (c89) arrayList.get(i4);
            long r = yw6.r(tL_messages_getQuickReplies.hash, c89Var.a);
            tL_messages_getQuickReplies.hash = r;
            String str = c89Var.b;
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
            long r2 = yw6.r(r, j);
            tL_messages_getQuickReplies.hash = r2;
            long r3 = yw6.r(r2, c89Var.e == null ? 0L : r0.f1());
            tL_messages_getQuickReplies.hash = r3;
            k97 k97Var = c89Var.e;
            if (k97Var == null || (message = k97Var.k) == null || (message.flags & 32768) == 0) {
                tL_messages_getQuickReplies.hash = yw6.r(r3, 0L);
            } else {
                tL_messages_getQuickReplies.hash = yw6.r(r3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new l86((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 25));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: a89
                public final /* synthetic */ d89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c89 c89Var;
                    byte b3 = b2;
                    d89 d89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = d89Var.a;
                            c89 c = d89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                d89Var.b.remove(c);
                                d89Var.a(c.b);
                                int i3 = c.a;
                                gk7 a0 = gk7.a0(i2);
                                a0.a.b(new vh7(a0, i3, (byte) 5));
                                d89Var.l();
                                yt7.f(i2).k(yt7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            d89 d89Var2 = this.b;
                            int i4 = d89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            c89 c2 = d89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    d89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                k97 k97Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(k97Var != null ? k97Var.f1() : c2.d)) && c2.e != null) {
                                    d89Var2.l();
                                    yt7.f(i4).k(yt7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = uic.h(i4).e();
                                    gk7 a02 = gk7.a0(i4);
                                    a02.a.b(new b89(d89Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = d89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        c89Var = null;
                                    } else if (((c89) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        c89Var = (c89) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (c89Var == null) {
                                    c89Var = new c89();
                                }
                                c89Var.a = tL_quickReply.shortcut_id;
                                c89Var.b = tL_quickReply.shortcut;
                                c89Var.f = tL_quickReply.count;
                                c89Var.c = i5;
                                c89Var.d = tL_quickReply.top_message;
                                k97 k97Var2 = c89Var.e;
                                if (k97Var2 != null && k97Var2.f1() != tL_quickReply.top_message) {
                                    c89Var.e = null;
                                }
                                arrayList3.add(c89Var);
                                d89Var.a(c89Var.b);
                            }
                            d89Var.l();
                            yt7.f(d89Var.a).k(yt7.H1, new Object[0]);
                            break;
                        default:
                            d89 d89Var3 = this.b;
                            ArrayList arrayList5 = d89Var3.b;
                            int i7 = d89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            c89 c3 = d89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                k97 k97Var3 = c3.e;
                                if (k97Var3 != null && k97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = uic.h(i7).e();
                                    gk7 a03 = gk7.a0(i7);
                                    a03.a.b(new b89(d89Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                c89 c89Var2 = new c89();
                                c89Var2.a = tL_quickReply2.shortcut_id;
                                c89Var2.b = tL_quickReply2.shortcut;
                                c89Var2.f = tL_quickReply2.count;
                                c89Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((c89) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(c89Var2);
                                d89Var3.a(c89Var2.b);
                            }
                            d89Var3.l();
                            yt7.f(i7).k(yt7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: a89
                public final /* synthetic */ d89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c89 c89Var;
                    byte b32 = b3;
                    d89 d89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = d89Var.a;
                            c89 c = d89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                d89Var.b.remove(c);
                                d89Var.a(c.b);
                                int i3 = c.a;
                                gk7 a0 = gk7.a0(i2);
                                a0.a.b(new vh7(a0, i3, (byte) 5));
                                d89Var.l();
                                yt7.f(i2).k(yt7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            d89 d89Var2 = this.b;
                            int i4 = d89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            c89 c2 = d89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    d89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                k97 k97Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(k97Var != null ? k97Var.f1() : c2.d)) && c2.e != null) {
                                    d89Var2.l();
                                    yt7.f(i4).k(yt7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = uic.h(i4).e();
                                    gk7 a02 = gk7.a0(i4);
                                    a02.a.b(new b89(d89Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = d89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        c89Var = null;
                                    } else if (((c89) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        c89Var = (c89) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (c89Var == null) {
                                    c89Var = new c89();
                                }
                                c89Var.a = tL_quickReply.shortcut_id;
                                c89Var.b = tL_quickReply.shortcut;
                                c89Var.f = tL_quickReply.count;
                                c89Var.c = i5;
                                c89Var.d = tL_quickReply.top_message;
                                k97 k97Var2 = c89Var.e;
                                if (k97Var2 != null && k97Var2.f1() != tL_quickReply.top_message) {
                                    c89Var.e = null;
                                }
                                arrayList3.add(c89Var);
                                d89Var.a(c89Var.b);
                            }
                            d89Var.l();
                            yt7.f(d89Var.a).k(yt7.H1, new Object[0]);
                            break;
                        default:
                            d89 d89Var3 = this.b;
                            ArrayList arrayList5 = d89Var3.b;
                            int i7 = d89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            c89 c3 = d89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                k97 k97Var3 = c3.e;
                                if (k97Var3 != null && k97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = uic.h(i7).e();
                                    gk7 a03 = gk7.a0(i7);
                                    a03.a.b(new b89(d89Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                c89 c89Var2 = new c89();
                                c89Var2.a = tL_quickReply2.shortcut_id;
                                c89Var2.b = tL_quickReply2.shortcut;
                                c89Var2.f = tL_quickReply2.count;
                                c89Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((c89) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(c89Var2);
                                d89Var3.a(c89Var2.b);
                            }
                            d89Var3.l();
                            yt7.f(i7).k(yt7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: a89
                public final /* synthetic */ d89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c89 c89Var;
                    byte b32 = b4;
                    d89 d89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = d89Var.a;
                            c89 c = d89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                d89Var.b.remove(c);
                                d89Var.a(c.b);
                                int i3 = c.a;
                                gk7 a0 = gk7.a0(i2);
                                a0.a.b(new vh7(a0, i3, (byte) 5));
                                d89Var.l();
                                yt7.f(i2).k(yt7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            d89 d89Var2 = this.b;
                            int i4 = d89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            c89 c2 = d89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    d89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                k97 k97Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(k97Var != null ? k97Var.f1() : c2.d)) && c2.e != null) {
                                    d89Var2.l();
                                    yt7.f(i4).k(yt7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = uic.h(i4).e();
                                    gk7 a02 = gk7.a0(i4);
                                    a02.a.b(new b89(d89Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = d89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        c89Var = null;
                                    } else if (((c89) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        c89Var = (c89) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (c89Var == null) {
                                    c89Var = new c89();
                                }
                                c89Var.a = tL_quickReply.shortcut_id;
                                c89Var.b = tL_quickReply.shortcut;
                                c89Var.f = tL_quickReply.count;
                                c89Var.c = i5;
                                c89Var.d = tL_quickReply.top_message;
                                k97 k97Var2 = c89Var.e;
                                if (k97Var2 != null && k97Var2.f1() != tL_quickReply.top_message) {
                                    c89Var.e = null;
                                }
                                arrayList3.add(c89Var);
                                d89Var.a(c89Var.b);
                            }
                            d89Var.l();
                            yt7.f(d89Var.a).k(yt7.H1, new Object[0]);
                            break;
                        default:
                            d89 d89Var3 = this.b;
                            ArrayList arrayList5 = d89Var3.b;
                            int i7 = d89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            c89 c3 = d89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                k97 k97Var3 = c3.e;
                                if (k97Var3 != null && k97Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = uic.h(i7).e();
                                    gk7 a03 = gk7.a0(i7);
                                    a03.a.b(new b89(d89Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                c89 c89Var2 = new c89();
                                c89Var2.a = tL_quickReply2.shortcut_id;
                                c89Var2.b = tL_quickReply2.shortcut;
                                c89Var2.f = tL_quickReply2.count;
                                c89Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((c89) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(c89Var2);
                                d89Var3.a(c89Var2.b);
                            }
                            d89Var3.l();
                            yt7.f(i7).k(yt7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: a89
            public final /* synthetic */ d89 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c89 c89Var;
                byte b32 = b;
                d89 d89Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = d89Var.a;
                        c89 c = d89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            d89Var.b.remove(c);
                            d89Var.a(c.b);
                            int i3 = c.a;
                            gk7 a0 = gk7.a0(i2);
                            a0.a.b(new vh7(a0, i3, (byte) 5));
                            d89Var.l();
                            yt7.f(i2).k(yt7.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        d89 d89Var2 = this.b;
                        int i4 = d89Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        c89 c2 = d89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                d89Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            k97 k97Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(k97Var != null ? k97Var.f1() : c2.d)) && c2.e != null) {
                                d89Var2.l();
                                yt7.f(i4).k(yt7.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = uic.h(i4).e();
                                gk7 a02 = gk7.a0(i4);
                                a02.a.b(new b89(d89Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = d89Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    c89Var = null;
                                } else if (((c89) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    c89Var = (c89) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (c89Var == null) {
                                c89Var = new c89();
                            }
                            c89Var.a = tL_quickReply.shortcut_id;
                            c89Var.b = tL_quickReply.shortcut;
                            c89Var.f = tL_quickReply.count;
                            c89Var.c = i5;
                            c89Var.d = tL_quickReply.top_message;
                            k97 k97Var2 = c89Var.e;
                            if (k97Var2 != null && k97Var2.f1() != tL_quickReply.top_message) {
                                c89Var.e = null;
                            }
                            arrayList3.add(c89Var);
                            d89Var.a(c89Var.b);
                        }
                        d89Var.l();
                        yt7.f(d89Var.a).k(yt7.H1, new Object[0]);
                        break;
                    default:
                        d89 d89Var3 = this.b;
                        ArrayList arrayList5 = d89Var3.b;
                        int i7 = d89Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        c89 c3 = d89Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            k97 k97Var3 = c3.e;
                            if (k97Var3 != null && k97Var3.f1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = uic.h(i7).e();
                                gk7 a03 = gk7.a0(i7);
                                a03.a.b(new b89(d89Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            c89 c89Var2 = new c89();
                            c89Var2.a = tL_quickReply2.shortcut_id;
                            c89Var2.b = tL_quickReply2.shortcut;
                            c89Var2.f = tL_quickReply2.count;
                            c89Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((c89) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(c89Var2);
                            d89Var3.a(c89Var2.b);
                        }
                        d89Var3.l();
                        yt7.f(i7).k(yt7.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        c89 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new sg2((byte) 7));
        l();
        yt7.f(i2).k(yt7.H1, new Object[0]);
    }

    public final void l() {
        gk7 a0 = gk7.a0(this.a);
        a0.a.b(new zy8(this, a0, (byte) 19));
    }
}

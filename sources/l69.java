// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class l69 {
    public static volatile l69[] g = new l69[4];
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

    public l69(int i) {
        this.a = i;
    }

    public static l69 f(int i) {
        l69 l69Var;
        l69 l69Var2 = g[i];
        if (l69Var2 != null) {
            return l69Var2;
        }
        synchronized (h[i]) {
            l69Var = g[i];
            if (l69Var == null) {
                l69[] l69VarArr = g;
                l69 l69Var3 = new l69(i);
                l69VarArr[i] = l69Var3;
                l69Var = l69Var3;
            }
        }
        return l69Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        k69 k69Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                k69Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            k69Var = (k69) obj;
            if (TextUtils.equals(str, k69Var.b)) {
                break;
            }
        }
        if (k69Var != null) {
            arrayList.remove(k69Var);
            es7.f(this.a).k(es7.F1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final k69 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k69 k69Var = (k69) obj;
            if (k69Var.a == j) {
                return k69Var;
            }
        }
        return null;
    }

    public final k69 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k69 k69Var = (k69) obj;
            if (TextUtils.equals(str, k69Var.b)) {
                return k69Var;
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
            if (!g(((k69) arrayList2.get(i)).b)) {
                arrayList.add((k69) arrayList2.get(i));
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
            pj7 a0 = pj7.a0(i2);
            a0.a.c(new fe7((Object) this, (Object) a0, ygc.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLRPC.TL_messages_getQuickReplies tL_messages_getQuickReplies = new TLRPC.TL_messages_getQuickReplies();
        tL_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplies, new g55(this, (byte) 23));
                return;
            }
            k69 k69Var = (k69) arrayList.get(i4);
            long r = hw6.r(tL_messages_getQuickReplies.hash, k69Var.a);
            tL_messages_getQuickReplies.hash = r;
            String str = k69Var.b;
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
            long r2 = hw6.r(r, j);
            tL_messages_getQuickReplies.hash = r2;
            long r3 = hw6.r(r2, k69Var.e == null ? 0L : r0.e1());
            tL_messages_getQuickReplies.hash = r3;
            t87 t87Var = k69Var.e;
            if (t87Var == null || (message = t87Var.k) == null || (message.flags & 32768) == 0) {
                tL_messages_getQuickReplies.hash = hw6.r(r3, 0L);
            } else {
                tL_messages_getQuickReplies.hash = hw6.r(r3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new v76((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: i69
                public final /* synthetic */ l69 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    k69 k69Var;
                    byte b3 = b2;
                    l69 l69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = l69Var.a;
                            k69 c = l69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                l69Var.b.remove(c);
                                l69Var.a(c.b);
                                int i3 = c.a;
                                pj7 a0 = pj7.a0(i2);
                                a0.a.c(new eh7(a0, i3, (byte) 5));
                                l69Var.l();
                                es7.f(i2).k(es7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            l69 l69Var2 = this.b;
                            int i4 = l69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            k69 c2 = l69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    l69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                t87 t87Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(t87Var != null ? t87Var.e1() : c2.d)) && c2.e != null) {
                                    l69Var2.l();
                                    es7.f(i4).k(es7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = ygc.h(i4).e();
                                    pj7 a02 = pj7.a0(i4);
                                    a02.a.c(new j69(l69Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = l69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        k69Var = null;
                                    } else if (((k69) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        k69Var = (k69) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (k69Var == null) {
                                    k69Var = new k69();
                                }
                                k69Var.a = tL_quickReply.shortcut_id;
                                k69Var.b = tL_quickReply.shortcut;
                                k69Var.f = tL_quickReply.count;
                                k69Var.c = i5;
                                k69Var.d = tL_quickReply.top_message;
                                t87 t87Var2 = k69Var.e;
                                if (t87Var2 != null && t87Var2.e1() != tL_quickReply.top_message) {
                                    k69Var.e = null;
                                }
                                arrayList3.add(k69Var);
                                l69Var.a(k69Var.b);
                            }
                            l69Var.l();
                            es7.f(l69Var.a).k(es7.F1, new Object[0]);
                            break;
                        default:
                            l69 l69Var3 = this.b;
                            ArrayList arrayList5 = l69Var3.b;
                            int i7 = l69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            k69 c3 = l69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                t87 t87Var3 = c3.e;
                                if (t87Var3 != null && t87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ygc.h(i7).e();
                                    pj7 a03 = pj7.a0(i7);
                                    a03.a.c(new j69(l69Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                k69 k69Var2 = new k69();
                                k69Var2.a = tL_quickReply2.shortcut_id;
                                k69Var2.b = tL_quickReply2.shortcut;
                                k69Var2.f = tL_quickReply2.count;
                                k69Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((k69) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(k69Var2);
                                l69Var3.a(k69Var2.b);
                            }
                            l69Var3.l();
                            es7.f(i7).k(es7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: i69
                public final /* synthetic */ l69 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    k69 k69Var;
                    byte b32 = b3;
                    l69 l69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = l69Var.a;
                            k69 c = l69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                l69Var.b.remove(c);
                                l69Var.a(c.b);
                                int i3 = c.a;
                                pj7 a0 = pj7.a0(i2);
                                a0.a.c(new eh7(a0, i3, (byte) 5));
                                l69Var.l();
                                es7.f(i2).k(es7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            l69 l69Var2 = this.b;
                            int i4 = l69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            k69 c2 = l69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    l69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                t87 t87Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(t87Var != null ? t87Var.e1() : c2.d)) && c2.e != null) {
                                    l69Var2.l();
                                    es7.f(i4).k(es7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = ygc.h(i4).e();
                                    pj7 a02 = pj7.a0(i4);
                                    a02.a.c(new j69(l69Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = l69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        k69Var = null;
                                    } else if (((k69) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        k69Var = (k69) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (k69Var == null) {
                                    k69Var = new k69();
                                }
                                k69Var.a = tL_quickReply.shortcut_id;
                                k69Var.b = tL_quickReply.shortcut;
                                k69Var.f = tL_quickReply.count;
                                k69Var.c = i5;
                                k69Var.d = tL_quickReply.top_message;
                                t87 t87Var2 = k69Var.e;
                                if (t87Var2 != null && t87Var2.e1() != tL_quickReply.top_message) {
                                    k69Var.e = null;
                                }
                                arrayList3.add(k69Var);
                                l69Var.a(k69Var.b);
                            }
                            l69Var.l();
                            es7.f(l69Var.a).k(es7.F1, new Object[0]);
                            break;
                        default:
                            l69 l69Var3 = this.b;
                            ArrayList arrayList5 = l69Var3.b;
                            int i7 = l69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            k69 c3 = l69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                t87 t87Var3 = c3.e;
                                if (t87Var3 != null && t87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ygc.h(i7).e();
                                    pj7 a03 = pj7.a0(i7);
                                    a03.a.c(new j69(l69Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                k69 k69Var2 = new k69();
                                k69Var2.a = tL_quickReply2.shortcut_id;
                                k69Var2.b = tL_quickReply2.shortcut;
                                k69Var2.f = tL_quickReply2.count;
                                k69Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((k69) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(k69Var2);
                                l69Var3.a(k69Var2.b);
                            }
                            l69Var3.l();
                            es7.f(i7).k(es7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: i69
                public final /* synthetic */ l69 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    k69 k69Var;
                    byte b32 = b4;
                    l69 l69Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = l69Var.a;
                            k69 c = l69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                l69Var.b.remove(c);
                                l69Var.a(c.b);
                                int i3 = c.a;
                                pj7 a0 = pj7.a0(i2);
                                a0.a.c(new eh7(a0, i3, (byte) 5));
                                l69Var.l();
                                es7.f(i2).k(es7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            l69 l69Var2 = this.b;
                            int i4 = l69Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            k69 c2 = l69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    l69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                t87 t87Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(t87Var != null ? t87Var.e1() : c2.d)) && c2.e != null) {
                                    l69Var2.l();
                                    es7.f(i4).k(es7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = ygc.h(i4).e();
                                    pj7 a02 = pj7.a0(i4);
                                    a02.a.c(new j69(l69Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = l69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        k69Var = null;
                                    } else if (((k69) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        k69Var = (k69) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (k69Var == null) {
                                    k69Var = new k69();
                                }
                                k69Var.a = tL_quickReply.shortcut_id;
                                k69Var.b = tL_quickReply.shortcut;
                                k69Var.f = tL_quickReply.count;
                                k69Var.c = i5;
                                k69Var.d = tL_quickReply.top_message;
                                t87 t87Var2 = k69Var.e;
                                if (t87Var2 != null && t87Var2.e1() != tL_quickReply.top_message) {
                                    k69Var.e = null;
                                }
                                arrayList3.add(k69Var);
                                l69Var.a(k69Var.b);
                            }
                            l69Var.l();
                            es7.f(l69Var.a).k(es7.F1, new Object[0]);
                            break;
                        default:
                            l69 l69Var3 = this.b;
                            ArrayList arrayList5 = l69Var3.b;
                            int i7 = l69Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            k69 c3 = l69Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                t87 t87Var3 = c3.e;
                                if (t87Var3 != null && t87Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ygc.h(i7).e();
                                    pj7 a03 = pj7.a0(i7);
                                    a03.a.c(new j69(l69Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                k69 k69Var2 = new k69();
                                k69Var2.a = tL_quickReply2.shortcut_id;
                                k69Var2.b = tL_quickReply2.shortcut;
                                k69Var2.f = tL_quickReply2.count;
                                k69Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((k69) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(k69Var2);
                                l69Var3.a(k69Var2.b);
                            }
                            l69Var3.l();
                            es7.f(i7).k(es7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: i69
            public final /* synthetic */ l69 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                k69 k69Var;
                byte b32 = b;
                l69 l69Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = l69Var.a;
                        k69 c = l69Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            l69Var.b.remove(c);
                            l69Var.a(c.b);
                            int i3 = c.a;
                            pj7 a0 = pj7.a0(i2);
                            a0.a.c(new eh7(a0, i3, (byte) 5));
                            l69Var.l();
                            es7.f(i2).k(es7.F1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        l69 l69Var2 = this.b;
                        int i4 = l69Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        k69 c2 = l69Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                l69Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            t87 t87Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(t87Var != null ? t87Var.e1() : c2.d)) && c2.e != null) {
                                l69Var2.l();
                                es7.f(i4).k(es7.F1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = ygc.h(i4).e();
                                pj7 a02 = pj7.a0(i4);
                                a02.a.c(new j69(l69Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = l69Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    k69Var = null;
                                } else if (((k69) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    k69Var = (k69) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (k69Var == null) {
                                k69Var = new k69();
                            }
                            k69Var.a = tL_quickReply.shortcut_id;
                            k69Var.b = tL_quickReply.shortcut;
                            k69Var.f = tL_quickReply.count;
                            k69Var.c = i5;
                            k69Var.d = tL_quickReply.top_message;
                            t87 t87Var2 = k69Var.e;
                            if (t87Var2 != null && t87Var2.e1() != tL_quickReply.top_message) {
                                k69Var.e = null;
                            }
                            arrayList3.add(k69Var);
                            l69Var.a(k69Var.b);
                        }
                        l69Var.l();
                        es7.f(l69Var.a).k(es7.F1, new Object[0]);
                        break;
                    default:
                        l69 l69Var3 = this.b;
                        ArrayList arrayList5 = l69Var3.b;
                        int i7 = l69Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        k69 c3 = l69Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            t87 t87Var3 = c3.e;
                            if (t87Var3 != null && t87Var3.e1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = ygc.h(i7).e();
                                pj7 a03 = pj7.a0(i7);
                                a03.a.c(new j69(l69Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            k69 k69Var2 = new k69();
                            k69Var2.a = tL_quickReply2.shortcut_id;
                            k69Var2.b = tL_quickReply2.shortcut;
                            k69Var2.f = tL_quickReply2.count;
                            k69Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((k69) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(k69Var2);
                            l69Var3.a(k69Var2.b);
                        }
                        l69Var3.l();
                        es7.f(i7).k(es7.F1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        k69 c = c(i);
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
        es7.f(i2).k(es7.F1, new Object[0]);
    }

    public final void l() {
        pj7 a0 = pj7.a0(this.a);
        a0.a.c(new s49(this, a0, (byte) 9));
    }
}

// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bh9 {
    public static volatile bh9[] g = new bh9[4];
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

    public bh9(int i) {
        this.a = i;
    }

    public static bh9 f(int i) {
        bh9 bh9Var;
        bh9 bh9Var2 = g[i];
        if (bh9Var2 != null) {
            return bh9Var2;
        }
        synchronized (h[i]) {
            bh9Var = g[i];
            if (bh9Var == null) {
                bh9[] bh9VarArr = g;
                bh9 bh9Var3 = new bh9(i);
                bh9VarArr[i] = bh9Var3;
                bh9Var = bh9Var3;
            }
        }
        return bh9Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        ah9 ah9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ah9Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            ah9Var = (ah9) obj;
            if (TextUtils.equals(str, ah9Var.b)) {
                break;
            }
        }
        if (ah9Var != null) {
            arrayList.remove(ah9Var);
            v18.f(this.a).k(v18.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final ah9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ah9 ah9Var = (ah9) obj;
            if (ah9Var.a == j) {
                return ah9Var;
            }
        }
        return null;
    }

    public final ah9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ah9 ah9Var = (ah9) obj;
            if (TextUtils.equals(str, ah9Var.b)) {
                return ah9Var;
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
            if (!g(((ah9) arrayList2.get(i)).b)) {
                arrayList.add((ah9) arrayList2.get(i));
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
            sr7 a0 = sr7.a0(i2);
            a0.a.b(new jm7((Object) this, (Object) a0, ztc.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLRPC.TL_messages_getQuickReplies tL_messages_getQuickReplies = new TLRPC.TL_messages_getQuickReplies();
        tL_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplies, new ic5(this, (byte) 24));
                return;
            }
            ah9 ah9Var = (ah9) arrayList.get(i4);
            long r = l47.r(tL_messages_getQuickReplies.hash, ah9Var.a);
            tL_messages_getQuickReplies.hash = r;
            String str = ah9Var.b;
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
            long r2 = l47.r(r, j);
            tL_messages_getQuickReplies.hash = r2;
            long r3 = l47.r(r2, ah9Var.e == null ? 0L : r0.f1());
            tL_messages_getQuickReplies.hash = r3;
            ug7 ug7Var = ah9Var.e;
            if (ug7Var == null || (message = ug7Var.k) == null || (message.flags & 32768) == 0) {
                tL_messages_getQuickReplies.hash = l47.r(r3, 0L);
            } else {
                tL_messages_getQuickReplies.hash = l47.r(r3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new uf6((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 26));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: yg9
                public final /* synthetic */ bh9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ah9 ah9Var;
                    byte b3 = b2;
                    bh9 bh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = bh9Var.a;
                            ah9 c = bh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bh9Var.b.remove(c);
                                bh9Var.a(c.b);
                                int i3 = c.a;
                                sr7 a0 = sr7.a0(i2);
                                a0.a.b(new lp7(a0, i3, (byte) 5));
                                bh9Var.l();
                                v18.f(i2).k(v18.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            bh9 bh9Var2 = this.b;
                            int i4 = bh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ah9 c2 = bh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ug7 ug7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(ug7Var != null ? ug7Var.f1() : c2.d)) && c2.e != null) {
                                    bh9Var2.l();
                                    v18.f(i4).k(v18.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = ztc.h(i4).e();
                                    sr7 a02 = sr7.a0(i4);
                                    a02.a.b(new zg9(bh9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ah9Var = null;
                                    } else if (((ah9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        ah9Var = (ah9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ah9Var == null) {
                                    ah9Var = new ah9();
                                }
                                ah9Var.a = tL_quickReply.shortcut_id;
                                ah9Var.b = tL_quickReply.shortcut;
                                ah9Var.f = tL_quickReply.count;
                                ah9Var.c = i5;
                                ah9Var.d = tL_quickReply.top_message;
                                ug7 ug7Var2 = ah9Var.e;
                                if (ug7Var2 != null && ug7Var2.f1() != tL_quickReply.top_message) {
                                    ah9Var.e = null;
                                }
                                arrayList3.add(ah9Var);
                                bh9Var.a(ah9Var.b);
                            }
                            bh9Var.l();
                            v18.f(bh9Var.a).k(v18.H1, new Object[0]);
                            break;
                        default:
                            bh9 bh9Var3 = this.b;
                            ArrayList arrayList5 = bh9Var3.b;
                            int i7 = bh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ah9 c3 = bh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ug7 ug7Var3 = c3.e;
                                if (ug7Var3 != null && ug7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ztc.h(i7).e();
                                    sr7 a03 = sr7.a0(i7);
                                    a03.a.b(new zg9(bh9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ah9 ah9Var2 = new ah9();
                                ah9Var2.a = tL_quickReply2.shortcut_id;
                                ah9Var2.b = tL_quickReply2.shortcut;
                                ah9Var2.f = tL_quickReply2.count;
                                ah9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ah9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ah9Var2);
                                bh9Var3.a(ah9Var2.b);
                            }
                            bh9Var3.l();
                            v18.f(i7).k(v18.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: yg9
                public final /* synthetic */ bh9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ah9 ah9Var;
                    byte b32 = b3;
                    bh9 bh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = bh9Var.a;
                            ah9 c = bh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bh9Var.b.remove(c);
                                bh9Var.a(c.b);
                                int i3 = c.a;
                                sr7 a0 = sr7.a0(i2);
                                a0.a.b(new lp7(a0, i3, (byte) 5));
                                bh9Var.l();
                                v18.f(i2).k(v18.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            bh9 bh9Var2 = this.b;
                            int i4 = bh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ah9 c2 = bh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ug7 ug7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(ug7Var != null ? ug7Var.f1() : c2.d)) && c2.e != null) {
                                    bh9Var2.l();
                                    v18.f(i4).k(v18.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = ztc.h(i4).e();
                                    sr7 a02 = sr7.a0(i4);
                                    a02.a.b(new zg9(bh9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ah9Var = null;
                                    } else if (((ah9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        ah9Var = (ah9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ah9Var == null) {
                                    ah9Var = new ah9();
                                }
                                ah9Var.a = tL_quickReply.shortcut_id;
                                ah9Var.b = tL_quickReply.shortcut;
                                ah9Var.f = tL_quickReply.count;
                                ah9Var.c = i5;
                                ah9Var.d = tL_quickReply.top_message;
                                ug7 ug7Var2 = ah9Var.e;
                                if (ug7Var2 != null && ug7Var2.f1() != tL_quickReply.top_message) {
                                    ah9Var.e = null;
                                }
                                arrayList3.add(ah9Var);
                                bh9Var.a(ah9Var.b);
                            }
                            bh9Var.l();
                            v18.f(bh9Var.a).k(v18.H1, new Object[0]);
                            break;
                        default:
                            bh9 bh9Var3 = this.b;
                            ArrayList arrayList5 = bh9Var3.b;
                            int i7 = bh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ah9 c3 = bh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ug7 ug7Var3 = c3.e;
                                if (ug7Var3 != null && ug7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ztc.h(i7).e();
                                    sr7 a03 = sr7.a0(i7);
                                    a03.a.b(new zg9(bh9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ah9 ah9Var2 = new ah9();
                                ah9Var2.a = tL_quickReply2.shortcut_id;
                                ah9Var2.b = tL_quickReply2.shortcut;
                                ah9Var2.f = tL_quickReply2.count;
                                ah9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ah9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ah9Var2);
                                bh9Var3.a(ah9Var2.b);
                            }
                            bh9Var3.l();
                            v18.f(i7).k(v18.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: yg9
                public final /* synthetic */ bh9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ah9 ah9Var;
                    byte b32 = b4;
                    bh9 bh9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = bh9Var.a;
                            ah9 c = bh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bh9Var.b.remove(c);
                                bh9Var.a(c.b);
                                int i3 = c.a;
                                sr7 a0 = sr7.a0(i2);
                                a0.a.b(new lp7(a0, i3, (byte) 5));
                                bh9Var.l();
                                v18.f(i2).k(v18.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            bh9 bh9Var2 = this.b;
                            int i4 = bh9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ah9 c2 = bh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ug7 ug7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(ug7Var != null ? ug7Var.f1() : c2.d)) && c2.e != null) {
                                    bh9Var2.l();
                                    v18.f(i4).k(v18.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = ztc.h(i4).e();
                                    sr7 a02 = sr7.a0(i4);
                                    a02.a.b(new zg9(bh9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ah9Var = null;
                                    } else if (((ah9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        ah9Var = (ah9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ah9Var == null) {
                                    ah9Var = new ah9();
                                }
                                ah9Var.a = tL_quickReply.shortcut_id;
                                ah9Var.b = tL_quickReply.shortcut;
                                ah9Var.f = tL_quickReply.count;
                                ah9Var.c = i5;
                                ah9Var.d = tL_quickReply.top_message;
                                ug7 ug7Var2 = ah9Var.e;
                                if (ug7Var2 != null && ug7Var2.f1() != tL_quickReply.top_message) {
                                    ah9Var.e = null;
                                }
                                arrayList3.add(ah9Var);
                                bh9Var.a(ah9Var.b);
                            }
                            bh9Var.l();
                            v18.f(bh9Var.a).k(v18.H1, new Object[0]);
                            break;
                        default:
                            bh9 bh9Var3 = this.b;
                            ArrayList arrayList5 = bh9Var3.b;
                            int i7 = bh9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ah9 c3 = bh9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ug7 ug7Var3 = c3.e;
                                if (ug7Var3 != null && ug7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ztc.h(i7).e();
                                    sr7 a03 = sr7.a0(i7);
                                    a03.a.b(new zg9(bh9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ah9 ah9Var2 = new ah9();
                                ah9Var2.a = tL_quickReply2.shortcut_id;
                                ah9Var2.b = tL_quickReply2.shortcut;
                                ah9Var2.f = tL_quickReply2.count;
                                ah9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ah9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ah9Var2);
                                bh9Var3.a(ah9Var2.b);
                            }
                            bh9Var3.l();
                            v18.f(i7).k(v18.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: yg9
            public final /* synthetic */ bh9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ah9 ah9Var;
                byte b32 = b;
                bh9 bh9Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = bh9Var.a;
                        ah9 c = bh9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            bh9Var.b.remove(c);
                            bh9Var.a(c.b);
                            int i3 = c.a;
                            sr7 a0 = sr7.a0(i2);
                            a0.a.b(new lp7(a0, i3, (byte) 5));
                            bh9Var.l();
                            v18.f(i2).k(v18.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        bh9 bh9Var2 = this.b;
                        int i4 = bh9Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        ah9 c2 = bh9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                bh9Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            ug7 ug7Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(ug7Var != null ? ug7Var.f1() : c2.d)) && c2.e != null) {
                                bh9Var2.l();
                                v18.f(i4).k(v18.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = ztc.h(i4).e();
                                sr7 a02 = sr7.a0(i4);
                                a02.a.b(new zg9(bh9Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = bh9Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    ah9Var = null;
                                } else if (((ah9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    ah9Var = (ah9) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (ah9Var == null) {
                                ah9Var = new ah9();
                            }
                            ah9Var.a = tL_quickReply.shortcut_id;
                            ah9Var.b = tL_quickReply.shortcut;
                            ah9Var.f = tL_quickReply.count;
                            ah9Var.c = i5;
                            ah9Var.d = tL_quickReply.top_message;
                            ug7 ug7Var2 = ah9Var.e;
                            if (ug7Var2 != null && ug7Var2.f1() != tL_quickReply.top_message) {
                                ah9Var.e = null;
                            }
                            arrayList3.add(ah9Var);
                            bh9Var.a(ah9Var.b);
                        }
                        bh9Var.l();
                        v18.f(bh9Var.a).k(v18.H1, new Object[0]);
                        break;
                    default:
                        bh9 bh9Var3 = this.b;
                        ArrayList arrayList5 = bh9Var3.b;
                        int i7 = bh9Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        ah9 c3 = bh9Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            ug7 ug7Var3 = c3.e;
                            if (ug7Var3 != null && ug7Var3.f1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = ztc.h(i7).e();
                                sr7 a03 = sr7.a0(i7);
                                a03.a.b(new zg9(bh9Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            ah9 ah9Var2 = new ah9();
                            ah9Var2.a = tL_quickReply2.shortcut_id;
                            ah9Var2.b = tL_quickReply2.shortcut;
                            ah9Var2.f = tL_quickReply2.count;
                            ah9Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((ah9) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(ah9Var2);
                            bh9Var3.a(ah9Var2.b);
                        }
                        bh9Var3.l();
                        v18.f(i7).k(v18.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        ah9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new hi2((byte) 7));
        l();
        v18.f(i2).k(v18.H1, new Object[0]);
    }

    public final void l() {
        sr7 a0 = sr7.a0(this.a);
        a0.a.b(new of9(this, a0, (byte) 6));
    }
}

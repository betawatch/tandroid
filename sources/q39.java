// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q39 {
    public static volatile q39[] g = new q39[4];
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

    public q39(int i) {
        this.a = i;
    }

    public static q39 f(int i) {
        q39 q39Var;
        q39 q39Var2 = g[i];
        if (q39Var2 != null) {
            return q39Var2;
        }
        synchronized (h[i]) {
            q39Var = g[i];
            if (q39Var == null) {
                q39[] q39VarArr = g;
                q39 q39Var3 = new q39(i);
                q39VarArr[i] = q39Var3;
                q39Var = q39Var3;
            }
        }
        return q39Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        p39 p39Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                p39Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            p39Var = (p39) obj;
            if (TextUtils.equals(str, p39Var.b)) {
                break;
            }
        }
        if (p39Var != null) {
            arrayList.remove(p39Var);
            op7.f(this.a).k(op7.F1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final p39 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p39 p39Var = (p39) obj;
            if (p39Var.a == j) {
                return p39Var;
            }
        }
        return null;
    }

    public final p39 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p39 p39Var = (p39) obj;
            if (TextUtils.equals(str, p39Var.b)) {
                return p39Var;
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
            if (!g(((p39) arrayList2.get(i)).b)) {
                arrayList.add((p39) arrayList2.get(i));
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
            nh7 a0 = nh7.a0(i2);
            a0.a.c(new gc7((Object) this, (Object) a0, aec.h(i2).e(), (Object) runnable, (byte) 29));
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
            p39 p39Var = (p39) arrayList.get(i4);
            long r = iu6.r(tL_messages_getQuickReplies.hash, p39Var.a);
            tL_messages_getQuickReplies.hash = r;
            String str = p39Var.b;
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
            long r2 = iu6.r(r, j);
            tL_messages_getQuickReplies.hash = r2;
            long r3 = iu6.r(r2, p39Var.e == null ? 0L : r0.e1());
            tL_messages_getQuickReplies.hash = r3;
            s67 s67Var = p39Var.e;
            if (s67Var == null || (message = s67Var.k) == null || (message.flags & 32768) == 0) {
                tL_messages_getQuickReplies.hash = iu6.r(r3, 0L);
            } else {
                tL_messages_getQuickReplies.hash = iu6.r(r3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new v56((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: n39
                public final /* synthetic */ q39 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    p39 p39Var;
                    byte b3 = b2;
                    q39 q39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = q39Var.a;
                            p39 c = q39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                q39Var.b.remove(c);
                                q39Var.a(c.b);
                                int i3 = c.a;
                                nh7 a0 = nh7.a0(i2);
                                a0.a.c(new ff7(a0, i3, (byte) 5));
                                q39Var.l();
                                op7.f(i2).k(op7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            q39 q39Var2 = this.b;
                            int i4 = q39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            p39 c2 = q39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s67 s67Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(s67Var != null ? s67Var.e1() : c2.d)) && c2.e != null) {
                                    q39Var2.l();
                                    op7.f(i4).k(op7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = aec.h(i4).e();
                                    nh7 a02 = nh7.a0(i4);
                                    a02.a.c(new o39(q39Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = q39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        p39Var = null;
                                    } else if (((p39) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        p39Var = (p39) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (p39Var == null) {
                                    p39Var = new p39();
                                }
                                p39Var.a = tL_quickReply.shortcut_id;
                                p39Var.b = tL_quickReply.shortcut;
                                p39Var.f = tL_quickReply.count;
                                p39Var.c = i5;
                                p39Var.d = tL_quickReply.top_message;
                                s67 s67Var2 = p39Var.e;
                                if (s67Var2 != null && s67Var2.e1() != tL_quickReply.top_message) {
                                    p39Var.e = null;
                                }
                                arrayList3.add(p39Var);
                                q39Var.a(p39Var.b);
                            }
                            q39Var.l();
                            op7.f(q39Var.a).k(op7.F1, new Object[0]);
                            break;
                        default:
                            q39 q39Var3 = this.b;
                            ArrayList arrayList5 = q39Var3.b;
                            int i7 = q39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            p39 c3 = q39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s67 s67Var3 = c3.e;
                                if (s67Var3 != null && s67Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = aec.h(i7).e();
                                    nh7 a03 = nh7.a0(i7);
                                    a03.a.c(new o39(q39Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                p39 p39Var2 = new p39();
                                p39Var2.a = tL_quickReply2.shortcut_id;
                                p39Var2.b = tL_quickReply2.shortcut;
                                p39Var2.f = tL_quickReply2.count;
                                p39Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((p39) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(p39Var2);
                                q39Var3.a(p39Var2.b);
                            }
                            q39Var3.l();
                            op7.f(i7).k(op7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: n39
                public final /* synthetic */ q39 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    p39 p39Var;
                    byte b32 = b3;
                    q39 q39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = q39Var.a;
                            p39 c = q39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                q39Var.b.remove(c);
                                q39Var.a(c.b);
                                int i3 = c.a;
                                nh7 a0 = nh7.a0(i2);
                                a0.a.c(new ff7(a0, i3, (byte) 5));
                                q39Var.l();
                                op7.f(i2).k(op7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            q39 q39Var2 = this.b;
                            int i4 = q39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            p39 c2 = q39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s67 s67Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(s67Var != null ? s67Var.e1() : c2.d)) && c2.e != null) {
                                    q39Var2.l();
                                    op7.f(i4).k(op7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = aec.h(i4).e();
                                    nh7 a02 = nh7.a0(i4);
                                    a02.a.c(new o39(q39Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = q39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        p39Var = null;
                                    } else if (((p39) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        p39Var = (p39) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (p39Var == null) {
                                    p39Var = new p39();
                                }
                                p39Var.a = tL_quickReply.shortcut_id;
                                p39Var.b = tL_quickReply.shortcut;
                                p39Var.f = tL_quickReply.count;
                                p39Var.c = i5;
                                p39Var.d = tL_quickReply.top_message;
                                s67 s67Var2 = p39Var.e;
                                if (s67Var2 != null && s67Var2.e1() != tL_quickReply.top_message) {
                                    p39Var.e = null;
                                }
                                arrayList3.add(p39Var);
                                q39Var.a(p39Var.b);
                            }
                            q39Var.l();
                            op7.f(q39Var.a).k(op7.F1, new Object[0]);
                            break;
                        default:
                            q39 q39Var3 = this.b;
                            ArrayList arrayList5 = q39Var3.b;
                            int i7 = q39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            p39 c3 = q39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s67 s67Var3 = c3.e;
                                if (s67Var3 != null && s67Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = aec.h(i7).e();
                                    nh7 a03 = nh7.a0(i7);
                                    a03.a.c(new o39(q39Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                p39 p39Var2 = new p39();
                                p39Var2.a = tL_quickReply2.shortcut_id;
                                p39Var2.b = tL_quickReply2.shortcut;
                                p39Var2.f = tL_quickReply2.count;
                                p39Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((p39) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(p39Var2);
                                q39Var3.a(p39Var2.b);
                            }
                            q39Var3.l();
                            op7.f(i7).k(op7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: n39
                public final /* synthetic */ q39 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    p39 p39Var;
                    byte b32 = b4;
                    q39 q39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = q39Var.a;
                            p39 c = q39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                q39Var.b.remove(c);
                                q39Var.a(c.b);
                                int i3 = c.a;
                                nh7 a0 = nh7.a0(i2);
                                a0.a.c(new ff7(a0, i3, (byte) 5));
                                q39Var.l();
                                op7.f(i2).k(op7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            q39 q39Var2 = this.b;
                            int i4 = q39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            p39 c2 = q39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                s67 s67Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(s67Var != null ? s67Var.e1() : c2.d)) && c2.e != null) {
                                    q39Var2.l();
                                    op7.f(i4).k(op7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = aec.h(i4).e();
                                    nh7 a02 = nh7.a0(i4);
                                    a02.a.c(new o39(q39Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = q39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        p39Var = null;
                                    } else if (((p39) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        p39Var = (p39) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (p39Var == null) {
                                    p39Var = new p39();
                                }
                                p39Var.a = tL_quickReply.shortcut_id;
                                p39Var.b = tL_quickReply.shortcut;
                                p39Var.f = tL_quickReply.count;
                                p39Var.c = i5;
                                p39Var.d = tL_quickReply.top_message;
                                s67 s67Var2 = p39Var.e;
                                if (s67Var2 != null && s67Var2.e1() != tL_quickReply.top_message) {
                                    p39Var.e = null;
                                }
                                arrayList3.add(p39Var);
                                q39Var.a(p39Var.b);
                            }
                            q39Var.l();
                            op7.f(q39Var.a).k(op7.F1, new Object[0]);
                            break;
                        default:
                            q39 q39Var3 = this.b;
                            ArrayList arrayList5 = q39Var3.b;
                            int i7 = q39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            p39 c3 = q39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                s67 s67Var3 = c3.e;
                                if (s67Var3 != null && s67Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = aec.h(i7).e();
                                    nh7 a03 = nh7.a0(i7);
                                    a03.a.c(new o39(q39Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                p39 p39Var2 = new p39();
                                p39Var2.a = tL_quickReply2.shortcut_id;
                                p39Var2.b = tL_quickReply2.shortcut;
                                p39Var2.f = tL_quickReply2.count;
                                p39Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((p39) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(p39Var2);
                                q39Var3.a(p39Var2.b);
                            }
                            q39Var3.l();
                            op7.f(i7).k(op7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: n39
            public final /* synthetic */ q39 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                p39 p39Var;
                byte b32 = b;
                q39 q39Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = q39Var.a;
                        p39 c = q39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            q39Var.b.remove(c);
                            q39Var.a(c.b);
                            int i3 = c.a;
                            nh7 a0 = nh7.a0(i2);
                            a0.a.c(new ff7(a0, i3, (byte) 5));
                            q39Var.l();
                            op7.f(i2).k(op7.F1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        q39 q39Var2 = this.b;
                        int i4 = q39Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        p39 c2 = q39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                q39Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            s67 s67Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(s67Var != null ? s67Var.e1() : c2.d)) && c2.e != null) {
                                q39Var2.l();
                                op7.f(i4).k(op7.F1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = aec.h(i4).e();
                                nh7 a02 = nh7.a0(i4);
                                a02.a.c(new o39(q39Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = q39Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    p39Var = null;
                                } else if (((p39) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    p39Var = (p39) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (p39Var == null) {
                                p39Var = new p39();
                            }
                            p39Var.a = tL_quickReply.shortcut_id;
                            p39Var.b = tL_quickReply.shortcut;
                            p39Var.f = tL_quickReply.count;
                            p39Var.c = i5;
                            p39Var.d = tL_quickReply.top_message;
                            s67 s67Var2 = p39Var.e;
                            if (s67Var2 != null && s67Var2.e1() != tL_quickReply.top_message) {
                                p39Var.e = null;
                            }
                            arrayList3.add(p39Var);
                            q39Var.a(p39Var.b);
                        }
                        q39Var.l();
                        op7.f(q39Var.a).k(op7.F1, new Object[0]);
                        break;
                    default:
                        q39 q39Var3 = this.b;
                        ArrayList arrayList5 = q39Var3.b;
                        int i7 = q39Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        p39 c3 = q39Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            s67 s67Var3 = c3.e;
                            if (s67Var3 != null && s67Var3.e1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = aec.h(i7).e();
                                nh7 a03 = nh7.a0(i7);
                                a03.a.c(new o39(q39Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            p39 p39Var2 = new p39();
                            p39Var2.a = tL_quickReply2.shortcut_id;
                            p39Var2.b = tL_quickReply2.shortcut;
                            p39Var2.f = tL_quickReply2.count;
                            p39Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((p39) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(p39Var2);
                            q39Var3.a(p39Var2.b);
                        }
                        q39Var3.l();
                        op7.f(i7).k(op7.F1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        p39 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new dg2((byte) 7));
        l();
        op7.f(i2).k(op7.F1, new Object[0]);
    }

    public final void l() {
        nh7 a0 = nh7.a0(this.a);
        a0.a.c(new d29(this, a0, (byte) 5));
    }
}

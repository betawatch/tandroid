// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i99 {
    public static volatile i99[] g = new i99[4];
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

    public i99(int i) {
        this.a = i;
    }

    public static i99 f(int i) {
        i99 i99Var;
        i99 i99Var2 = g[i];
        if (i99Var2 != null) {
            return i99Var2;
        }
        synchronized (h[i]) {
            i99Var = g[i];
            if (i99Var == null) {
                i99[] i99VarArr = g;
                i99 i99Var3 = new i99(i);
                i99VarArr[i] = i99Var3;
                i99Var = i99Var3;
            }
        }
        return i99Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        h99 h99Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                h99Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            h99Var = (h99) obj;
            if (TextUtils.equals(str, h99Var.b)) {
                break;
            }
        }
        if (h99Var != null) {
            arrayList.remove(h99Var);
            dv7.f(this.a).k(dv7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final h99 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h99 h99Var = (h99) obj;
            if (h99Var.a == j) {
                return h99Var;
            }
        }
        return null;
    }

    public final h99 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h99 h99Var = (h99) obj;
            if (TextUtils.equals(str, h99Var.b)) {
                return h99Var;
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
            if (!g(((h99) arrayList2.get(i)).b)) {
                arrayList.add((h99) arrayList2.get(i));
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
            ml7 a0 = ml7.a0(i2);
            a0.a.b(new eg7((Object) this, (Object) a0, njc.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLRPC.TL_messages_getQuickReplies tL_messages_getQuickReplies = new TLRPC.TL_messages_getQuickReplies();
        tL_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplies, new z65(this, (byte) 24));
                return;
            }
            h99 h99Var = (h99) arrayList.get(i4);
            long r = dy6.r(tL_messages_getQuickReplies.hash, h99Var.a);
            tL_messages_getQuickReplies.hash = r;
            String str = h99Var.b;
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
            long r2 = dy6.r(r, j);
            tL_messages_getQuickReplies.hash = r2;
            long r3 = dy6.r(r2, h99Var.e == null ? 0L : r0.f1());
            tL_messages_getQuickReplies.hash = r3;
            pa7 pa7Var = h99Var.e;
            if (pa7Var == null || (message = pa7Var.k) == null || (message.flags & 32768) == 0) {
                tL_messages_getQuickReplies.hash = dy6.r(r3, 0L);
            } else {
                tL_messages_getQuickReplies.hash = dy6.r(r3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new r96((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 26));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: f99
                public final /* synthetic */ i99 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    h99 h99Var;
                    byte b3 = b2;
                    i99 i99Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = i99Var.a;
                            h99 c = i99Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                i99Var.b.remove(c);
                                i99Var.a(c.b);
                                int i3 = c.a;
                                ml7 a0 = ml7.a0(i2);
                                a0.a.b(new cj7(a0, i3, (byte) 5));
                                i99Var.l();
                                dv7.f(i2).k(dv7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            i99 i99Var2 = this.b;
                            int i4 = i99Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            h99 c2 = i99Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    i99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                pa7 pa7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(pa7Var != null ? pa7Var.f1() : c2.d)) && c2.e != null) {
                                    i99Var2.l();
                                    dv7.f(i4).k(dv7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = njc.h(i4).e();
                                    ml7 a02 = ml7.a0(i4);
                                    a02.a.b(new g99(i99Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = i99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        h99Var = null;
                                    } else if (((h99) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        h99Var = (h99) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (h99Var == null) {
                                    h99Var = new h99();
                                }
                                h99Var.a = tL_quickReply.shortcut_id;
                                h99Var.b = tL_quickReply.shortcut;
                                h99Var.f = tL_quickReply.count;
                                h99Var.c = i5;
                                h99Var.d = tL_quickReply.top_message;
                                pa7 pa7Var2 = h99Var.e;
                                if (pa7Var2 != null && pa7Var2.f1() != tL_quickReply.top_message) {
                                    h99Var.e = null;
                                }
                                arrayList3.add(h99Var);
                                i99Var.a(h99Var.b);
                            }
                            i99Var.l();
                            dv7.f(i99Var.a).k(dv7.H1, new Object[0]);
                            break;
                        default:
                            i99 i99Var3 = this.b;
                            ArrayList arrayList5 = i99Var3.b;
                            int i7 = i99Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            h99 c3 = i99Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                pa7 pa7Var3 = c3.e;
                                if (pa7Var3 != null && pa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = njc.h(i7).e();
                                    ml7 a03 = ml7.a0(i7);
                                    a03.a.b(new g99(i99Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                h99 h99Var2 = new h99();
                                h99Var2.a = tL_quickReply2.shortcut_id;
                                h99Var2.b = tL_quickReply2.shortcut;
                                h99Var2.f = tL_quickReply2.count;
                                h99Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((h99) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(h99Var2);
                                i99Var3.a(h99Var2.b);
                            }
                            i99Var3.l();
                            dv7.f(i7).k(dv7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: f99
                public final /* synthetic */ i99 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    h99 h99Var;
                    byte b32 = b3;
                    i99 i99Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = i99Var.a;
                            h99 c = i99Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                i99Var.b.remove(c);
                                i99Var.a(c.b);
                                int i3 = c.a;
                                ml7 a0 = ml7.a0(i2);
                                a0.a.b(new cj7(a0, i3, (byte) 5));
                                i99Var.l();
                                dv7.f(i2).k(dv7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            i99 i99Var2 = this.b;
                            int i4 = i99Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            h99 c2 = i99Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    i99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                pa7 pa7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(pa7Var != null ? pa7Var.f1() : c2.d)) && c2.e != null) {
                                    i99Var2.l();
                                    dv7.f(i4).k(dv7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = njc.h(i4).e();
                                    ml7 a02 = ml7.a0(i4);
                                    a02.a.b(new g99(i99Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = i99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        h99Var = null;
                                    } else if (((h99) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        h99Var = (h99) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (h99Var == null) {
                                    h99Var = new h99();
                                }
                                h99Var.a = tL_quickReply.shortcut_id;
                                h99Var.b = tL_quickReply.shortcut;
                                h99Var.f = tL_quickReply.count;
                                h99Var.c = i5;
                                h99Var.d = tL_quickReply.top_message;
                                pa7 pa7Var2 = h99Var.e;
                                if (pa7Var2 != null && pa7Var2.f1() != tL_quickReply.top_message) {
                                    h99Var.e = null;
                                }
                                arrayList3.add(h99Var);
                                i99Var.a(h99Var.b);
                            }
                            i99Var.l();
                            dv7.f(i99Var.a).k(dv7.H1, new Object[0]);
                            break;
                        default:
                            i99 i99Var3 = this.b;
                            ArrayList arrayList5 = i99Var3.b;
                            int i7 = i99Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            h99 c3 = i99Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                pa7 pa7Var3 = c3.e;
                                if (pa7Var3 != null && pa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = njc.h(i7).e();
                                    ml7 a03 = ml7.a0(i7);
                                    a03.a.b(new g99(i99Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                h99 h99Var2 = new h99();
                                h99Var2.a = tL_quickReply2.shortcut_id;
                                h99Var2.b = tL_quickReply2.shortcut;
                                h99Var2.f = tL_quickReply2.count;
                                h99Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((h99) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(h99Var2);
                                i99Var3.a(h99Var2.b);
                            }
                            i99Var3.l();
                            dv7.f(i7).k(dv7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: f99
                public final /* synthetic */ i99 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    h99 h99Var;
                    byte b32 = b4;
                    i99 i99Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = i99Var.a;
                            h99 c = i99Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                i99Var.b.remove(c);
                                i99Var.a(c.b);
                                int i3 = c.a;
                                ml7 a0 = ml7.a0(i2);
                                a0.a.b(new cj7(a0, i3, (byte) 5));
                                i99Var.l();
                                dv7.f(i2).k(dv7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            i99 i99Var2 = this.b;
                            int i4 = i99Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            h99 c2 = i99Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    i99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                pa7 pa7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(pa7Var != null ? pa7Var.f1() : c2.d)) && c2.e != null) {
                                    i99Var2.l();
                                    dv7.f(i4).k(dv7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = njc.h(i4).e();
                                    ml7 a02 = ml7.a0(i4);
                                    a02.a.b(new g99(i99Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = i99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        h99Var = null;
                                    } else if (((h99) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        h99Var = (h99) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (h99Var == null) {
                                    h99Var = new h99();
                                }
                                h99Var.a = tL_quickReply.shortcut_id;
                                h99Var.b = tL_quickReply.shortcut;
                                h99Var.f = tL_quickReply.count;
                                h99Var.c = i5;
                                h99Var.d = tL_quickReply.top_message;
                                pa7 pa7Var2 = h99Var.e;
                                if (pa7Var2 != null && pa7Var2.f1() != tL_quickReply.top_message) {
                                    h99Var.e = null;
                                }
                                arrayList3.add(h99Var);
                                i99Var.a(h99Var.b);
                            }
                            i99Var.l();
                            dv7.f(i99Var.a).k(dv7.H1, new Object[0]);
                            break;
                        default:
                            i99 i99Var3 = this.b;
                            ArrayList arrayList5 = i99Var3.b;
                            int i7 = i99Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            h99 c3 = i99Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                pa7 pa7Var3 = c3.e;
                                if (pa7Var3 != null && pa7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = njc.h(i7).e();
                                    ml7 a03 = ml7.a0(i7);
                                    a03.a.b(new g99(i99Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                h99 h99Var2 = new h99();
                                h99Var2.a = tL_quickReply2.shortcut_id;
                                h99Var2.b = tL_quickReply2.shortcut;
                                h99Var2.f = tL_quickReply2.count;
                                h99Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((h99) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(h99Var2);
                                i99Var3.a(h99Var2.b);
                            }
                            i99Var3.l();
                            dv7.f(i7).k(dv7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: f99
            public final /* synthetic */ i99 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                h99 h99Var;
                byte b32 = b;
                i99 i99Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = i99Var.a;
                        h99 c = i99Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            i99Var.b.remove(c);
                            i99Var.a(c.b);
                            int i3 = c.a;
                            ml7 a0 = ml7.a0(i2);
                            a0.a.b(new cj7(a0, i3, (byte) 5));
                            i99Var.l();
                            dv7.f(i2).k(dv7.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        i99 i99Var2 = this.b;
                        int i4 = i99Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        h99 c2 = i99Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                i99Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            pa7 pa7Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(pa7Var != null ? pa7Var.f1() : c2.d)) && c2.e != null) {
                                i99Var2.l();
                                dv7.f(i4).k(dv7.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = njc.h(i4).e();
                                ml7 a02 = ml7.a0(i4);
                                a02.a.b(new g99(i99Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = i99Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    h99Var = null;
                                } else if (((h99) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    h99Var = (h99) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (h99Var == null) {
                                h99Var = new h99();
                            }
                            h99Var.a = tL_quickReply.shortcut_id;
                            h99Var.b = tL_quickReply.shortcut;
                            h99Var.f = tL_quickReply.count;
                            h99Var.c = i5;
                            h99Var.d = tL_quickReply.top_message;
                            pa7 pa7Var2 = h99Var.e;
                            if (pa7Var2 != null && pa7Var2.f1() != tL_quickReply.top_message) {
                                h99Var.e = null;
                            }
                            arrayList3.add(h99Var);
                            i99Var.a(h99Var.b);
                        }
                        i99Var.l();
                        dv7.f(i99Var.a).k(dv7.H1, new Object[0]);
                        break;
                    default:
                        i99 i99Var3 = this.b;
                        ArrayList arrayList5 = i99Var3.b;
                        int i7 = i99Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        h99 c3 = i99Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            pa7 pa7Var3 = c3.e;
                            if (pa7Var3 != null && pa7Var3.f1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = njc.h(i7).e();
                                ml7 a03 = ml7.a0(i7);
                                a03.a.b(new g99(i99Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            h99 h99Var2 = new h99();
                            h99Var2.a = tL_quickReply2.shortcut_id;
                            h99Var2.b = tL_quickReply2.shortcut;
                            h99Var2.f = tL_quickReply2.count;
                            h99Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((h99) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(h99Var2);
                            i99Var3.a(h99Var2.b);
                        }
                        i99Var3.l();
                        dv7.f(i7).k(dv7.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        h99 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new wg2((byte) 7));
        l();
        dv7.f(i2).k(dv7.H1, new Object[0]);
    }

    public final void l() {
        ml7 a0 = ml7.a0(this.a);
        a0.a.b(new rz8(this, a0, (byte) 22));
    }
}

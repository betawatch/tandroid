// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ga9 {
    public static volatile ga9[] g = new ga9[4];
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

    public ga9(int i) {
        this.a = i;
    }

    public static ga9 f(int i) {
        ga9 ga9Var;
        ga9 ga9Var2 = g[i];
        if (ga9Var2 != null) {
            return ga9Var2;
        }
        synchronized (h[i]) {
            ga9Var = g[i];
            if (ga9Var == null) {
                ga9[] ga9VarArr = g;
                ga9 ga9Var3 = new ga9(i);
                ga9VarArr[i] = ga9Var3;
                ga9Var = ga9Var3;
            }
        }
        return ga9Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        fa9 fa9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                fa9Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            fa9Var = (fa9) obj;
            if (TextUtils.equals(str, fa9Var.b)) {
                break;
            }
        }
        if (fa9Var != null) {
            arrayList.remove(fa9Var);
            uv7.f(this.a).k(uv7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final fa9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fa9 fa9Var = (fa9) obj;
            if (fa9Var.a == j) {
                return fa9Var;
            }
        }
        return null;
    }

    public final fa9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fa9 fa9Var = (fa9) obj;
            if (TextUtils.equals(str, fa9Var.b)) {
                return fa9Var;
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
            if (!g(((fa9) arrayList2.get(i)).b)) {
                arrayList.add((fa9) arrayList2.get(i));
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
            cm7 a0 = cm7.a0(i2);
            a0.a.b(new ug7((Object) this, (Object) a0, ilc.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLRPC.TL_messages_getQuickReplies tL_messages_getQuickReplies = new TLRPC.TL_messages_getQuickReplies();
        tL_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplies, new u75(this, (byte) 24));
                return;
            }
            fa9 fa9Var = (fa9) arrayList.get(i4);
            long r = sy6.r(tL_messages_getQuickReplies.hash, fa9Var.a);
            tL_messages_getQuickReplies.hash = r;
            String str = fa9Var.b;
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
            long r2 = sy6.r(r, j);
            tL_messages_getQuickReplies.hash = r2;
            long r3 = sy6.r(r2, fa9Var.e == null ? 0L : r0.f1());
            tL_messages_getQuickReplies.hash = r3;
            db7 db7Var = fa9Var.e;
            if (db7Var == null || (message = db7Var.k) == null || (message.flags & 32768) == 0) {
                tL_messages_getQuickReplies.hash = sy6.r(r3, 0L);
            } else {
                tL_messages_getQuickReplies.hash = sy6.r(r3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new qa6((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 26));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: da9
                public final /* synthetic */ ga9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    fa9 fa9Var;
                    byte b3 = b2;
                    ga9 ga9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = ga9Var.a;
                            fa9 c = ga9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ga9Var.b.remove(c);
                                ga9Var.a(c.b);
                                int i3 = c.a;
                                cm7 a0 = cm7.a0(i2);
                                a0.a.b(new vj7(a0, i3, (byte) 5));
                                ga9Var.l();
                                uv7.f(i2).k(uv7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            ga9 ga9Var2 = this.b;
                            int i4 = ga9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            fa9 c2 = ga9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ga9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                db7 db7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(db7Var != null ? db7Var.f1() : c2.d)) && c2.e != null) {
                                    ga9Var2.l();
                                    uv7.f(i4).k(uv7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = ilc.h(i4).e();
                                    cm7 a02 = cm7.a0(i4);
                                    a02.a.b(new ea9(ga9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ga9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        fa9Var = null;
                                    } else if (((fa9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        fa9Var = (fa9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (fa9Var == null) {
                                    fa9Var = new fa9();
                                }
                                fa9Var.a = tL_quickReply.shortcut_id;
                                fa9Var.b = tL_quickReply.shortcut;
                                fa9Var.f = tL_quickReply.count;
                                fa9Var.c = i5;
                                fa9Var.d = tL_quickReply.top_message;
                                db7 db7Var2 = fa9Var.e;
                                if (db7Var2 != null && db7Var2.f1() != tL_quickReply.top_message) {
                                    fa9Var.e = null;
                                }
                                arrayList3.add(fa9Var);
                                ga9Var.a(fa9Var.b);
                            }
                            ga9Var.l();
                            uv7.f(ga9Var.a).k(uv7.H1, new Object[0]);
                            break;
                        default:
                            ga9 ga9Var3 = this.b;
                            ArrayList arrayList5 = ga9Var3.b;
                            int i7 = ga9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            fa9 c3 = ga9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                db7 db7Var3 = c3.e;
                                if (db7Var3 != null && db7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ilc.h(i7).e();
                                    cm7 a03 = cm7.a0(i7);
                                    a03.a.b(new ea9(ga9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                fa9 fa9Var2 = new fa9();
                                fa9Var2.a = tL_quickReply2.shortcut_id;
                                fa9Var2.b = tL_quickReply2.shortcut;
                                fa9Var2.f = tL_quickReply2.count;
                                fa9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((fa9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(fa9Var2);
                                ga9Var3.a(fa9Var2.b);
                            }
                            ga9Var3.l();
                            uv7.f(i7).k(uv7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: da9
                public final /* synthetic */ ga9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    fa9 fa9Var;
                    byte b32 = b3;
                    ga9 ga9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = ga9Var.a;
                            fa9 c = ga9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ga9Var.b.remove(c);
                                ga9Var.a(c.b);
                                int i3 = c.a;
                                cm7 a0 = cm7.a0(i2);
                                a0.a.b(new vj7(a0, i3, (byte) 5));
                                ga9Var.l();
                                uv7.f(i2).k(uv7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            ga9 ga9Var2 = this.b;
                            int i4 = ga9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            fa9 c2 = ga9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ga9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                db7 db7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(db7Var != null ? db7Var.f1() : c2.d)) && c2.e != null) {
                                    ga9Var2.l();
                                    uv7.f(i4).k(uv7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = ilc.h(i4).e();
                                    cm7 a02 = cm7.a0(i4);
                                    a02.a.b(new ea9(ga9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ga9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        fa9Var = null;
                                    } else if (((fa9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        fa9Var = (fa9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (fa9Var == null) {
                                    fa9Var = new fa9();
                                }
                                fa9Var.a = tL_quickReply.shortcut_id;
                                fa9Var.b = tL_quickReply.shortcut;
                                fa9Var.f = tL_quickReply.count;
                                fa9Var.c = i5;
                                fa9Var.d = tL_quickReply.top_message;
                                db7 db7Var2 = fa9Var.e;
                                if (db7Var2 != null && db7Var2.f1() != tL_quickReply.top_message) {
                                    fa9Var.e = null;
                                }
                                arrayList3.add(fa9Var);
                                ga9Var.a(fa9Var.b);
                            }
                            ga9Var.l();
                            uv7.f(ga9Var.a).k(uv7.H1, new Object[0]);
                            break;
                        default:
                            ga9 ga9Var3 = this.b;
                            ArrayList arrayList5 = ga9Var3.b;
                            int i7 = ga9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            fa9 c3 = ga9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                db7 db7Var3 = c3.e;
                                if (db7Var3 != null && db7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ilc.h(i7).e();
                                    cm7 a03 = cm7.a0(i7);
                                    a03.a.b(new ea9(ga9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                fa9 fa9Var2 = new fa9();
                                fa9Var2.a = tL_quickReply2.shortcut_id;
                                fa9Var2.b = tL_quickReply2.shortcut;
                                fa9Var2.f = tL_quickReply2.count;
                                fa9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((fa9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(fa9Var2);
                                ga9Var3.a(fa9Var2.b);
                            }
                            ga9Var3.l();
                            uv7.f(i7).k(uv7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: da9
                public final /* synthetic */ ga9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    fa9 fa9Var;
                    byte b32 = b4;
                    ga9 ga9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = ga9Var.a;
                            fa9 c = ga9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                ga9Var.b.remove(c);
                                ga9Var.a(c.b);
                                int i3 = c.a;
                                cm7 a0 = cm7.a0(i2);
                                a0.a.b(new vj7(a0, i3, (byte) 5));
                                ga9Var.l();
                                uv7.f(i2).k(uv7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            ga9 ga9Var2 = this.b;
                            int i4 = ga9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            fa9 c2 = ga9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    ga9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                db7 db7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(db7Var != null ? db7Var.f1() : c2.d)) && c2.e != null) {
                                    ga9Var2.l();
                                    uv7.f(i4).k(uv7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = ilc.h(i4).e();
                                    cm7 a02 = cm7.a0(i4);
                                    a02.a.b(new ea9(ga9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = ga9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        fa9Var = null;
                                    } else if (((fa9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        fa9Var = (fa9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (fa9Var == null) {
                                    fa9Var = new fa9();
                                }
                                fa9Var.a = tL_quickReply.shortcut_id;
                                fa9Var.b = tL_quickReply.shortcut;
                                fa9Var.f = tL_quickReply.count;
                                fa9Var.c = i5;
                                fa9Var.d = tL_quickReply.top_message;
                                db7 db7Var2 = fa9Var.e;
                                if (db7Var2 != null && db7Var2.f1() != tL_quickReply.top_message) {
                                    fa9Var.e = null;
                                }
                                arrayList3.add(fa9Var);
                                ga9Var.a(fa9Var.b);
                            }
                            ga9Var.l();
                            uv7.f(ga9Var.a).k(uv7.H1, new Object[0]);
                            break;
                        default:
                            ga9 ga9Var3 = this.b;
                            ArrayList arrayList5 = ga9Var3.b;
                            int i7 = ga9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            fa9 c3 = ga9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                db7 db7Var3 = c3.e;
                                if (db7Var3 != null && db7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = ilc.h(i7).e();
                                    cm7 a03 = cm7.a0(i7);
                                    a03.a.b(new ea9(ga9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                fa9 fa9Var2 = new fa9();
                                fa9Var2.a = tL_quickReply2.shortcut_id;
                                fa9Var2.b = tL_quickReply2.shortcut;
                                fa9Var2.f = tL_quickReply2.count;
                                fa9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((fa9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(fa9Var2);
                                ga9Var3.a(fa9Var2.b);
                            }
                            ga9Var3.l();
                            uv7.f(i7).k(uv7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: da9
            public final /* synthetic */ ga9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                fa9 fa9Var;
                byte b32 = b;
                ga9 ga9Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = ga9Var.a;
                        fa9 c = ga9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            ga9Var.b.remove(c);
                            ga9Var.a(c.b);
                            int i3 = c.a;
                            cm7 a0 = cm7.a0(i2);
                            a0.a.b(new vj7(a0, i3, (byte) 5));
                            ga9Var.l();
                            uv7.f(i2).k(uv7.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        ga9 ga9Var2 = this.b;
                        int i4 = ga9Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        fa9 c2 = ga9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                ga9Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            db7 db7Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(db7Var != null ? db7Var.f1() : c2.d)) && c2.e != null) {
                                ga9Var2.l();
                                uv7.f(i4).k(uv7.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = ilc.h(i4).e();
                                cm7 a02 = cm7.a0(i4);
                                a02.a.b(new ea9(ga9Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = ga9Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    fa9Var = null;
                                } else if (((fa9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    fa9Var = (fa9) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (fa9Var == null) {
                                fa9Var = new fa9();
                            }
                            fa9Var.a = tL_quickReply.shortcut_id;
                            fa9Var.b = tL_quickReply.shortcut;
                            fa9Var.f = tL_quickReply.count;
                            fa9Var.c = i5;
                            fa9Var.d = tL_quickReply.top_message;
                            db7 db7Var2 = fa9Var.e;
                            if (db7Var2 != null && db7Var2.f1() != tL_quickReply.top_message) {
                                fa9Var.e = null;
                            }
                            arrayList3.add(fa9Var);
                            ga9Var.a(fa9Var.b);
                        }
                        ga9Var.l();
                        uv7.f(ga9Var.a).k(uv7.H1, new Object[0]);
                        break;
                    default:
                        ga9 ga9Var3 = this.b;
                        ArrayList arrayList5 = ga9Var3.b;
                        int i7 = ga9Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        fa9 c3 = ga9Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            db7 db7Var3 = c3.e;
                            if (db7Var3 != null && db7Var3.f1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = ilc.h(i7).e();
                                cm7 a03 = cm7.a0(i7);
                                a03.a.b(new ea9(ga9Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            fa9 fa9Var2 = new fa9();
                            fa9Var2.a = tL_quickReply2.shortcut_id;
                            fa9Var2.b = tL_quickReply2.shortcut;
                            fa9Var2.f = tL_quickReply2.count;
                            fa9Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((fa9) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(fa9Var2);
                            ga9Var3.a(fa9Var2.b);
                        }
                        ga9Var3.l();
                        uv7.f(i7).k(uv7.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        fa9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new eh2((byte) 7));
        l();
        uv7.f(i2).k(uv7.H1, new Object[0]);
    }

    public final void l() {
        cm7 a0 = cm7.a0(this.a);
        a0.a.b(new zz8((Object) this, (Object) a0, (byte) 23));
    }
}

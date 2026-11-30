// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j39 {
    public static volatile j39[] g = new j39[4];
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

    public j39(int i) {
        this.a = i;
    }

    public static j39 f(int i) {
        j39 j39Var;
        j39 j39Var2 = g[i];
        if (j39Var2 != null) {
            return j39Var2;
        }
        synchronized (h[i]) {
            j39Var = g[i];
            if (j39Var == null) {
                j39[] j39VarArr = g;
                j39 j39Var3 = new j39(i);
                j39VarArr[i] = j39Var3;
                j39Var = j39Var3;
            }
        }
        return j39Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        i39 i39Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i39Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            i39Var = (i39) obj;
            if (TextUtils.equals(str, i39Var.b)) {
                break;
            }
        }
        if (i39Var != null) {
            arrayList.remove(i39Var);
            ep7.f(this.a).k(ep7.F1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final i39 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i39 i39Var = (i39) obj;
            if (i39Var.a == j) {
                return i39Var;
            }
        }
        return null;
    }

    public final i39 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i39 i39Var = (i39) obj;
            if (TextUtils.equals(str, i39Var.b)) {
                return i39Var;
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
            if (!g(((i39) arrayList2.get(i)).b)) {
                arrayList.add((i39) arrayList2.get(i));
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
            rg7 a0 = rg7.a0(i2);
            a0.a.c(new jb7((Object) this, (Object) a0, pdc.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLRPC.TL_messages_getQuickReplies tL_messages_getQuickReplies = new TLRPC.TL_messages_getQuickReplies();
        tL_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplies, new t25(this, (byte) 23));
                return;
            }
            i39 i39Var = (i39) arrayList.get(i4);
            long r = ot6.r(tL_messages_getQuickReplies.hash, i39Var.a);
            tL_messages_getQuickReplies.hash = r;
            String str = i39Var.b;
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
            long r2 = ot6.r(r, j);
            tL_messages_getQuickReplies.hash = r2;
            long r3 = ot6.r(r2, i39Var.e == null ? 0L : r0.e1());
            tL_messages_getQuickReplies.hash = r3;
            y57 y57Var = i39Var.e;
            if (y57Var == null || (message = y57Var.k) == null || (message.flags & 32768) == 0) {
                tL_messages_getQuickReplies.hash = ot6.r(r3, 0L);
            } else {
                tL_messages_getQuickReplies.hash = ot6.r(r3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new a56((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 23));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: g39
                public final /* synthetic */ j39 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    i39 i39Var;
                    byte b3 = b2;
                    j39 j39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = j39Var.a;
                            i39 c = j39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                j39Var.b.remove(c);
                                j39Var.a(c.b);
                                int i3 = c.a;
                                rg7 a0 = rg7.a0(i2);
                                a0.a.c(new je7(a0, i3, (byte) 5));
                                j39Var.l();
                                ep7.f(i2).k(ep7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            j39 j39Var2 = this.b;
                            int i4 = j39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            i39 c2 = j39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    j39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                y57 y57Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(y57Var != null ? y57Var.e1() : c2.d)) && c2.e != null) {
                                    j39Var2.l();
                                    ep7.f(i4).k(ep7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = pdc.h(i4).e();
                                    rg7 a02 = rg7.a0(i4);
                                    a02.a.c(new h39(j39Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = j39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        i39Var = null;
                                    } else if (((i39) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        i39Var = (i39) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (i39Var == null) {
                                    i39Var = new i39();
                                }
                                i39Var.a = tL_quickReply.shortcut_id;
                                i39Var.b = tL_quickReply.shortcut;
                                i39Var.f = tL_quickReply.count;
                                i39Var.c = i5;
                                i39Var.d = tL_quickReply.top_message;
                                y57 y57Var2 = i39Var.e;
                                if (y57Var2 != null && y57Var2.e1() != tL_quickReply.top_message) {
                                    i39Var.e = null;
                                }
                                arrayList3.add(i39Var);
                                j39Var.a(i39Var.b);
                            }
                            j39Var.l();
                            ep7.f(j39Var.a).k(ep7.F1, new Object[0]);
                            break;
                        default:
                            j39 j39Var3 = this.b;
                            ArrayList arrayList5 = j39Var3.b;
                            int i7 = j39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            i39 c3 = j39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                y57 y57Var3 = c3.e;
                                if (y57Var3 != null && y57Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = pdc.h(i7).e();
                                    rg7 a03 = rg7.a0(i7);
                                    a03.a.c(new h39(j39Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                i39 i39Var2 = new i39();
                                i39Var2.a = tL_quickReply2.shortcut_id;
                                i39Var2.b = tL_quickReply2.shortcut;
                                i39Var2.f = tL_quickReply2.count;
                                i39Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((i39) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(i39Var2);
                                j39Var3.a(i39Var2.b);
                            }
                            j39Var3.l();
                            ep7.f(i7).k(ep7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: g39
                public final /* synthetic */ j39 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    i39 i39Var;
                    byte b32 = b3;
                    j39 j39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = j39Var.a;
                            i39 c = j39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                j39Var.b.remove(c);
                                j39Var.a(c.b);
                                int i3 = c.a;
                                rg7 a0 = rg7.a0(i2);
                                a0.a.c(new je7(a0, i3, (byte) 5));
                                j39Var.l();
                                ep7.f(i2).k(ep7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            j39 j39Var2 = this.b;
                            int i4 = j39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            i39 c2 = j39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    j39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                y57 y57Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(y57Var != null ? y57Var.e1() : c2.d)) && c2.e != null) {
                                    j39Var2.l();
                                    ep7.f(i4).k(ep7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = pdc.h(i4).e();
                                    rg7 a02 = rg7.a0(i4);
                                    a02.a.c(new h39(j39Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = j39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        i39Var = null;
                                    } else if (((i39) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        i39Var = (i39) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (i39Var == null) {
                                    i39Var = new i39();
                                }
                                i39Var.a = tL_quickReply.shortcut_id;
                                i39Var.b = tL_quickReply.shortcut;
                                i39Var.f = tL_quickReply.count;
                                i39Var.c = i5;
                                i39Var.d = tL_quickReply.top_message;
                                y57 y57Var2 = i39Var.e;
                                if (y57Var2 != null && y57Var2.e1() != tL_quickReply.top_message) {
                                    i39Var.e = null;
                                }
                                arrayList3.add(i39Var);
                                j39Var.a(i39Var.b);
                            }
                            j39Var.l();
                            ep7.f(j39Var.a).k(ep7.F1, new Object[0]);
                            break;
                        default:
                            j39 j39Var3 = this.b;
                            ArrayList arrayList5 = j39Var3.b;
                            int i7 = j39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            i39 c3 = j39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                y57 y57Var3 = c3.e;
                                if (y57Var3 != null && y57Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = pdc.h(i7).e();
                                    rg7 a03 = rg7.a0(i7);
                                    a03.a.c(new h39(j39Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                i39 i39Var2 = new i39();
                                i39Var2.a = tL_quickReply2.shortcut_id;
                                i39Var2.b = tL_quickReply2.shortcut;
                                i39Var2.f = tL_quickReply2.count;
                                i39Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((i39) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(i39Var2);
                                j39Var3.a(i39Var2.b);
                            }
                            j39Var3.l();
                            ep7.f(i7).k(ep7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: g39
                public final /* synthetic */ j39 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    i39 i39Var;
                    byte b32 = b4;
                    j39 j39Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = j39Var.a;
                            i39 c = j39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                j39Var.b.remove(c);
                                j39Var.a(c.b);
                                int i3 = c.a;
                                rg7 a0 = rg7.a0(i2);
                                a0.a.c(new je7(a0, i3, (byte) 5));
                                j39Var.l();
                                ep7.f(i2).k(ep7.F1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            j39 j39Var2 = this.b;
                            int i4 = j39Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            i39 c2 = j39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    j39Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                y57 y57Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(y57Var != null ? y57Var.e1() : c2.d)) && c2.e != null) {
                                    j39Var2.l();
                                    ep7.f(i4).k(ep7.F1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = pdc.h(i4).e();
                                    rg7 a02 = rg7.a0(i4);
                                    a02.a.c(new h39(j39Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = j39Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        i39Var = null;
                                    } else if (((i39) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        i39Var = (i39) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (i39Var == null) {
                                    i39Var = new i39();
                                }
                                i39Var.a = tL_quickReply.shortcut_id;
                                i39Var.b = tL_quickReply.shortcut;
                                i39Var.f = tL_quickReply.count;
                                i39Var.c = i5;
                                i39Var.d = tL_quickReply.top_message;
                                y57 y57Var2 = i39Var.e;
                                if (y57Var2 != null && y57Var2.e1() != tL_quickReply.top_message) {
                                    i39Var.e = null;
                                }
                                arrayList3.add(i39Var);
                                j39Var.a(i39Var.b);
                            }
                            j39Var.l();
                            ep7.f(j39Var.a).k(ep7.F1, new Object[0]);
                            break;
                        default:
                            j39 j39Var3 = this.b;
                            ArrayList arrayList5 = j39Var3.b;
                            int i7 = j39Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            i39 c3 = j39Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                y57 y57Var3 = c3.e;
                                if (y57Var3 != null && y57Var3.e1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = pdc.h(i7).e();
                                    rg7 a03 = rg7.a0(i7);
                                    a03.a.c(new h39(j39Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                i39 i39Var2 = new i39();
                                i39Var2.a = tL_quickReply2.shortcut_id;
                                i39Var2.b = tL_quickReply2.shortcut;
                                i39Var2.f = tL_quickReply2.count;
                                i39Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((i39) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(i39Var2);
                                j39Var3.a(i39Var2.b);
                            }
                            j39Var3.l();
                            ep7.f(i7).k(ep7.F1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: g39
            public final /* synthetic */ j39 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                i39 i39Var;
                byte b32 = b;
                j39 j39Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = j39Var.a;
                        i39 c = j39Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            j39Var.b.remove(c);
                            j39Var.a(c.b);
                            int i3 = c.a;
                            rg7 a0 = rg7.a0(i2);
                            a0.a.c(new je7(a0, i3, (byte) 5));
                            j39Var.l();
                            ep7.f(i2).k(ep7.F1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        j39 j39Var2 = this.b;
                        int i4 = j39Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        i39 c2 = j39Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                j39Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            y57 y57Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(y57Var != null ? y57Var.e1() : c2.d)) && c2.e != null) {
                                j39Var2.l();
                                ep7.f(i4).k(ep7.F1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = pdc.h(i4).e();
                                rg7 a02 = rg7.a0(i4);
                                a02.a.c(new h39(j39Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = j39Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    i39Var = null;
                                } else if (((i39) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    i39Var = (i39) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (i39Var == null) {
                                i39Var = new i39();
                            }
                            i39Var.a = tL_quickReply.shortcut_id;
                            i39Var.b = tL_quickReply.shortcut;
                            i39Var.f = tL_quickReply.count;
                            i39Var.c = i5;
                            i39Var.d = tL_quickReply.top_message;
                            y57 y57Var2 = i39Var.e;
                            if (y57Var2 != null && y57Var2.e1() != tL_quickReply.top_message) {
                                i39Var.e = null;
                            }
                            arrayList3.add(i39Var);
                            j39Var.a(i39Var.b);
                        }
                        j39Var.l();
                        ep7.f(j39Var.a).k(ep7.F1, new Object[0]);
                        break;
                    default:
                        j39 j39Var3 = this.b;
                        ArrayList arrayList5 = j39Var3.b;
                        int i7 = j39Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        i39 c3 = j39Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            y57 y57Var3 = c3.e;
                            if (y57Var3 != null && y57Var3.e1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = pdc.h(i7).e();
                                rg7 a03 = rg7.a0(i7);
                                a03.a.c(new h39(j39Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            i39 i39Var2 = new i39();
                            i39Var2.a = tL_quickReply2.shortcut_id;
                            i39Var2.b = tL_quickReply2.shortcut;
                            i39Var2.f = tL_quickReply2.count;
                            i39Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((i39) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(i39Var2);
                            j39Var3.a(i39Var2.b);
                        }
                        j39Var3.l();
                        ep7.f(i7).k(ep7.F1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        i39 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new gf2((byte) 7));
        l();
        ep7.f(i2).k(ep7.F1, new Object[0]);
    }

    public final void l() {
        rg7 a0 = rg7.a0(this.a);
        a0.a.c(new v19(this, a0, (byte) 7));
    }
}

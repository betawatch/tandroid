// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_editQuickReplyShortcut;
import org.telegram.tlgen.TLMethod_messages_getQuickReplies;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bc9 {
    public static volatile bc9[] g = new bc9[4];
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

    public bc9(int i) {
        this.a = i;
    }

    public static bc9 f(int i) {
        bc9 bc9Var;
        bc9 bc9Var2 = g[i];
        if (bc9Var2 != null) {
            return bc9Var2;
        }
        synchronized (h[i]) {
            bc9Var = g[i];
            if (bc9Var == null) {
                bc9[] bc9VarArr = g;
                bc9 bc9Var3 = new bc9(i);
                bc9VarArr[i] = bc9Var3;
                bc9Var = bc9Var3;
            }
        }
        return bc9Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        ac9 ac9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ac9Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            ac9Var = (ac9) obj;
            if (TextUtils.equals(str, ac9Var.b)) {
                break;
            }
        }
        if (ac9Var != null) {
            arrayList.remove(ac9Var);
            xw7.f(this.a).k(xw7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final ac9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ac9 ac9Var = (ac9) obj;
            if (ac9Var.a == j) {
                return ac9Var;
            }
        }
        return null;
    }

    public final ac9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ac9 ac9Var = (ac9) obj;
            if (TextUtils.equals(str, ac9Var.b)) {
                return ac9Var;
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
            if (!g(((ac9) arrayList2.get(i)).b)) {
                arrayList.add((ac9) arrayList2.get(i));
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
            en7 a0 = en7.a0(i2);
            a0.a.b(new ph7((Object) this, (Object) a0, znc.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLMethod_messages_getQuickReplies tLMethod_messages_getQuickReplies = new TLMethod_messages_getQuickReplies();
        tLMethod_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_getQuickReplies, new ef5(this, (byte) 22));
                return;
            }
            ac9 ac9Var = (ac9) arrayList.get(i4);
            long s = uz6.s(tLMethod_messages_getQuickReplies.hash, ac9Var.a);
            tLMethod_messages_getQuickReplies.hash = s;
            String str = ac9Var.b;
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
            long s2 = uz6.s(s, j);
            tLMethod_messages_getQuickReplies.hash = s2;
            long s3 = uz6.s(s2, ac9Var.e == null ? 0L : r0.i1());
            tLMethod_messages_getQuickReplies.hash = s3;
            fc7 fc7Var = ac9Var.e;
            if (fc7Var == null || (message = fc7Var.k) == null || (message.flags & 32768) == 0) {
                tLMethod_messages_getQuickReplies.hash = uz6.s(s3, 0L);
            } else {
                tLMethod_messages_getQuickReplies.hash = uz6.s(s3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new cb6((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: yb9
                public final /* synthetic */ bc9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ac9 ac9Var;
                    byte b3 = b2;
                    bc9 bc9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = bc9Var.a;
                            ac9 c = bc9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bc9Var.b.remove(c);
                                bc9Var.a(c.b);
                                int i3 = c.a;
                                en7 a0 = en7.a0(i2);
                                a0.a.b(new wk7(a0, i3, (byte) 5));
                                bc9Var.l();
                                xw7.f(i2).k(xw7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            bc9 bc9Var2 = this.b;
                            int i4 = bc9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ac9 c2 = bc9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bc9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fc7 fc7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(fc7Var != null ? fc7Var.i1() : c2.d)) && c2.e != null) {
                                    bc9Var2.l();
                                    xw7.f(i4).k(xw7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = znc.h(i4).e();
                                    en7 a02 = en7.a0(i4);
                                    a02.a.b(new zb9(bc9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bc9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ac9Var = null;
                                    } else if (((ac9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        ac9Var = (ac9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ac9Var == null) {
                                    ac9Var = new ac9();
                                }
                                ac9Var.a = tL_quickReply.shortcut_id;
                                ac9Var.b = tL_quickReply.shortcut;
                                ac9Var.f = tL_quickReply.count;
                                ac9Var.c = i5;
                                ac9Var.d = tL_quickReply.top_message;
                                fc7 fc7Var2 = ac9Var.e;
                                if (fc7Var2 != null && fc7Var2.i1() != tL_quickReply.top_message) {
                                    ac9Var.e = null;
                                }
                                arrayList3.add(ac9Var);
                                bc9Var.a(ac9Var.b);
                            }
                            bc9Var.l();
                            xw7.f(bc9Var.a).k(xw7.H1, new Object[0]);
                            break;
                        default:
                            bc9 bc9Var3 = this.b;
                            ArrayList arrayList5 = bc9Var3.b;
                            int i7 = bc9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ac9 c3 = bc9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fc7 fc7Var3 = c3.e;
                                if (fc7Var3 != null && fc7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = znc.h(i7).e();
                                    en7 a03 = en7.a0(i7);
                                    a03.a.b(new zb9(bc9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ac9 ac9Var2 = new ac9();
                                ac9Var2.a = tL_quickReply2.shortcut_id;
                                ac9Var2.b = tL_quickReply2.shortcut;
                                ac9Var2.f = tL_quickReply2.count;
                                ac9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ac9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ac9Var2);
                                bc9Var3.a(ac9Var2.b);
                            }
                            bc9Var3.l();
                            xw7.f(i7).k(xw7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: yb9
                public final /* synthetic */ bc9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ac9 ac9Var;
                    byte b32 = b3;
                    bc9 bc9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = bc9Var.a;
                            ac9 c = bc9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bc9Var.b.remove(c);
                                bc9Var.a(c.b);
                                int i3 = c.a;
                                en7 a0 = en7.a0(i2);
                                a0.a.b(new wk7(a0, i3, (byte) 5));
                                bc9Var.l();
                                xw7.f(i2).k(xw7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            bc9 bc9Var2 = this.b;
                            int i4 = bc9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ac9 c2 = bc9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bc9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fc7 fc7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(fc7Var != null ? fc7Var.i1() : c2.d)) && c2.e != null) {
                                    bc9Var2.l();
                                    xw7.f(i4).k(xw7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = znc.h(i4).e();
                                    en7 a02 = en7.a0(i4);
                                    a02.a.b(new zb9(bc9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bc9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ac9Var = null;
                                    } else if (((ac9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        ac9Var = (ac9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ac9Var == null) {
                                    ac9Var = new ac9();
                                }
                                ac9Var.a = tL_quickReply.shortcut_id;
                                ac9Var.b = tL_quickReply.shortcut;
                                ac9Var.f = tL_quickReply.count;
                                ac9Var.c = i5;
                                ac9Var.d = tL_quickReply.top_message;
                                fc7 fc7Var2 = ac9Var.e;
                                if (fc7Var2 != null && fc7Var2.i1() != tL_quickReply.top_message) {
                                    ac9Var.e = null;
                                }
                                arrayList3.add(ac9Var);
                                bc9Var.a(ac9Var.b);
                            }
                            bc9Var.l();
                            xw7.f(bc9Var.a).k(xw7.H1, new Object[0]);
                            break;
                        default:
                            bc9 bc9Var3 = this.b;
                            ArrayList arrayList5 = bc9Var3.b;
                            int i7 = bc9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ac9 c3 = bc9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fc7 fc7Var3 = c3.e;
                                if (fc7Var3 != null && fc7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = znc.h(i7).e();
                                    en7 a03 = en7.a0(i7);
                                    a03.a.b(new zb9(bc9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ac9 ac9Var2 = new ac9();
                                ac9Var2.a = tL_quickReply2.shortcut_id;
                                ac9Var2.b = tL_quickReply2.shortcut;
                                ac9Var2.f = tL_quickReply2.count;
                                ac9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ac9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ac9Var2);
                                bc9Var3.a(ac9Var2.b);
                            }
                            bc9Var3.l();
                            xw7.f(i7).k(xw7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: yb9
                public final /* synthetic */ bc9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ac9 ac9Var;
                    byte b32 = b4;
                    bc9 bc9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = bc9Var.a;
                            ac9 c = bc9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                bc9Var.b.remove(c);
                                bc9Var.a(c.b);
                                int i3 = c.a;
                                en7 a0 = en7.a0(i2);
                                a0.a.b(new wk7(a0, i3, (byte) 5));
                                bc9Var.l();
                                xw7.f(i2).k(xw7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            bc9 bc9Var2 = this.b;
                            int i4 = bc9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ac9 c2 = bc9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    bc9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fc7 fc7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(fc7Var != null ? fc7Var.i1() : c2.d)) && c2.e != null) {
                                    bc9Var2.l();
                                    xw7.f(i4).k(xw7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = znc.h(i4).e();
                                    en7 a02 = en7.a0(i4);
                                    a02.a.b(new zb9(bc9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = bc9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ac9Var = null;
                                    } else if (((ac9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        ac9Var = (ac9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ac9Var == null) {
                                    ac9Var = new ac9();
                                }
                                ac9Var.a = tL_quickReply.shortcut_id;
                                ac9Var.b = tL_quickReply.shortcut;
                                ac9Var.f = tL_quickReply.count;
                                ac9Var.c = i5;
                                ac9Var.d = tL_quickReply.top_message;
                                fc7 fc7Var2 = ac9Var.e;
                                if (fc7Var2 != null && fc7Var2.i1() != tL_quickReply.top_message) {
                                    ac9Var.e = null;
                                }
                                arrayList3.add(ac9Var);
                                bc9Var.a(ac9Var.b);
                            }
                            bc9Var.l();
                            xw7.f(bc9Var.a).k(xw7.H1, new Object[0]);
                            break;
                        default:
                            bc9 bc9Var3 = this.b;
                            ArrayList arrayList5 = bc9Var3.b;
                            int i7 = bc9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ac9 c3 = bc9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fc7 fc7Var3 = c3.e;
                                if (fc7Var3 != null && fc7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = znc.h(i7).e();
                                    en7 a03 = en7.a0(i7);
                                    a03.a.b(new zb9(bc9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ac9 ac9Var2 = new ac9();
                                ac9Var2.a = tL_quickReply2.shortcut_id;
                                ac9Var2.b = tL_quickReply2.shortcut;
                                ac9Var2.f = tL_quickReply2.count;
                                ac9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ac9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ac9Var2);
                                bc9Var3.a(ac9Var2.b);
                            }
                            bc9Var3.l();
                            xw7.f(i7).k(xw7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: yb9
            public final /* synthetic */ bc9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ac9 ac9Var;
                byte b32 = b;
                bc9 bc9Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = bc9Var.a;
                        ac9 c = bc9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            bc9Var.b.remove(c);
                            bc9Var.a(c.b);
                            int i3 = c.a;
                            en7 a0 = en7.a0(i2);
                            a0.a.b(new wk7(a0, i3, (byte) 5));
                            bc9Var.l();
                            xw7.f(i2).k(xw7.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        bc9 bc9Var2 = this.b;
                        int i4 = bc9Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        ac9 c2 = bc9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                bc9Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            fc7 fc7Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(fc7Var != null ? fc7Var.i1() : c2.d)) && c2.e != null) {
                                bc9Var2.l();
                                xw7.f(i4).k(xw7.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = znc.h(i4).e();
                                en7 a02 = en7.a0(i4);
                                a02.a.b(new zb9(bc9Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = bc9Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    ac9Var = null;
                                } else if (((ac9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    ac9Var = (ac9) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (ac9Var == null) {
                                ac9Var = new ac9();
                            }
                            ac9Var.a = tL_quickReply.shortcut_id;
                            ac9Var.b = tL_quickReply.shortcut;
                            ac9Var.f = tL_quickReply.count;
                            ac9Var.c = i5;
                            ac9Var.d = tL_quickReply.top_message;
                            fc7 fc7Var2 = ac9Var.e;
                            if (fc7Var2 != null && fc7Var2.i1() != tL_quickReply.top_message) {
                                ac9Var.e = null;
                            }
                            arrayList3.add(ac9Var);
                            bc9Var.a(ac9Var.b);
                        }
                        bc9Var.l();
                        xw7.f(bc9Var.a).k(xw7.H1, new Object[0]);
                        break;
                    default:
                        bc9 bc9Var3 = this.b;
                        ArrayList arrayList5 = bc9Var3.b;
                        int i7 = bc9Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        ac9 c3 = bc9Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            fc7 fc7Var3 = c3.e;
                            if (fc7Var3 != null && fc7Var3.i1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = znc.h(i7).e();
                                en7 a03 = en7.a0(i7);
                                a03.a.b(new zb9(bc9Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            ac9 ac9Var2 = new ac9();
                            ac9Var2.a = tL_quickReply2.shortcut_id;
                            ac9Var2.b = tL_quickReply2.shortcut;
                            ac9Var2.f = tL_quickReply2.count;
                            ac9Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((ac9) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(ac9Var2);
                            bc9Var3.a(ac9Var2.b);
                        }
                        bc9Var3.l();
                        xw7.f(i7).k(xw7.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        ac9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLMethod_messages_editQuickReplyShortcut tLMethod_messages_editQuickReplyShortcut = new TLMethod_messages_editQuickReplyShortcut();
        tLMethod_messages_editQuickReplyShortcut.shortcut_id = i;
        tLMethod_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_editQuickReplyShortcut, new eh2((byte) 7));
        l();
        xw7.f(i2).k(xw7.H1, new Object[0]);
    }

    public final void l() {
        en7 a0 = en7.a0(this.a);
        a0.a.b(new d09(this, a0, (byte) 28));
    }
}

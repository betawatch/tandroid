// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pi9 {
    public static volatile pi9[] g = new pi9[4];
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

    public pi9(int i) {
        this.a = i;
    }

    public static pi9 f(int i) {
        pi9 pi9Var;
        pi9 pi9Var2 = g[i];
        if (pi9Var2 != null) {
            return pi9Var2;
        }
        synchronized (h[i]) {
            pi9Var = g[i];
            if (pi9Var == null) {
                pi9[] pi9VarArr = g;
                pi9 pi9Var3 = new pi9(i);
                pi9VarArr[i] = pi9Var3;
                pi9Var = pi9Var3;
            }
        }
        return pi9Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        oi9 oi9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                oi9Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            oi9Var = (oi9) obj;
            if (TextUtils.equals(str, oi9Var.b)) {
                break;
            }
        }
        if (oi9Var != null) {
            arrayList.remove(oi9Var);
            e38.f(this.a).k(e38.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final oi9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oi9 oi9Var = (oi9) obj;
            if (oi9Var.a == j) {
                return oi9Var;
            }
        }
        return null;
    }

    public final oi9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oi9 oi9Var = (oi9) obj;
            if (TextUtils.equals(str, oi9Var.b)) {
                return oi9Var;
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
            if (!g(((oi9) arrayList2.get(i)).b)) {
                arrayList.add((oi9) arrayList2.get(i));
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
            at7 b0 = at7.b0(i2);
            b0.a.b(new sn7((Object) this, (Object) b0, mfe.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        q7d q7dVar = new q7d();
        q7dVar.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(q7dVar, new lk5(this, (byte) 22));
                return;
            }
            oi9 oi9Var = (oi9) arrayList.get(i4);
            long s = q57.s(q7dVar.hash, oi9Var.a);
            q7dVar.hash = s;
            String str = oi9Var.b;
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
            long s2 = q57.s(s, j);
            q7dVar.hash = s2;
            long s3 = q57.s(s2, oi9Var.e == null ? 0L : r0.i1());
            q7dVar.hash = s3;
            vh7 vh7Var = oi9Var.e;
            if (vh7Var == null || (message = vh7Var.k) == null || (message.flags & 32768) == 0) {
                q7dVar.hash = q57.s(s3, 0L);
            } else {
                q7dVar.hash = q57.s(s3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final x9c x9cVar, String str, int i) {
        final byte b = 1;
        if (x9cVar instanceof bec) {
            b(new wg6((Object) this, (Object) ((bec) x9cVar).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (x9cVar instanceof aec) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: mi9
                public final /* synthetic */ pi9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    oi9 oi9Var;
                    byte b3 = b2;
                    pi9 pi9Var = this.b;
                    x9c x9cVar2 = x9cVar;
                    switch (b3) {
                        case 0:
                            int i2 = pi9Var.a;
                            oi9 c = pi9Var.c(((jbc) x9cVar2).shortcut_id);
                            if (c != null) {
                                pi9Var.b.remove(c);
                                pi9Var.a(c.b);
                                int i3 = c.a;
                                at7 b0 = at7.b0(i2);
                                b0.a.b(new rq7(b0, i3, (byte) 5));
                                pi9Var.l();
                                e38.f(i2).k(e38.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            pi9 pi9Var2 = this.b;
                            int i4 = pi9Var2.a;
                            kbc kbcVar = (kbc) x9cVar2;
                            oi9 c2 = pi9Var2.c(kbcVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - kbcVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    pi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = kbcVar.messages;
                                vh7 vh7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(vh7Var != null ? vh7Var.i1() : c2.d)) && c2.e != null) {
                                    pi9Var2.l();
                                    e38.f(i4).k(e38.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = mfe.h(i4).e();
                                    at7 b02 = at7.b0(i4);
                                    b02.a.b(new ni9((Object) pi9Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<i7c> arrayList2 = ((aec) x9cVar2).quick_replies;
                            ArrayList arrayList3 = pi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                i7c i7cVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        oi9Var = null;
                                    } else if (((oi9) arrayList4.get(i6)).a == i7cVar.shortcut_id) {
                                        oi9Var = (oi9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (oi9Var == null) {
                                    oi9Var = new oi9();
                                }
                                oi9Var.a = i7cVar.shortcut_id;
                                oi9Var.b = i7cVar.shortcut;
                                oi9Var.f = i7cVar.count;
                                oi9Var.c = i5;
                                oi9Var.d = i7cVar.top_message;
                                vh7 vh7Var2 = oi9Var.e;
                                if (vh7Var2 != null && vh7Var2.i1() != i7cVar.top_message) {
                                    oi9Var.e = null;
                                }
                                arrayList3.add(oi9Var);
                                pi9Var.a(oi9Var.b);
                            }
                            pi9Var.l();
                            e38.f(pi9Var.a).k(e38.H1, new Object[0]);
                            break;
                        default:
                            pi9 pi9Var3 = this.b;
                            ArrayList arrayList5 = pi9Var3.b;
                            int i7 = pi9Var3.a;
                            i7c i7cVar2 = ((fdc) x9cVar2).quick_reply;
                            oi9 c3 = pi9Var3.c(i7cVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = i7cVar2.shortcut;
                                c3.f = i7cVar2.count;
                                c3.d = i7cVar2.top_message;
                                vh7 vh7Var3 = c3.e;
                                if (vh7Var3 != null && vh7Var3.i1() != i7cVar2.top_message) {
                                    c3.e = null;
                                    long e2 = mfe.h(i7).e();
                                    at7 b03 = at7.b0(i7);
                                    b03.a.b(new ni9((Object) pi9Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                oi9 oi9Var2 = new oi9();
                                oi9Var2.a = i7cVar2.shortcut_id;
                                oi9Var2.b = i7cVar2.shortcut;
                                oi9Var2.f = i7cVar2.count;
                                oi9Var2.d = i7cVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((oi9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(oi9Var2);
                                pi9Var3.a(oi9Var2.b);
                            }
                            pi9Var3.l();
                            e38.f(i7).k(e38.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (x9cVar instanceof fdc) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: mi9
                public final /* synthetic */ pi9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    oi9 oi9Var;
                    byte b32 = b3;
                    pi9 pi9Var = this.b;
                    x9c x9cVar2 = x9cVar;
                    switch (b32) {
                        case 0:
                            int i2 = pi9Var.a;
                            oi9 c = pi9Var.c(((jbc) x9cVar2).shortcut_id);
                            if (c != null) {
                                pi9Var.b.remove(c);
                                pi9Var.a(c.b);
                                int i3 = c.a;
                                at7 b0 = at7.b0(i2);
                                b0.a.b(new rq7(b0, i3, (byte) 5));
                                pi9Var.l();
                                e38.f(i2).k(e38.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            pi9 pi9Var2 = this.b;
                            int i4 = pi9Var2.a;
                            kbc kbcVar = (kbc) x9cVar2;
                            oi9 c2 = pi9Var2.c(kbcVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - kbcVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    pi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = kbcVar.messages;
                                vh7 vh7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(vh7Var != null ? vh7Var.i1() : c2.d)) && c2.e != null) {
                                    pi9Var2.l();
                                    e38.f(i4).k(e38.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = mfe.h(i4).e();
                                    at7 b02 = at7.b0(i4);
                                    b02.a.b(new ni9((Object) pi9Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<i7c> arrayList2 = ((aec) x9cVar2).quick_replies;
                            ArrayList arrayList3 = pi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                i7c i7cVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        oi9Var = null;
                                    } else if (((oi9) arrayList4.get(i6)).a == i7cVar.shortcut_id) {
                                        oi9Var = (oi9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (oi9Var == null) {
                                    oi9Var = new oi9();
                                }
                                oi9Var.a = i7cVar.shortcut_id;
                                oi9Var.b = i7cVar.shortcut;
                                oi9Var.f = i7cVar.count;
                                oi9Var.c = i5;
                                oi9Var.d = i7cVar.top_message;
                                vh7 vh7Var2 = oi9Var.e;
                                if (vh7Var2 != null && vh7Var2.i1() != i7cVar.top_message) {
                                    oi9Var.e = null;
                                }
                                arrayList3.add(oi9Var);
                                pi9Var.a(oi9Var.b);
                            }
                            pi9Var.l();
                            e38.f(pi9Var.a).k(e38.H1, new Object[0]);
                            break;
                        default:
                            pi9 pi9Var3 = this.b;
                            ArrayList arrayList5 = pi9Var3.b;
                            int i7 = pi9Var3.a;
                            i7c i7cVar2 = ((fdc) x9cVar2).quick_reply;
                            oi9 c3 = pi9Var3.c(i7cVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = i7cVar2.shortcut;
                                c3.f = i7cVar2.count;
                                c3.d = i7cVar2.top_message;
                                vh7 vh7Var3 = c3.e;
                                if (vh7Var3 != null && vh7Var3.i1() != i7cVar2.top_message) {
                                    c3.e = null;
                                    long e2 = mfe.h(i7).e();
                                    at7 b03 = at7.b0(i7);
                                    b03.a.b(new ni9((Object) pi9Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                oi9 oi9Var2 = new oi9();
                                oi9Var2.a = i7cVar2.shortcut_id;
                                oi9Var2.b = i7cVar2.shortcut;
                                oi9Var2.f = i7cVar2.count;
                                oi9Var2.d = i7cVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((oi9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(oi9Var2);
                                pi9Var3.a(oi9Var2.b);
                            }
                            pi9Var3.l();
                            e38.f(i7).k(e38.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (x9cVar instanceof jbc) {
            b(new Runnable(this) { // from class: mi9
                public final /* synthetic */ pi9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    oi9 oi9Var;
                    byte b32 = b4;
                    pi9 pi9Var = this.b;
                    x9c x9cVar2 = x9cVar;
                    switch (b32) {
                        case 0:
                            int i2 = pi9Var.a;
                            oi9 c = pi9Var.c(((jbc) x9cVar2).shortcut_id);
                            if (c != null) {
                                pi9Var.b.remove(c);
                                pi9Var.a(c.b);
                                int i3 = c.a;
                                at7 b0 = at7.b0(i2);
                                b0.a.b(new rq7(b0, i3, (byte) 5));
                                pi9Var.l();
                                e38.f(i2).k(e38.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            pi9 pi9Var2 = this.b;
                            int i4 = pi9Var2.a;
                            kbc kbcVar = (kbc) x9cVar2;
                            oi9 c2 = pi9Var2.c(kbcVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - kbcVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    pi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = kbcVar.messages;
                                vh7 vh7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(vh7Var != null ? vh7Var.i1() : c2.d)) && c2.e != null) {
                                    pi9Var2.l();
                                    e38.f(i4).k(e38.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = mfe.h(i4).e();
                                    at7 b02 = at7.b0(i4);
                                    b02.a.b(new ni9((Object) pi9Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<i7c> arrayList2 = ((aec) x9cVar2).quick_replies;
                            ArrayList arrayList3 = pi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                i7c i7cVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        oi9Var = null;
                                    } else if (((oi9) arrayList4.get(i6)).a == i7cVar.shortcut_id) {
                                        oi9Var = (oi9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (oi9Var == null) {
                                    oi9Var = new oi9();
                                }
                                oi9Var.a = i7cVar.shortcut_id;
                                oi9Var.b = i7cVar.shortcut;
                                oi9Var.f = i7cVar.count;
                                oi9Var.c = i5;
                                oi9Var.d = i7cVar.top_message;
                                vh7 vh7Var2 = oi9Var.e;
                                if (vh7Var2 != null && vh7Var2.i1() != i7cVar.top_message) {
                                    oi9Var.e = null;
                                }
                                arrayList3.add(oi9Var);
                                pi9Var.a(oi9Var.b);
                            }
                            pi9Var.l();
                            e38.f(pi9Var.a).k(e38.H1, new Object[0]);
                            break;
                        default:
                            pi9 pi9Var3 = this.b;
                            ArrayList arrayList5 = pi9Var3.b;
                            int i7 = pi9Var3.a;
                            i7c i7cVar2 = ((fdc) x9cVar2).quick_reply;
                            oi9 c3 = pi9Var3.c(i7cVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = i7cVar2.shortcut;
                                c3.f = i7cVar2.count;
                                c3.d = i7cVar2.top_message;
                                vh7 vh7Var3 = c3.e;
                                if (vh7Var3 != null && vh7Var3.i1() != i7cVar2.top_message) {
                                    c3.e = null;
                                    long e2 = mfe.h(i7).e();
                                    at7 b03 = at7.b0(i7);
                                    b03.a.b(new ni9((Object) pi9Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                oi9 oi9Var2 = new oi9();
                                oi9Var2.a = i7cVar2.shortcut_id;
                                oi9Var2.b = i7cVar2.shortcut;
                                oi9Var2.f = i7cVar2.count;
                                oi9Var2.d = i7cVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((oi9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(oi9Var2);
                                pi9Var3.a(oi9Var2.b);
                            }
                            pi9Var3.l();
                            e38.f(i7).k(e38.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(x9cVar instanceof kbc)) {
            return false;
        }
        b(new Runnable(this) { // from class: mi9
            public final /* synthetic */ pi9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oi9 oi9Var;
                byte b32 = b;
                pi9 pi9Var = this.b;
                x9c x9cVar2 = x9cVar;
                switch (b32) {
                    case 0:
                        int i2 = pi9Var.a;
                        oi9 c = pi9Var.c(((jbc) x9cVar2).shortcut_id);
                        if (c != null) {
                            pi9Var.b.remove(c);
                            pi9Var.a(c.b);
                            int i3 = c.a;
                            at7 b0 = at7.b0(i2);
                            b0.a.b(new rq7(b0, i3, (byte) 5));
                            pi9Var.l();
                            e38.f(i2).k(e38.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        pi9 pi9Var2 = this.b;
                        int i4 = pi9Var2.a;
                        kbc kbcVar = (kbc) x9cVar2;
                        oi9 c2 = pi9Var2.c(kbcVar.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - kbcVar.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                pi9Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = kbcVar.messages;
                            vh7 vh7Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(vh7Var != null ? vh7Var.i1() : c2.d)) && c2.e != null) {
                                pi9Var2.l();
                                e38.f(i4).k(e38.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = mfe.h(i4).e();
                                at7 b02 = at7.b0(i4);
                                b02.a.b(new ni9((Object) pi9Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<i7c> arrayList2 = ((aec) x9cVar2).quick_replies;
                        ArrayList arrayList3 = pi9Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            i7c i7cVar = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    oi9Var = null;
                                } else if (((oi9) arrayList4.get(i6)).a == i7cVar.shortcut_id) {
                                    oi9Var = (oi9) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (oi9Var == null) {
                                oi9Var = new oi9();
                            }
                            oi9Var.a = i7cVar.shortcut_id;
                            oi9Var.b = i7cVar.shortcut;
                            oi9Var.f = i7cVar.count;
                            oi9Var.c = i5;
                            oi9Var.d = i7cVar.top_message;
                            vh7 vh7Var2 = oi9Var.e;
                            if (vh7Var2 != null && vh7Var2.i1() != i7cVar.top_message) {
                                oi9Var.e = null;
                            }
                            arrayList3.add(oi9Var);
                            pi9Var.a(oi9Var.b);
                        }
                        pi9Var.l();
                        e38.f(pi9Var.a).k(e38.H1, new Object[0]);
                        break;
                    default:
                        pi9 pi9Var3 = this.b;
                        ArrayList arrayList5 = pi9Var3.b;
                        int i7 = pi9Var3.a;
                        i7c i7cVar2 = ((fdc) x9cVar2).quick_reply;
                        oi9 c3 = pi9Var3.c(i7cVar2.shortcut_id);
                        if (c3 != null) {
                            c3.b = i7cVar2.shortcut;
                            c3.f = i7cVar2.count;
                            c3.d = i7cVar2.top_message;
                            vh7 vh7Var3 = c3.e;
                            if (vh7Var3 != null && vh7Var3.i1() != i7cVar2.top_message) {
                                c3.e = null;
                                long e2 = mfe.h(i7).e();
                                at7 b03 = at7.b0(i7);
                                b03.a.b(new ni9((Object) pi9Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            oi9 oi9Var2 = new oi9();
                            oi9Var2.a = i7cVar2.shortcut_id;
                            oi9Var2.b = i7cVar2.shortcut;
                            oi9Var2.f = i7cVar2.count;
                            oi9Var2.d = i7cVar2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((oi9) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(oi9Var2);
                            pi9Var3.a(oi9Var2.b);
                        }
                        pi9Var3.l();
                        e38.f(i7).k(e38.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        oi9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        b5d b5dVar = new b5d();
        b5dVar.shortcut_id = i;
        b5dVar.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(b5dVar, new cj2((byte) 7));
        l();
        e38.f(i2).k(e38.H1, new Object[0]);
    }

    public final void l() {
        at7 b0 = at7.b0(this.a);
        b0.a.b(new wg9(this, b0, (byte) 10));
    }
}

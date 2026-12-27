// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qh9 {
    public static volatile qh9[] g = new qh9[4];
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

    public qh9(int i) {
        this.a = i;
    }

    public static qh9 f(int i) {
        qh9 qh9Var;
        qh9 qh9Var2 = g[i];
        if (qh9Var2 != null) {
            return qh9Var2;
        }
        synchronized (h[i]) {
            qh9Var = g[i];
            if (qh9Var == null) {
                qh9[] qh9VarArr = g;
                qh9 qh9Var3 = new qh9(i);
                qh9VarArr[i] = qh9Var3;
                qh9Var = qh9Var3;
            }
        }
        return qh9Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        ph9 ph9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ph9Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            ph9Var = (ph9) obj;
            if (TextUtils.equals(str, ph9Var.b)) {
                break;
            }
        }
        if (ph9Var != null) {
            arrayList.remove(ph9Var);
            q28.f(this.a).k(q28.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final ph9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ph9 ph9Var = (ph9) obj;
            if (ph9Var.a == j) {
                return ph9Var;
            }
        }
        return null;
    }

    public final ph9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ph9 ph9Var = (ph9) obj;
            if (TextUtils.equals(str, ph9Var.b)) {
                return ph9Var;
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
            if (!g(((ph9) arrayList2.get(i)).b)) {
                arrayList.add((ph9) arrayList2.get(i));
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
            ms7 b0 = ms7.b0(i2);
            b0.a.b(new dn7((Object) this, (Object) b0, aee.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        g6d g6dVar = new g6d();
        g6dVar.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(g6dVar, new jk5(this, (byte) 22));
                return;
            }
            ph9 ph9Var = (ph9) arrayList.get(i4);
            long s = c57.s(g6dVar.hash, ph9Var.a);
            g6dVar.hash = s;
            String str = ph9Var.b;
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
            long s2 = c57.s(s, j);
            g6dVar.hash = s2;
            long s3 = c57.s(s2, ph9Var.e == null ? 0L : r0.i1());
            g6dVar.hash = s3;
            hh7 hh7Var = ph9Var.e;
            if (hh7Var == null || (message = hh7Var.k) == null || (message.flags & 32768) == 0) {
                g6dVar.hash = c57.s(s3, 0L);
            } else {
                g6dVar.hash = c57.s(s3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final p8c p8cVar, String str, int i) {
        final byte b = 1;
        if (p8cVar instanceof tcc) {
            b(new ug6((Object) this, (Object) ((tcc) p8cVar).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (p8cVar instanceof scc) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: nh9
                public final /* synthetic */ qh9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ph9 ph9Var;
                    byte b3 = b2;
                    qh9 qh9Var = this.b;
                    p8c p8cVar2 = p8cVar;
                    switch (b3) {
                        case 0:
                            int i2 = qh9Var.a;
                            ph9 c = qh9Var.c(((bac) p8cVar2).shortcut_id);
                            if (c != null) {
                                qh9Var.b.remove(c);
                                qh9Var.a(c.b);
                                int i3 = c.a;
                                ms7 b0 = ms7.b0(i2);
                                b0.a.b(new dq7(b0, i3, (byte) 5));
                                qh9Var.l();
                                q28.f(i2).k(q28.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            qh9 qh9Var2 = this.b;
                            int i4 = qh9Var2.a;
                            cac cacVar = (cac) p8cVar2;
                            ph9 c2 = qh9Var2.c(cacVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - cacVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    qh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = cacVar.messages;
                                hh7 hh7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(hh7Var != null ? hh7Var.i1() : c2.d)) && c2.e != null) {
                                    qh9Var2.l();
                                    q28.f(i4).k(q28.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = aee.h(i4).e();
                                    ms7 b02 = ms7.b0(i4);
                                    b02.a.b(new oh9((Object) qh9Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<a6c> arrayList2 = ((scc) p8cVar2).quick_replies;
                            ArrayList arrayList3 = qh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                a6c a6cVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ph9Var = null;
                                    } else if (((ph9) arrayList4.get(i6)).a == a6cVar.shortcut_id) {
                                        ph9Var = (ph9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ph9Var == null) {
                                    ph9Var = new ph9();
                                }
                                ph9Var.a = a6cVar.shortcut_id;
                                ph9Var.b = a6cVar.shortcut;
                                ph9Var.f = a6cVar.count;
                                ph9Var.c = i5;
                                ph9Var.d = a6cVar.top_message;
                                hh7 hh7Var2 = ph9Var.e;
                                if (hh7Var2 != null && hh7Var2.i1() != a6cVar.top_message) {
                                    ph9Var.e = null;
                                }
                                arrayList3.add(ph9Var);
                                qh9Var.a(ph9Var.b);
                            }
                            qh9Var.l();
                            q28.f(qh9Var.a).k(q28.H1, new Object[0]);
                            break;
                        default:
                            qh9 qh9Var3 = this.b;
                            ArrayList arrayList5 = qh9Var3.b;
                            int i7 = qh9Var3.a;
                            a6c a6cVar2 = ((xbc) p8cVar2).quick_reply;
                            ph9 c3 = qh9Var3.c(a6cVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = a6cVar2.shortcut;
                                c3.f = a6cVar2.count;
                                c3.d = a6cVar2.top_message;
                                hh7 hh7Var3 = c3.e;
                                if (hh7Var3 != null && hh7Var3.i1() != a6cVar2.top_message) {
                                    c3.e = null;
                                    long e2 = aee.h(i7).e();
                                    ms7 b03 = ms7.b0(i7);
                                    b03.a.b(new oh9((Object) qh9Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ph9 ph9Var2 = new ph9();
                                ph9Var2.a = a6cVar2.shortcut_id;
                                ph9Var2.b = a6cVar2.shortcut;
                                ph9Var2.f = a6cVar2.count;
                                ph9Var2.d = a6cVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ph9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ph9Var2);
                                qh9Var3.a(ph9Var2.b);
                            }
                            qh9Var3.l();
                            q28.f(i7).k(q28.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (p8cVar instanceof xbc) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: nh9
                public final /* synthetic */ qh9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ph9 ph9Var;
                    byte b32 = b3;
                    qh9 qh9Var = this.b;
                    p8c p8cVar2 = p8cVar;
                    switch (b32) {
                        case 0:
                            int i2 = qh9Var.a;
                            ph9 c = qh9Var.c(((bac) p8cVar2).shortcut_id);
                            if (c != null) {
                                qh9Var.b.remove(c);
                                qh9Var.a(c.b);
                                int i3 = c.a;
                                ms7 b0 = ms7.b0(i2);
                                b0.a.b(new dq7(b0, i3, (byte) 5));
                                qh9Var.l();
                                q28.f(i2).k(q28.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            qh9 qh9Var2 = this.b;
                            int i4 = qh9Var2.a;
                            cac cacVar = (cac) p8cVar2;
                            ph9 c2 = qh9Var2.c(cacVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - cacVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    qh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = cacVar.messages;
                                hh7 hh7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(hh7Var != null ? hh7Var.i1() : c2.d)) && c2.e != null) {
                                    qh9Var2.l();
                                    q28.f(i4).k(q28.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = aee.h(i4).e();
                                    ms7 b02 = ms7.b0(i4);
                                    b02.a.b(new oh9((Object) qh9Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<a6c> arrayList2 = ((scc) p8cVar2).quick_replies;
                            ArrayList arrayList3 = qh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                a6c a6cVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ph9Var = null;
                                    } else if (((ph9) arrayList4.get(i6)).a == a6cVar.shortcut_id) {
                                        ph9Var = (ph9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ph9Var == null) {
                                    ph9Var = new ph9();
                                }
                                ph9Var.a = a6cVar.shortcut_id;
                                ph9Var.b = a6cVar.shortcut;
                                ph9Var.f = a6cVar.count;
                                ph9Var.c = i5;
                                ph9Var.d = a6cVar.top_message;
                                hh7 hh7Var2 = ph9Var.e;
                                if (hh7Var2 != null && hh7Var2.i1() != a6cVar.top_message) {
                                    ph9Var.e = null;
                                }
                                arrayList3.add(ph9Var);
                                qh9Var.a(ph9Var.b);
                            }
                            qh9Var.l();
                            q28.f(qh9Var.a).k(q28.H1, new Object[0]);
                            break;
                        default:
                            qh9 qh9Var3 = this.b;
                            ArrayList arrayList5 = qh9Var3.b;
                            int i7 = qh9Var3.a;
                            a6c a6cVar2 = ((xbc) p8cVar2).quick_reply;
                            ph9 c3 = qh9Var3.c(a6cVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = a6cVar2.shortcut;
                                c3.f = a6cVar2.count;
                                c3.d = a6cVar2.top_message;
                                hh7 hh7Var3 = c3.e;
                                if (hh7Var3 != null && hh7Var3.i1() != a6cVar2.top_message) {
                                    c3.e = null;
                                    long e2 = aee.h(i7).e();
                                    ms7 b03 = ms7.b0(i7);
                                    b03.a.b(new oh9((Object) qh9Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ph9 ph9Var2 = new ph9();
                                ph9Var2.a = a6cVar2.shortcut_id;
                                ph9Var2.b = a6cVar2.shortcut;
                                ph9Var2.f = a6cVar2.count;
                                ph9Var2.d = a6cVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ph9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ph9Var2);
                                qh9Var3.a(ph9Var2.b);
                            }
                            qh9Var3.l();
                            q28.f(i7).k(q28.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (p8cVar instanceof bac) {
            b(new Runnable(this) { // from class: nh9
                public final /* synthetic */ qh9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ph9 ph9Var;
                    byte b32 = b4;
                    qh9 qh9Var = this.b;
                    p8c p8cVar2 = p8cVar;
                    switch (b32) {
                        case 0:
                            int i2 = qh9Var.a;
                            ph9 c = qh9Var.c(((bac) p8cVar2).shortcut_id);
                            if (c != null) {
                                qh9Var.b.remove(c);
                                qh9Var.a(c.b);
                                int i3 = c.a;
                                ms7 b0 = ms7.b0(i2);
                                b0.a.b(new dq7(b0, i3, (byte) 5));
                                qh9Var.l();
                                q28.f(i2).k(q28.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            qh9 qh9Var2 = this.b;
                            int i4 = qh9Var2.a;
                            cac cacVar = (cac) p8cVar2;
                            ph9 c2 = qh9Var2.c(cacVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - cacVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    qh9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = cacVar.messages;
                                hh7 hh7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(hh7Var != null ? hh7Var.i1() : c2.d)) && c2.e != null) {
                                    qh9Var2.l();
                                    q28.f(i4).k(q28.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = aee.h(i4).e();
                                    ms7 b02 = ms7.b0(i4);
                                    b02.a.b(new oh9((Object) qh9Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<a6c> arrayList2 = ((scc) p8cVar2).quick_replies;
                            ArrayList arrayList3 = qh9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                a6c a6cVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ph9Var = null;
                                    } else if (((ph9) arrayList4.get(i6)).a == a6cVar.shortcut_id) {
                                        ph9Var = (ph9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ph9Var == null) {
                                    ph9Var = new ph9();
                                }
                                ph9Var.a = a6cVar.shortcut_id;
                                ph9Var.b = a6cVar.shortcut;
                                ph9Var.f = a6cVar.count;
                                ph9Var.c = i5;
                                ph9Var.d = a6cVar.top_message;
                                hh7 hh7Var2 = ph9Var.e;
                                if (hh7Var2 != null && hh7Var2.i1() != a6cVar.top_message) {
                                    ph9Var.e = null;
                                }
                                arrayList3.add(ph9Var);
                                qh9Var.a(ph9Var.b);
                            }
                            qh9Var.l();
                            q28.f(qh9Var.a).k(q28.H1, new Object[0]);
                            break;
                        default:
                            qh9 qh9Var3 = this.b;
                            ArrayList arrayList5 = qh9Var3.b;
                            int i7 = qh9Var3.a;
                            a6c a6cVar2 = ((xbc) p8cVar2).quick_reply;
                            ph9 c3 = qh9Var3.c(a6cVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = a6cVar2.shortcut;
                                c3.f = a6cVar2.count;
                                c3.d = a6cVar2.top_message;
                                hh7 hh7Var3 = c3.e;
                                if (hh7Var3 != null && hh7Var3.i1() != a6cVar2.top_message) {
                                    c3.e = null;
                                    long e2 = aee.h(i7).e();
                                    ms7 b03 = ms7.b0(i7);
                                    b03.a.b(new oh9((Object) qh9Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ph9 ph9Var2 = new ph9();
                                ph9Var2.a = a6cVar2.shortcut_id;
                                ph9Var2.b = a6cVar2.shortcut;
                                ph9Var2.f = a6cVar2.count;
                                ph9Var2.d = a6cVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ph9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ph9Var2);
                                qh9Var3.a(ph9Var2.b);
                            }
                            qh9Var3.l();
                            q28.f(i7).k(q28.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(p8cVar instanceof cac)) {
            return false;
        }
        b(new Runnable(this) { // from class: nh9
            public final /* synthetic */ qh9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ph9 ph9Var;
                byte b32 = b;
                qh9 qh9Var = this.b;
                p8c p8cVar2 = p8cVar;
                switch (b32) {
                    case 0:
                        int i2 = qh9Var.a;
                        ph9 c = qh9Var.c(((bac) p8cVar2).shortcut_id);
                        if (c != null) {
                            qh9Var.b.remove(c);
                            qh9Var.a(c.b);
                            int i3 = c.a;
                            ms7 b0 = ms7.b0(i2);
                            b0.a.b(new dq7(b0, i3, (byte) 5));
                            qh9Var.l();
                            q28.f(i2).k(q28.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        qh9 qh9Var2 = this.b;
                        int i4 = qh9Var2.a;
                        cac cacVar = (cac) p8cVar2;
                        ph9 c2 = qh9Var2.c(cacVar.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - cacVar.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                qh9Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = cacVar.messages;
                            hh7 hh7Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(hh7Var != null ? hh7Var.i1() : c2.d)) && c2.e != null) {
                                qh9Var2.l();
                                q28.f(i4).k(q28.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = aee.h(i4).e();
                                ms7 b02 = ms7.b0(i4);
                                b02.a.b(new oh9((Object) qh9Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<a6c> arrayList2 = ((scc) p8cVar2).quick_replies;
                        ArrayList arrayList3 = qh9Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            a6c a6cVar = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    ph9Var = null;
                                } else if (((ph9) arrayList4.get(i6)).a == a6cVar.shortcut_id) {
                                    ph9Var = (ph9) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (ph9Var == null) {
                                ph9Var = new ph9();
                            }
                            ph9Var.a = a6cVar.shortcut_id;
                            ph9Var.b = a6cVar.shortcut;
                            ph9Var.f = a6cVar.count;
                            ph9Var.c = i5;
                            ph9Var.d = a6cVar.top_message;
                            hh7 hh7Var2 = ph9Var.e;
                            if (hh7Var2 != null && hh7Var2.i1() != a6cVar.top_message) {
                                ph9Var.e = null;
                            }
                            arrayList3.add(ph9Var);
                            qh9Var.a(ph9Var.b);
                        }
                        qh9Var.l();
                        q28.f(qh9Var.a).k(q28.H1, new Object[0]);
                        break;
                    default:
                        qh9 qh9Var3 = this.b;
                        ArrayList arrayList5 = qh9Var3.b;
                        int i7 = qh9Var3.a;
                        a6c a6cVar2 = ((xbc) p8cVar2).quick_reply;
                        ph9 c3 = qh9Var3.c(a6cVar2.shortcut_id);
                        if (c3 != null) {
                            c3.b = a6cVar2.shortcut;
                            c3.f = a6cVar2.count;
                            c3.d = a6cVar2.top_message;
                            hh7 hh7Var3 = c3.e;
                            if (hh7Var3 != null && hh7Var3.i1() != a6cVar2.top_message) {
                                c3.e = null;
                                long e2 = aee.h(i7).e();
                                ms7 b03 = ms7.b0(i7);
                                b03.a.b(new oh9((Object) qh9Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            ph9 ph9Var2 = new ph9();
                            ph9Var2.a = a6cVar2.shortcut_id;
                            ph9Var2.b = a6cVar2.shortcut;
                            ph9Var2.f = a6cVar2.count;
                            ph9Var2.d = a6cVar2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((ph9) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(ph9Var2);
                            qh9Var3.a(ph9Var2.b);
                        }
                        qh9Var3.l();
                        q28.f(i7).k(q28.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        ph9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        t3d t3dVar = new t3d();
        t3dVar.shortcut_id = i;
        t3dVar.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(t3dVar, new bj2((byte) 7));
        l();
        q28.f(i2).k(q28.H1, new Object[0]);
    }

    public final void l() {
        ms7 b0 = ms7.b0(this.a);
        b0.a.b(new eg9(this, b0, (byte) 7));
    }
}

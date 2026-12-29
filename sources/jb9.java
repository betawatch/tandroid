// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jb9 {
    public static volatile jb9[] g = new jb9[4];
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

    public jb9(int i) {
        this.a = i;
    }

    public static jb9 f(int i) {
        jb9 jb9Var;
        jb9 jb9Var2 = g[i];
        if (jb9Var2 != null) {
            return jb9Var2;
        }
        synchronized (h[i]) {
            jb9Var = g[i];
            if (jb9Var == null) {
                jb9[] jb9VarArr = g;
                jb9 jb9Var3 = new jb9(i);
                jb9VarArr[i] = jb9Var3;
                jb9Var = jb9Var3;
            }
        }
        return jb9Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        ib9 ib9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ib9Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            ib9Var = (ib9) obj;
            if (TextUtils.equals(str, ib9Var.b)) {
                break;
            }
        }
        if (ib9Var != null) {
            arrayList.remove(ib9Var);
            ex7.f(this.a).k(ex7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final ib9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ib9 ib9Var = (ib9) obj;
            if (ib9Var.a == j) {
                return ib9Var;
            }
        }
        return null;
    }

    public final ib9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ib9 ib9Var = (ib9) obj;
            if (TextUtils.equals(str, ib9Var.b)) {
                return ib9Var;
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
            if (!g(((ib9) arrayList2.get(i)).b)) {
                arrayList.add((ib9) arrayList2.get(i));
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
            cn7 c0 = cn7.c0(i2);
            c0.a.b(new qh7((Object) this, (Object) c0, t9f.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        l2e l2eVar = new l2e();
        l2eVar.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(l2eVar, new yj5(this, (byte) 21));
                return;
            }
            ib9 ib9Var = (ib9) arrayList.get(i4);
            long s = zz6.s(l2eVar.hash, ib9Var.a);
            l2eVar.hash = s;
            String str = ib9Var.b;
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
            long s2 = zz6.s(s, j);
            l2eVar.hash = s2;
            long s3 = zz6.s(s2, ib9Var.e == null ? 0L : r0.j1());
            l2eVar.hash = s3;
            dc7 dc7Var = ib9Var.e;
            if (dc7Var == null || (message = dc7Var.k) == null || (message.flags & 32768) == 0) {
                l2eVar.hash = zz6.s(s3, 0L);
            } else {
                l2eVar.hash = zz6.s(s3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final rvc rvcVar, String str, int i) {
        final byte b = 1;
        if (rvcVar instanceof wzc) {
            b(new ya6((Object) this, (Object) ((wzc) rvcVar).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (rvcVar instanceof vzc) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: gb9
                public final /* synthetic */ jb9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ib9 ib9Var;
                    byte b3 = b2;
                    jb9 jb9Var = this.b;
                    rvc rvcVar2 = rvcVar;
                    switch (b3) {
                        case 0:
                            int i2 = jb9Var.a;
                            ib9 c = jb9Var.c(((dxc) rvcVar2).shortcut_id);
                            if (c != null) {
                                jb9Var.b.remove(c);
                                jb9Var.a(c.b);
                                int i3 = c.a;
                                cn7 c0 = cn7.c0(i2);
                                c0.a.b(new tk7(c0, i3, (byte) 5));
                                jb9Var.l();
                                ex7.f(i2).k(ex7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            jb9 jb9Var2 = this.b;
                            int i4 = jb9Var2.a;
                            exc excVar = (exc) rvcVar2;
                            ib9 c2 = jb9Var2.c(excVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - excVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    jb9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = excVar.messages;
                                dc7 dc7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(dc7Var != null ? dc7Var.j1() : c2.d)) && c2.e != null) {
                                    jb9Var2.l();
                                    ex7.f(i4).k(ex7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = t9f.h(i4).e();
                                    cn7 c02 = cn7.c0(i4);
                                    c02.a.b(new hb9((Object) jb9Var2, (Object) c02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<tnc> arrayList2 = ((vzc) rvcVar2).quick_replies;
                            ArrayList arrayList3 = jb9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                tnc tncVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ib9Var = null;
                                    } else if (((ib9) arrayList4.get(i6)).a == tncVar.shortcut_id) {
                                        ib9Var = (ib9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ib9Var == null) {
                                    ib9Var = new ib9();
                                }
                                ib9Var.a = tncVar.shortcut_id;
                                ib9Var.b = tncVar.shortcut;
                                ib9Var.f = tncVar.count;
                                ib9Var.c = i5;
                                ib9Var.d = tncVar.top_message;
                                dc7 dc7Var2 = ib9Var.e;
                                if (dc7Var2 != null && dc7Var2.j1() != tncVar.top_message) {
                                    ib9Var.e = null;
                                }
                                arrayList3.add(ib9Var);
                                jb9Var.a(ib9Var.b);
                            }
                            jb9Var.l();
                            ex7.f(jb9Var.a).k(ex7.H1, new Object[0]);
                            break;
                        default:
                            jb9 jb9Var3 = this.b;
                            ArrayList arrayList5 = jb9Var3.b;
                            int i7 = jb9Var3.a;
                            tnc tncVar2 = ((azc) rvcVar2).quick_reply;
                            ib9 c3 = jb9Var3.c(tncVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tncVar2.shortcut;
                                c3.f = tncVar2.count;
                                c3.d = tncVar2.top_message;
                                dc7 dc7Var3 = c3.e;
                                if (dc7Var3 != null && dc7Var3.j1() != tncVar2.top_message) {
                                    c3.e = null;
                                    long e2 = t9f.h(i7).e();
                                    cn7 c03 = cn7.c0(i7);
                                    c03.a.b(new hb9((Object) jb9Var3, (Object) c03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ib9 ib9Var2 = new ib9();
                                ib9Var2.a = tncVar2.shortcut_id;
                                ib9Var2.b = tncVar2.shortcut;
                                ib9Var2.f = tncVar2.count;
                                ib9Var2.d = tncVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ib9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ib9Var2);
                                jb9Var3.a(ib9Var2.b);
                            }
                            jb9Var3.l();
                            ex7.f(i7).k(ex7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (rvcVar instanceof azc) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: gb9
                public final /* synthetic */ jb9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ib9 ib9Var;
                    byte b32 = b3;
                    jb9 jb9Var = this.b;
                    rvc rvcVar2 = rvcVar;
                    switch (b32) {
                        case 0:
                            int i2 = jb9Var.a;
                            ib9 c = jb9Var.c(((dxc) rvcVar2).shortcut_id);
                            if (c != null) {
                                jb9Var.b.remove(c);
                                jb9Var.a(c.b);
                                int i3 = c.a;
                                cn7 c0 = cn7.c0(i2);
                                c0.a.b(new tk7(c0, i3, (byte) 5));
                                jb9Var.l();
                                ex7.f(i2).k(ex7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            jb9 jb9Var2 = this.b;
                            int i4 = jb9Var2.a;
                            exc excVar = (exc) rvcVar2;
                            ib9 c2 = jb9Var2.c(excVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - excVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    jb9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = excVar.messages;
                                dc7 dc7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(dc7Var != null ? dc7Var.j1() : c2.d)) && c2.e != null) {
                                    jb9Var2.l();
                                    ex7.f(i4).k(ex7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = t9f.h(i4).e();
                                    cn7 c02 = cn7.c0(i4);
                                    c02.a.b(new hb9((Object) jb9Var2, (Object) c02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<tnc> arrayList2 = ((vzc) rvcVar2).quick_replies;
                            ArrayList arrayList3 = jb9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                tnc tncVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ib9Var = null;
                                    } else if (((ib9) arrayList4.get(i6)).a == tncVar.shortcut_id) {
                                        ib9Var = (ib9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ib9Var == null) {
                                    ib9Var = new ib9();
                                }
                                ib9Var.a = tncVar.shortcut_id;
                                ib9Var.b = tncVar.shortcut;
                                ib9Var.f = tncVar.count;
                                ib9Var.c = i5;
                                ib9Var.d = tncVar.top_message;
                                dc7 dc7Var2 = ib9Var.e;
                                if (dc7Var2 != null && dc7Var2.j1() != tncVar.top_message) {
                                    ib9Var.e = null;
                                }
                                arrayList3.add(ib9Var);
                                jb9Var.a(ib9Var.b);
                            }
                            jb9Var.l();
                            ex7.f(jb9Var.a).k(ex7.H1, new Object[0]);
                            break;
                        default:
                            jb9 jb9Var3 = this.b;
                            ArrayList arrayList5 = jb9Var3.b;
                            int i7 = jb9Var3.a;
                            tnc tncVar2 = ((azc) rvcVar2).quick_reply;
                            ib9 c3 = jb9Var3.c(tncVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tncVar2.shortcut;
                                c3.f = tncVar2.count;
                                c3.d = tncVar2.top_message;
                                dc7 dc7Var3 = c3.e;
                                if (dc7Var3 != null && dc7Var3.j1() != tncVar2.top_message) {
                                    c3.e = null;
                                    long e2 = t9f.h(i7).e();
                                    cn7 c03 = cn7.c0(i7);
                                    c03.a.b(new hb9((Object) jb9Var3, (Object) c03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ib9 ib9Var2 = new ib9();
                                ib9Var2.a = tncVar2.shortcut_id;
                                ib9Var2.b = tncVar2.shortcut;
                                ib9Var2.f = tncVar2.count;
                                ib9Var2.d = tncVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ib9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ib9Var2);
                                jb9Var3.a(ib9Var2.b);
                            }
                            jb9Var3.l();
                            ex7.f(i7).k(ex7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (rvcVar instanceof dxc) {
            b(new Runnable(this) { // from class: gb9
                public final /* synthetic */ jb9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ib9 ib9Var;
                    byte b32 = b4;
                    jb9 jb9Var = this.b;
                    rvc rvcVar2 = rvcVar;
                    switch (b32) {
                        case 0:
                            int i2 = jb9Var.a;
                            ib9 c = jb9Var.c(((dxc) rvcVar2).shortcut_id);
                            if (c != null) {
                                jb9Var.b.remove(c);
                                jb9Var.a(c.b);
                                int i3 = c.a;
                                cn7 c0 = cn7.c0(i2);
                                c0.a.b(new tk7(c0, i3, (byte) 5));
                                jb9Var.l();
                                ex7.f(i2).k(ex7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            jb9 jb9Var2 = this.b;
                            int i4 = jb9Var2.a;
                            exc excVar = (exc) rvcVar2;
                            ib9 c2 = jb9Var2.c(excVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - excVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    jb9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = excVar.messages;
                                dc7 dc7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(dc7Var != null ? dc7Var.j1() : c2.d)) && c2.e != null) {
                                    jb9Var2.l();
                                    ex7.f(i4).k(ex7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = t9f.h(i4).e();
                                    cn7 c02 = cn7.c0(i4);
                                    c02.a.b(new hb9((Object) jb9Var2, (Object) c02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<tnc> arrayList2 = ((vzc) rvcVar2).quick_replies;
                            ArrayList arrayList3 = jb9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                tnc tncVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ib9Var = null;
                                    } else if (((ib9) arrayList4.get(i6)).a == tncVar.shortcut_id) {
                                        ib9Var = (ib9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ib9Var == null) {
                                    ib9Var = new ib9();
                                }
                                ib9Var.a = tncVar.shortcut_id;
                                ib9Var.b = tncVar.shortcut;
                                ib9Var.f = tncVar.count;
                                ib9Var.c = i5;
                                ib9Var.d = tncVar.top_message;
                                dc7 dc7Var2 = ib9Var.e;
                                if (dc7Var2 != null && dc7Var2.j1() != tncVar.top_message) {
                                    ib9Var.e = null;
                                }
                                arrayList3.add(ib9Var);
                                jb9Var.a(ib9Var.b);
                            }
                            jb9Var.l();
                            ex7.f(jb9Var.a).k(ex7.H1, new Object[0]);
                            break;
                        default:
                            jb9 jb9Var3 = this.b;
                            ArrayList arrayList5 = jb9Var3.b;
                            int i7 = jb9Var3.a;
                            tnc tncVar2 = ((azc) rvcVar2).quick_reply;
                            ib9 c3 = jb9Var3.c(tncVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tncVar2.shortcut;
                                c3.f = tncVar2.count;
                                c3.d = tncVar2.top_message;
                                dc7 dc7Var3 = c3.e;
                                if (dc7Var3 != null && dc7Var3.j1() != tncVar2.top_message) {
                                    c3.e = null;
                                    long e2 = t9f.h(i7).e();
                                    cn7 c03 = cn7.c0(i7);
                                    c03.a.b(new hb9((Object) jb9Var3, (Object) c03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ib9 ib9Var2 = new ib9();
                                ib9Var2.a = tncVar2.shortcut_id;
                                ib9Var2.b = tncVar2.shortcut;
                                ib9Var2.f = tncVar2.count;
                                ib9Var2.d = tncVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ib9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ib9Var2);
                                jb9Var3.a(ib9Var2.b);
                            }
                            jb9Var3.l();
                            ex7.f(i7).k(ex7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(rvcVar instanceof exc)) {
            return false;
        }
        b(new Runnable(this) { // from class: gb9
            public final /* synthetic */ jb9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ib9 ib9Var;
                byte b32 = b;
                jb9 jb9Var = this.b;
                rvc rvcVar2 = rvcVar;
                switch (b32) {
                    case 0:
                        int i2 = jb9Var.a;
                        ib9 c = jb9Var.c(((dxc) rvcVar2).shortcut_id);
                        if (c != null) {
                            jb9Var.b.remove(c);
                            jb9Var.a(c.b);
                            int i3 = c.a;
                            cn7 c0 = cn7.c0(i2);
                            c0.a.b(new tk7(c0, i3, (byte) 5));
                            jb9Var.l();
                            ex7.f(i2).k(ex7.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        jb9 jb9Var2 = this.b;
                        int i4 = jb9Var2.a;
                        exc excVar = (exc) rvcVar2;
                        ib9 c2 = jb9Var2.c(excVar.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - excVar.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                jb9Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = excVar.messages;
                            dc7 dc7Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(dc7Var != null ? dc7Var.j1() : c2.d)) && c2.e != null) {
                                jb9Var2.l();
                                ex7.f(i4).k(ex7.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = t9f.h(i4).e();
                                cn7 c02 = cn7.c0(i4);
                                c02.a.b(new hb9((Object) jb9Var2, (Object) c02, (Object) c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<tnc> arrayList2 = ((vzc) rvcVar2).quick_replies;
                        ArrayList arrayList3 = jb9Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            tnc tncVar = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    ib9Var = null;
                                } else if (((ib9) arrayList4.get(i6)).a == tncVar.shortcut_id) {
                                    ib9Var = (ib9) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (ib9Var == null) {
                                ib9Var = new ib9();
                            }
                            ib9Var.a = tncVar.shortcut_id;
                            ib9Var.b = tncVar.shortcut;
                            ib9Var.f = tncVar.count;
                            ib9Var.c = i5;
                            ib9Var.d = tncVar.top_message;
                            dc7 dc7Var2 = ib9Var.e;
                            if (dc7Var2 != null && dc7Var2.j1() != tncVar.top_message) {
                                ib9Var.e = null;
                            }
                            arrayList3.add(ib9Var);
                            jb9Var.a(ib9Var.b);
                        }
                        jb9Var.l();
                        ex7.f(jb9Var.a).k(ex7.H1, new Object[0]);
                        break;
                    default:
                        jb9 jb9Var3 = this.b;
                        ArrayList arrayList5 = jb9Var3.b;
                        int i7 = jb9Var3.a;
                        tnc tncVar2 = ((azc) rvcVar2).quick_reply;
                        ib9 c3 = jb9Var3.c(tncVar2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tncVar2.shortcut;
                            c3.f = tncVar2.count;
                            c3.d = tncVar2.top_message;
                            dc7 dc7Var3 = c3.e;
                            if (dc7Var3 != null && dc7Var3.j1() != tncVar2.top_message) {
                                c3.e = null;
                                long e2 = t9f.h(i7).e();
                                cn7 c03 = cn7.c0(i7);
                                c03.a.b(new hb9((Object) jb9Var3, (Object) c03, (Object) c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            ib9 ib9Var2 = new ib9();
                            ib9Var2.a = tncVar2.shortcut_id;
                            ib9Var2.b = tncVar2.shortcut;
                            ib9Var2.f = tncVar2.count;
                            ib9Var2.d = tncVar2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((ib9) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(ib9Var2);
                            jb9Var3.a(ib9Var2.b);
                        }
                        jb9Var3.l();
                        ex7.f(i7).k(ex7.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        ib9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        yzd yzdVar = new yzd();
        yzdVar.shortcut_id = i;
        yzdVar.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(yzdVar, new bg1((byte) 9));
        l();
        ex7.f(i2).k(ex7.H1, new Object[0]);
    }

    public final void l() {
        cn7 c0 = cn7.c0(this.a);
        c0.a.b(new n99(this, c0, (byte) 12));
    }
}

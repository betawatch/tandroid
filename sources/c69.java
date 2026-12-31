// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c69 {
    public static volatile c69[] g = new c69[4];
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

    public c69(int i) {
        this.a = i;
    }

    public static c69 f(int i) {
        c69 c69Var;
        c69 c69Var2 = g[i];
        if (c69Var2 != null) {
            return c69Var2;
        }
        synchronized (h[i]) {
            c69Var = g[i];
            if (c69Var == null) {
                c69[] c69VarArr = g;
                c69 c69Var3 = new c69(i);
                c69VarArr[i] = c69Var3;
                c69Var = c69Var3;
            }
        }
        return c69Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        b69 b69Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                b69Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            b69Var = (b69) obj;
            if (TextUtils.equals(str, b69Var.b)) {
                break;
            }
        }
        if (b69Var != null) {
            arrayList.remove(b69Var);
            ws7.f(this.a).k(ws7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final b69 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b69 b69Var = (b69) obj;
            if (b69Var.a == j) {
                return b69Var;
            }
        }
        return null;
    }

    public final b69 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b69 b69Var = (b69) obj;
            if (TextUtils.equals(str, b69Var.b)) {
                return b69Var;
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
            if (!g(((b69) arrayList2.get(i)).b)) {
                arrayList.add((b69) arrayList2.get(i));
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
        fac facVar;
        if (this.e || this.f) {
            return;
        }
        int i = 1;
        this.e = true;
        int i2 = this.a;
        if (z) {
            wi7 c0 = wi7.c0(i2);
            c0.a.b(new dd7((Object) this, (Object) c0, zhf.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        mbe mbeVar = new mbe();
        mbeVar.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(mbeVar, new zg5(this, (byte) 21));
                return;
            }
            b69 b69Var = (b69) arrayList.get(i4);
            long s = cw6.s(mbeVar.hash, b69Var.a);
            mbeVar.hash = s;
            String str = b69Var.b;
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
            long s2 = cw6.s(s, j);
            mbeVar.hash = s2;
            long s3 = cw6.s(s2, b69Var.e == null ? 0L : r0.j1());
            mbeVar.hash = s3;
            z77 z77Var = b69Var.e;
            if (z77Var == null || (facVar = z77Var.k) == null || (facVar.flags & 32768) == 0) {
                mbeVar.hash = cw6.s(s3, 0L);
            } else {
                mbeVar.hash = cw6.s(s3, facVar.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final a2d a2dVar, String str, int i) {
        final byte b = 1;
        if (a2dVar instanceof e6d) {
            b(new l76((Object) this, (Object) ((e6d) a2dVar).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (a2dVar instanceof d6d) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: z59
                public final /* synthetic */ c69 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b69 b69Var;
                    byte b3 = b2;
                    c69 c69Var = this.b;
                    a2d a2dVar2 = a2dVar;
                    switch (b3) {
                        case 0:
                            int i2 = c69Var.a;
                            b69 c = c69Var.c(((m3d) a2dVar2).shortcut_id);
                            if (c != null) {
                                c69Var.b.remove(c);
                                c69Var.a(c.b);
                                int i3 = c.a;
                                wi7 c0 = wi7.c0(i2);
                                c0.a.b(new mg7(c0, i3, (byte) 5));
                                c69Var.l();
                                ws7.f(i2).k(ws7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            c69 c69Var2 = this.b;
                            int i4 = c69Var2.a;
                            n3d n3dVar = (n3d) a2dVar2;
                            b69 c2 = c69Var2.c(n3dVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - n3dVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    c69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = n3dVar.messages;
                                z77 z77Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(z77Var != null ? z77Var.j1() : c2.d)) && c2.e != null) {
                                    c69Var2.l();
                                    ws7.f(i4).k(ws7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = zhf.h(i4).e();
                                    wi7 c02 = wi7.c0(i4);
                                    c02.a.b(new a69(c69Var2, c02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<pqc> arrayList2 = ((d6d) a2dVar2).quick_replies;
                            ArrayList arrayList3 = c69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                pqc pqcVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        b69Var = null;
                                    } else if (((b69) arrayList4.get(i6)).a == pqcVar.shortcut_id) {
                                        b69Var = (b69) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (b69Var == null) {
                                    b69Var = new b69();
                                }
                                b69Var.a = pqcVar.shortcut_id;
                                b69Var.b = pqcVar.shortcut;
                                b69Var.f = pqcVar.count;
                                b69Var.c = i5;
                                b69Var.d = pqcVar.top_message;
                                z77 z77Var2 = b69Var.e;
                                if (z77Var2 != null && z77Var2.j1() != pqcVar.top_message) {
                                    b69Var.e = null;
                                }
                                arrayList3.add(b69Var);
                                c69Var.a(b69Var.b);
                            }
                            c69Var.l();
                            ws7.f(c69Var.a).k(ws7.H1, new Object[0]);
                            break;
                        default:
                            c69 c69Var3 = this.b;
                            ArrayList arrayList5 = c69Var3.b;
                            int i7 = c69Var3.a;
                            pqc pqcVar2 = ((i5d) a2dVar2).quick_reply;
                            b69 c3 = c69Var3.c(pqcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = pqcVar2.shortcut;
                                c3.f = pqcVar2.count;
                                c3.d = pqcVar2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.j1() != pqcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = zhf.h(i7).e();
                                    wi7 c03 = wi7.c0(i7);
                                    c03.a.b(new a69(c69Var3, c03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                b69 b69Var2 = new b69();
                                b69Var2.a = pqcVar2.shortcut_id;
                                b69Var2.b = pqcVar2.shortcut;
                                b69Var2.f = pqcVar2.count;
                                b69Var2.d = pqcVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((b69) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(b69Var2);
                                c69Var3.a(b69Var2.b);
                            }
                            c69Var3.l();
                            ws7.f(i7).k(ws7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (a2dVar instanceof i5d) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: z59
                public final /* synthetic */ c69 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b69 b69Var;
                    byte b32 = b3;
                    c69 c69Var = this.b;
                    a2d a2dVar2 = a2dVar;
                    switch (b32) {
                        case 0:
                            int i2 = c69Var.a;
                            b69 c = c69Var.c(((m3d) a2dVar2).shortcut_id);
                            if (c != null) {
                                c69Var.b.remove(c);
                                c69Var.a(c.b);
                                int i3 = c.a;
                                wi7 c0 = wi7.c0(i2);
                                c0.a.b(new mg7(c0, i3, (byte) 5));
                                c69Var.l();
                                ws7.f(i2).k(ws7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            c69 c69Var2 = this.b;
                            int i4 = c69Var2.a;
                            n3d n3dVar = (n3d) a2dVar2;
                            b69 c2 = c69Var2.c(n3dVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - n3dVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    c69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = n3dVar.messages;
                                z77 z77Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(z77Var != null ? z77Var.j1() : c2.d)) && c2.e != null) {
                                    c69Var2.l();
                                    ws7.f(i4).k(ws7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = zhf.h(i4).e();
                                    wi7 c02 = wi7.c0(i4);
                                    c02.a.b(new a69(c69Var2, c02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<pqc> arrayList2 = ((d6d) a2dVar2).quick_replies;
                            ArrayList arrayList3 = c69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                pqc pqcVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        b69Var = null;
                                    } else if (((b69) arrayList4.get(i6)).a == pqcVar.shortcut_id) {
                                        b69Var = (b69) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (b69Var == null) {
                                    b69Var = new b69();
                                }
                                b69Var.a = pqcVar.shortcut_id;
                                b69Var.b = pqcVar.shortcut;
                                b69Var.f = pqcVar.count;
                                b69Var.c = i5;
                                b69Var.d = pqcVar.top_message;
                                z77 z77Var2 = b69Var.e;
                                if (z77Var2 != null && z77Var2.j1() != pqcVar.top_message) {
                                    b69Var.e = null;
                                }
                                arrayList3.add(b69Var);
                                c69Var.a(b69Var.b);
                            }
                            c69Var.l();
                            ws7.f(c69Var.a).k(ws7.H1, new Object[0]);
                            break;
                        default:
                            c69 c69Var3 = this.b;
                            ArrayList arrayList5 = c69Var3.b;
                            int i7 = c69Var3.a;
                            pqc pqcVar2 = ((i5d) a2dVar2).quick_reply;
                            b69 c3 = c69Var3.c(pqcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = pqcVar2.shortcut;
                                c3.f = pqcVar2.count;
                                c3.d = pqcVar2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.j1() != pqcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = zhf.h(i7).e();
                                    wi7 c03 = wi7.c0(i7);
                                    c03.a.b(new a69(c69Var3, c03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                b69 b69Var2 = new b69();
                                b69Var2.a = pqcVar2.shortcut_id;
                                b69Var2.b = pqcVar2.shortcut;
                                b69Var2.f = pqcVar2.count;
                                b69Var2.d = pqcVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((b69) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(b69Var2);
                                c69Var3.a(b69Var2.b);
                            }
                            c69Var3.l();
                            ws7.f(i7).k(ws7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (a2dVar instanceof m3d) {
            b(new Runnable(this) { // from class: z59
                public final /* synthetic */ c69 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b69 b69Var;
                    byte b32 = b4;
                    c69 c69Var = this.b;
                    a2d a2dVar2 = a2dVar;
                    switch (b32) {
                        case 0:
                            int i2 = c69Var.a;
                            b69 c = c69Var.c(((m3d) a2dVar2).shortcut_id);
                            if (c != null) {
                                c69Var.b.remove(c);
                                c69Var.a(c.b);
                                int i3 = c.a;
                                wi7 c0 = wi7.c0(i2);
                                c0.a.b(new mg7(c0, i3, (byte) 5));
                                c69Var.l();
                                ws7.f(i2).k(ws7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            c69 c69Var2 = this.b;
                            int i4 = c69Var2.a;
                            n3d n3dVar = (n3d) a2dVar2;
                            b69 c2 = c69Var2.c(n3dVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - n3dVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    c69Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = n3dVar.messages;
                                z77 z77Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(z77Var != null ? z77Var.j1() : c2.d)) && c2.e != null) {
                                    c69Var2.l();
                                    ws7.f(i4).k(ws7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = zhf.h(i4).e();
                                    wi7 c02 = wi7.c0(i4);
                                    c02.a.b(new a69(c69Var2, c02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<pqc> arrayList2 = ((d6d) a2dVar2).quick_replies;
                            ArrayList arrayList3 = c69Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                pqc pqcVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        b69Var = null;
                                    } else if (((b69) arrayList4.get(i6)).a == pqcVar.shortcut_id) {
                                        b69Var = (b69) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (b69Var == null) {
                                    b69Var = new b69();
                                }
                                b69Var.a = pqcVar.shortcut_id;
                                b69Var.b = pqcVar.shortcut;
                                b69Var.f = pqcVar.count;
                                b69Var.c = i5;
                                b69Var.d = pqcVar.top_message;
                                z77 z77Var2 = b69Var.e;
                                if (z77Var2 != null && z77Var2.j1() != pqcVar.top_message) {
                                    b69Var.e = null;
                                }
                                arrayList3.add(b69Var);
                                c69Var.a(b69Var.b);
                            }
                            c69Var.l();
                            ws7.f(c69Var.a).k(ws7.H1, new Object[0]);
                            break;
                        default:
                            c69 c69Var3 = this.b;
                            ArrayList arrayList5 = c69Var3.b;
                            int i7 = c69Var3.a;
                            pqc pqcVar2 = ((i5d) a2dVar2).quick_reply;
                            b69 c3 = c69Var3.c(pqcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = pqcVar2.shortcut;
                                c3.f = pqcVar2.count;
                                c3.d = pqcVar2.top_message;
                                z77 z77Var3 = c3.e;
                                if (z77Var3 != null && z77Var3.j1() != pqcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = zhf.h(i7).e();
                                    wi7 c03 = wi7.c0(i7);
                                    c03.a.b(new a69(c69Var3, c03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                b69 b69Var2 = new b69();
                                b69Var2.a = pqcVar2.shortcut_id;
                                b69Var2.b = pqcVar2.shortcut;
                                b69Var2.f = pqcVar2.count;
                                b69Var2.d = pqcVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((b69) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(b69Var2);
                                c69Var3.a(b69Var2.b);
                            }
                            c69Var3.l();
                            ws7.f(i7).k(ws7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(a2dVar instanceof n3d)) {
            return false;
        }
        b(new Runnable(this) { // from class: z59
            public final /* synthetic */ c69 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b69 b69Var;
                byte b32 = b;
                c69 c69Var = this.b;
                a2d a2dVar2 = a2dVar;
                switch (b32) {
                    case 0:
                        int i2 = c69Var.a;
                        b69 c = c69Var.c(((m3d) a2dVar2).shortcut_id);
                        if (c != null) {
                            c69Var.b.remove(c);
                            c69Var.a(c.b);
                            int i3 = c.a;
                            wi7 c0 = wi7.c0(i2);
                            c0.a.b(new mg7(c0, i3, (byte) 5));
                            c69Var.l();
                            ws7.f(i2).k(ws7.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        c69 c69Var2 = this.b;
                        int i4 = c69Var2.a;
                        n3d n3dVar = (n3d) a2dVar2;
                        b69 c2 = c69Var2.c(n3dVar.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - n3dVar.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                c69Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = n3dVar.messages;
                            z77 z77Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(z77Var != null ? z77Var.j1() : c2.d)) && c2.e != null) {
                                c69Var2.l();
                                ws7.f(i4).k(ws7.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = zhf.h(i4).e();
                                wi7 c02 = wi7.c0(i4);
                                c02.a.b(new a69(c69Var2, c02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<pqc> arrayList2 = ((d6d) a2dVar2).quick_replies;
                        ArrayList arrayList3 = c69Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            pqc pqcVar = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    b69Var = null;
                                } else if (((b69) arrayList4.get(i6)).a == pqcVar.shortcut_id) {
                                    b69Var = (b69) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (b69Var == null) {
                                b69Var = new b69();
                            }
                            b69Var.a = pqcVar.shortcut_id;
                            b69Var.b = pqcVar.shortcut;
                            b69Var.f = pqcVar.count;
                            b69Var.c = i5;
                            b69Var.d = pqcVar.top_message;
                            z77 z77Var2 = b69Var.e;
                            if (z77Var2 != null && z77Var2.j1() != pqcVar.top_message) {
                                b69Var.e = null;
                            }
                            arrayList3.add(b69Var);
                            c69Var.a(b69Var.b);
                        }
                        c69Var.l();
                        ws7.f(c69Var.a).k(ws7.H1, new Object[0]);
                        break;
                    default:
                        c69 c69Var3 = this.b;
                        ArrayList arrayList5 = c69Var3.b;
                        int i7 = c69Var3.a;
                        pqc pqcVar2 = ((i5d) a2dVar2).quick_reply;
                        b69 c3 = c69Var3.c(pqcVar2.shortcut_id);
                        if (c3 != null) {
                            c3.b = pqcVar2.shortcut;
                            c3.f = pqcVar2.count;
                            c3.d = pqcVar2.top_message;
                            z77 z77Var3 = c3.e;
                            if (z77Var3 != null && z77Var3.j1() != pqcVar2.top_message) {
                                c3.e = null;
                                long e2 = zhf.h(i7).e();
                                wi7 c03 = wi7.c0(i7);
                                c03.a.b(new a69(c69Var3, c03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            b69 b69Var2 = new b69();
                            b69Var2.a = pqcVar2.shortcut_id;
                            b69Var2.b = pqcVar2.shortcut;
                            b69Var2.f = pqcVar2.count;
                            b69Var2.d = pqcVar2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((b69) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(b69Var2);
                            c69Var3.a(b69Var2.b);
                        }
                        c69Var3.l();
                        ws7.f(i7).k(ws7.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        b69 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        z8e z8eVar = new z8e();
        z8eVar.shortcut_id = i;
        z8eVar.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(z8eVar, new mf1((byte) 9));
        l();
        ws7.f(i2).k(ws7.H1, new Object[0]);
    }

    public final void l() {
        wi7 c0 = wi7.c0(this.a);
        c0.a.b(new e49(this, c0, (byte) 12));
    }
}

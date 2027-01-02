// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p29 {
    public static volatile p29[] g = new p29[4];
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

    public p29(int i) {
        this.a = i;
    }

    public static p29 f(int i) {
        p29 p29Var;
        p29 p29Var2 = g[i];
        if (p29Var2 != null) {
            return p29Var2;
        }
        synchronized (h[i]) {
            p29Var = g[i];
            if (p29Var == null) {
                p29[] p29VarArr = g;
                p29 p29Var3 = new p29(i);
                p29VarArr[i] = p29Var3;
                p29Var = p29Var3;
            }
        }
        return p29Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        o29 o29Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                o29Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            o29Var = (o29) obj;
            if (TextUtils.equals(str, o29Var.b)) {
                break;
            }
        }
        if (o29Var != null) {
            arrayList.remove(o29Var);
            jq7.f(this.a).k(jq7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final o29 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o29 o29Var = (o29) obj;
            if (o29Var.a == j) {
                return o29Var;
            }
        }
        return null;
    }

    public final o29 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o29 o29Var = (o29) obj;
            if (TextUtils.equals(str, o29Var.b)) {
                return o29Var;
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
            if (!g(((o29) arrayList2.get(i)).b)) {
                arrayList.add((o29) arrayList2.get(i));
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
        a9c a9cVar;
        if (this.e || this.f) {
            return;
        }
        int i = 1;
        this.e = true;
        int i2 = this.a;
        if (z) {
            hg7 c0 = hg7.c0(i2);
            c0.a.b(new qa7((Object) this, (Object) c0, yhf.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        rbe rbeVar = new rbe();
        rbeVar.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(rbeVar, new df5(this, (byte) 21));
                return;
            }
            o29 o29Var = (o29) arrayList.get(i4);
            long s = ut6.s(rbeVar.hash, o29Var.a);
            rbeVar.hash = s;
            String str = o29Var.b;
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
            long s2 = ut6.s(s, j);
            rbeVar.hash = s2;
            long s3 = ut6.s(s2, o29Var.e == null ? 0L : r0.j1());
            rbeVar.hash = s3;
            n57 n57Var = o29Var.e;
            if (n57Var == null || (a9cVar = n57Var.k) == null || (a9cVar.flags & 32768) == 0) {
                rbeVar.hash = ut6.s(s3, 0L);
            } else {
                rbeVar.hash = ut6.s(s3, a9cVar.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final e2d e2dVar, String str, int i) {
        final byte b = 1;
        if (e2dVar instanceof i6d) {
            b(new g56((Object) this, (Object) ((i6d) e2dVar).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (e2dVar instanceof h6d) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: m29
                public final /* synthetic */ p29 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o29 o29Var;
                    byte b3 = b2;
                    p29 p29Var = this.b;
                    e2d e2dVar2 = e2dVar;
                    switch (b3) {
                        case 0:
                            int i2 = p29Var.a;
                            o29 c = p29Var.c(((q3d) e2dVar2).shortcut_id);
                            if (c != null) {
                                p29Var.b.remove(c);
                                p29Var.a(c.b);
                                int i3 = c.a;
                                hg7 c0 = hg7.c0(i2);
                                c0.a.b(new xd7(c0, i3, (byte) 5));
                                p29Var.l();
                                jq7.f(i2).k(jq7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            p29 p29Var2 = this.b;
                            int i4 = p29Var2.a;
                            r3d r3dVar = (r3d) e2dVar2;
                            o29 c2 = p29Var2.c(r3dVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - r3dVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    p29Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = r3dVar.messages;
                                n57 n57Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(n57Var != null ? n57Var.j1() : c2.d)) && c2.e != null) {
                                    p29Var2.l();
                                    jq7.f(i4).k(jq7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = yhf.h(i4).e();
                                    hg7 c02 = hg7.c0(i4);
                                    c02.a.b(new n29(p29Var2, c02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<ypc> arrayList2 = ((h6d) e2dVar2).quick_replies;
                            ArrayList arrayList3 = p29Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                ypc ypcVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        o29Var = null;
                                    } else if (((o29) arrayList4.get(i6)).a == ypcVar.shortcut_id) {
                                        o29Var = (o29) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (o29Var == null) {
                                    o29Var = new o29();
                                }
                                o29Var.a = ypcVar.shortcut_id;
                                o29Var.b = ypcVar.shortcut;
                                o29Var.f = ypcVar.count;
                                o29Var.c = i5;
                                o29Var.d = ypcVar.top_message;
                                n57 n57Var2 = o29Var.e;
                                if (n57Var2 != null && n57Var2.j1() != ypcVar.top_message) {
                                    o29Var.e = null;
                                }
                                arrayList3.add(o29Var);
                                p29Var.a(o29Var.b);
                            }
                            p29Var.l();
                            jq7.f(p29Var.a).k(jq7.H1, new Object[0]);
                            break;
                        default:
                            p29 p29Var3 = this.b;
                            ArrayList arrayList5 = p29Var3.b;
                            int i7 = p29Var3.a;
                            ypc ypcVar2 = ((m5d) e2dVar2).quick_reply;
                            o29 c3 = p29Var3.c(ypcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = ypcVar2.shortcut;
                                c3.f = ypcVar2.count;
                                c3.d = ypcVar2.top_message;
                                n57 n57Var3 = c3.e;
                                if (n57Var3 != null && n57Var3.j1() != ypcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = yhf.h(i7).e();
                                    hg7 c03 = hg7.c0(i7);
                                    c03.a.b(new n29(p29Var3, c03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                o29 o29Var2 = new o29();
                                o29Var2.a = ypcVar2.shortcut_id;
                                o29Var2.b = ypcVar2.shortcut;
                                o29Var2.f = ypcVar2.count;
                                o29Var2.d = ypcVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((o29) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(o29Var2);
                                p29Var3.a(o29Var2.b);
                            }
                            p29Var3.l();
                            jq7.f(i7).k(jq7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (e2dVar instanceof m5d) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: m29
                public final /* synthetic */ p29 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o29 o29Var;
                    byte b32 = b3;
                    p29 p29Var = this.b;
                    e2d e2dVar2 = e2dVar;
                    switch (b32) {
                        case 0:
                            int i2 = p29Var.a;
                            o29 c = p29Var.c(((q3d) e2dVar2).shortcut_id);
                            if (c != null) {
                                p29Var.b.remove(c);
                                p29Var.a(c.b);
                                int i3 = c.a;
                                hg7 c0 = hg7.c0(i2);
                                c0.a.b(new xd7(c0, i3, (byte) 5));
                                p29Var.l();
                                jq7.f(i2).k(jq7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            p29 p29Var2 = this.b;
                            int i4 = p29Var2.a;
                            r3d r3dVar = (r3d) e2dVar2;
                            o29 c2 = p29Var2.c(r3dVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - r3dVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    p29Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = r3dVar.messages;
                                n57 n57Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(n57Var != null ? n57Var.j1() : c2.d)) && c2.e != null) {
                                    p29Var2.l();
                                    jq7.f(i4).k(jq7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = yhf.h(i4).e();
                                    hg7 c02 = hg7.c0(i4);
                                    c02.a.b(new n29(p29Var2, c02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<ypc> arrayList2 = ((h6d) e2dVar2).quick_replies;
                            ArrayList arrayList3 = p29Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                ypc ypcVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        o29Var = null;
                                    } else if (((o29) arrayList4.get(i6)).a == ypcVar.shortcut_id) {
                                        o29Var = (o29) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (o29Var == null) {
                                    o29Var = new o29();
                                }
                                o29Var.a = ypcVar.shortcut_id;
                                o29Var.b = ypcVar.shortcut;
                                o29Var.f = ypcVar.count;
                                o29Var.c = i5;
                                o29Var.d = ypcVar.top_message;
                                n57 n57Var2 = o29Var.e;
                                if (n57Var2 != null && n57Var2.j1() != ypcVar.top_message) {
                                    o29Var.e = null;
                                }
                                arrayList3.add(o29Var);
                                p29Var.a(o29Var.b);
                            }
                            p29Var.l();
                            jq7.f(p29Var.a).k(jq7.H1, new Object[0]);
                            break;
                        default:
                            p29 p29Var3 = this.b;
                            ArrayList arrayList5 = p29Var3.b;
                            int i7 = p29Var3.a;
                            ypc ypcVar2 = ((m5d) e2dVar2).quick_reply;
                            o29 c3 = p29Var3.c(ypcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = ypcVar2.shortcut;
                                c3.f = ypcVar2.count;
                                c3.d = ypcVar2.top_message;
                                n57 n57Var3 = c3.e;
                                if (n57Var3 != null && n57Var3.j1() != ypcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = yhf.h(i7).e();
                                    hg7 c03 = hg7.c0(i7);
                                    c03.a.b(new n29(p29Var3, c03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                o29 o29Var2 = new o29();
                                o29Var2.a = ypcVar2.shortcut_id;
                                o29Var2.b = ypcVar2.shortcut;
                                o29Var2.f = ypcVar2.count;
                                o29Var2.d = ypcVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((o29) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(o29Var2);
                                p29Var3.a(o29Var2.b);
                            }
                            p29Var3.l();
                            jq7.f(i7).k(jq7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (e2dVar instanceof q3d) {
            b(new Runnable(this) { // from class: m29
                public final /* synthetic */ p29 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o29 o29Var;
                    byte b32 = b4;
                    p29 p29Var = this.b;
                    e2d e2dVar2 = e2dVar;
                    switch (b32) {
                        case 0:
                            int i2 = p29Var.a;
                            o29 c = p29Var.c(((q3d) e2dVar2).shortcut_id);
                            if (c != null) {
                                p29Var.b.remove(c);
                                p29Var.a(c.b);
                                int i3 = c.a;
                                hg7 c0 = hg7.c0(i2);
                                c0.a.b(new xd7(c0, i3, (byte) 5));
                                p29Var.l();
                                jq7.f(i2).k(jq7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            p29 p29Var2 = this.b;
                            int i4 = p29Var2.a;
                            r3d r3dVar = (r3d) e2dVar2;
                            o29 c2 = p29Var2.c(r3dVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - r3dVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    p29Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = r3dVar.messages;
                                n57 n57Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(n57Var != null ? n57Var.j1() : c2.d)) && c2.e != null) {
                                    p29Var2.l();
                                    jq7.f(i4).k(jq7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = yhf.h(i4).e();
                                    hg7 c02 = hg7.c0(i4);
                                    c02.a.b(new n29(p29Var2, c02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<ypc> arrayList2 = ((h6d) e2dVar2).quick_replies;
                            ArrayList arrayList3 = p29Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                ypc ypcVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        o29Var = null;
                                    } else if (((o29) arrayList4.get(i6)).a == ypcVar.shortcut_id) {
                                        o29Var = (o29) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (o29Var == null) {
                                    o29Var = new o29();
                                }
                                o29Var.a = ypcVar.shortcut_id;
                                o29Var.b = ypcVar.shortcut;
                                o29Var.f = ypcVar.count;
                                o29Var.c = i5;
                                o29Var.d = ypcVar.top_message;
                                n57 n57Var2 = o29Var.e;
                                if (n57Var2 != null && n57Var2.j1() != ypcVar.top_message) {
                                    o29Var.e = null;
                                }
                                arrayList3.add(o29Var);
                                p29Var.a(o29Var.b);
                            }
                            p29Var.l();
                            jq7.f(p29Var.a).k(jq7.H1, new Object[0]);
                            break;
                        default:
                            p29 p29Var3 = this.b;
                            ArrayList arrayList5 = p29Var3.b;
                            int i7 = p29Var3.a;
                            ypc ypcVar2 = ((m5d) e2dVar2).quick_reply;
                            o29 c3 = p29Var3.c(ypcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = ypcVar2.shortcut;
                                c3.f = ypcVar2.count;
                                c3.d = ypcVar2.top_message;
                                n57 n57Var3 = c3.e;
                                if (n57Var3 != null && n57Var3.j1() != ypcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = yhf.h(i7).e();
                                    hg7 c03 = hg7.c0(i7);
                                    c03.a.b(new n29(p29Var3, c03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                o29 o29Var2 = new o29();
                                o29Var2.a = ypcVar2.shortcut_id;
                                o29Var2.b = ypcVar2.shortcut;
                                o29Var2.f = ypcVar2.count;
                                o29Var2.d = ypcVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((o29) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(o29Var2);
                                p29Var3.a(o29Var2.b);
                            }
                            p29Var3.l();
                            jq7.f(i7).k(jq7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(e2dVar instanceof r3d)) {
            return false;
        }
        b(new Runnable(this) { // from class: m29
            public final /* synthetic */ p29 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                o29 o29Var;
                byte b32 = b;
                p29 p29Var = this.b;
                e2d e2dVar2 = e2dVar;
                switch (b32) {
                    case 0:
                        int i2 = p29Var.a;
                        o29 c = p29Var.c(((q3d) e2dVar2).shortcut_id);
                        if (c != null) {
                            p29Var.b.remove(c);
                            p29Var.a(c.b);
                            int i3 = c.a;
                            hg7 c0 = hg7.c0(i2);
                            c0.a.b(new xd7(c0, i3, (byte) 5));
                            p29Var.l();
                            jq7.f(i2).k(jq7.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        p29 p29Var2 = this.b;
                        int i4 = p29Var2.a;
                        r3d r3dVar = (r3d) e2dVar2;
                        o29 c2 = p29Var2.c(r3dVar.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - r3dVar.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                p29Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = r3dVar.messages;
                            n57 n57Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(n57Var != null ? n57Var.j1() : c2.d)) && c2.e != null) {
                                p29Var2.l();
                                jq7.f(i4).k(jq7.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = yhf.h(i4).e();
                                hg7 c02 = hg7.c0(i4);
                                c02.a.b(new n29(p29Var2, c02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<ypc> arrayList2 = ((h6d) e2dVar2).quick_replies;
                        ArrayList arrayList3 = p29Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            ypc ypcVar = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    o29Var = null;
                                } else if (((o29) arrayList4.get(i6)).a == ypcVar.shortcut_id) {
                                    o29Var = (o29) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (o29Var == null) {
                                o29Var = new o29();
                            }
                            o29Var.a = ypcVar.shortcut_id;
                            o29Var.b = ypcVar.shortcut;
                            o29Var.f = ypcVar.count;
                            o29Var.c = i5;
                            o29Var.d = ypcVar.top_message;
                            n57 n57Var2 = o29Var.e;
                            if (n57Var2 != null && n57Var2.j1() != ypcVar.top_message) {
                                o29Var.e = null;
                            }
                            arrayList3.add(o29Var);
                            p29Var.a(o29Var.b);
                        }
                        p29Var.l();
                        jq7.f(p29Var.a).k(jq7.H1, new Object[0]);
                        break;
                    default:
                        p29 p29Var3 = this.b;
                        ArrayList arrayList5 = p29Var3.b;
                        int i7 = p29Var3.a;
                        ypc ypcVar2 = ((m5d) e2dVar2).quick_reply;
                        o29 c3 = p29Var3.c(ypcVar2.shortcut_id);
                        if (c3 != null) {
                            c3.b = ypcVar2.shortcut;
                            c3.f = ypcVar2.count;
                            c3.d = ypcVar2.top_message;
                            n57 n57Var3 = c3.e;
                            if (n57Var3 != null && n57Var3.j1() != ypcVar2.top_message) {
                                c3.e = null;
                                long e2 = yhf.h(i7).e();
                                hg7 c03 = hg7.c0(i7);
                                c03.a.b(new n29(p29Var3, c03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            o29 o29Var2 = new o29();
                            o29Var2.a = ypcVar2.shortcut_id;
                            o29Var2.b = ypcVar2.shortcut;
                            o29Var2.f = ypcVar2.count;
                            o29Var2.d = ypcVar2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((o29) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(o29Var2);
                            p29Var3.a(o29Var2.b);
                        }
                        p29Var3.l();
                        jq7.f(i7).k(jq7.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        o29 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        e9e e9eVar = new e9e();
        e9eVar.shortcut_id = i;
        e9eVar.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(e9eVar, new gf1((byte) 9));
        l();
        jq7.f(i2).k(jq7.H1, new Object[0]);
    }

    public final void l() {
        hg7 c0 = hg7.c0(this.a);
        c0.a.b(new u09(this, c0, (byte) 12));
    }
}

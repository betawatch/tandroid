// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q99 {
    public static volatile q99[] g = new q99[4];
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

    public q99(int i) {
        this.a = i;
    }

    public static q99 f(int i) {
        q99 q99Var;
        q99 q99Var2 = g[i];
        if (q99Var2 != null) {
            return q99Var2;
        }
        synchronized (h[i]) {
            q99Var = g[i];
            if (q99Var == null) {
                q99[] q99VarArr = g;
                q99 q99Var3 = new q99(i);
                q99VarArr[i] = q99Var3;
                q99Var = q99Var3;
            }
        }
        return q99Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        p99 p99Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                p99Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            p99Var = (p99) obj;
            if (TextUtils.equals(str, p99Var.b)) {
                break;
            }
        }
        if (p99Var != null) {
            arrayList.remove(p99Var);
            yv7.f(this.a).k(yv7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final p99 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p99 p99Var = (p99) obj;
            if (p99Var.a == j) {
                return p99Var;
            }
        }
        return null;
    }

    public final p99 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p99 p99Var = (p99) obj;
            if (TextUtils.equals(str, p99Var.b)) {
                return p99Var;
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
            if (!g(((p99) arrayList2.get(i)).b)) {
                arrayList.add((p99) arrayList2.get(i));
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
            xl7 b0 = xl7.b0(i2);
            b0.a.b(new kg7((Object) this, (Object) b0, b6f.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        ozd ozdVar = new ozd();
        ozdVar.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(ozdVar, new wj5(this, (byte) 21));
                return;
            }
            p99 p99Var = (p99) arrayList.get(i4);
            long s = sy6.s(ozdVar.hash, p99Var.a);
            ozdVar.hash = s;
            String str = p99Var.b;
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
            long s2 = sy6.s(s, j);
            ozdVar.hash = s2;
            long s3 = sy6.s(s2, p99Var.e == null ? 0L : r0.j1());
            ozdVar.hash = s3;
            xa7 xa7Var = p99Var.e;
            if (xa7Var == null || (message = xa7Var.k) == null || (message.flags & 32768) == 0) {
                ozdVar.hash = sy6.s(s3, 0L);
            } else {
                ozdVar.hash = sy6.s(s3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final zsc zscVar, String str, int i) {
        final byte b = 1;
        if (zscVar instanceof dxc) {
            b(new ua6((Object) this, (Object) ((dxc) zscVar).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (zscVar instanceof cxc) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: n99
                public final /* synthetic */ q99 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    p99 p99Var;
                    byte b3 = b2;
                    q99 q99Var = this.b;
                    zsc zscVar2 = zscVar;
                    switch (b3) {
                        case 0:
                            int i2 = q99Var.a;
                            p99 c = q99Var.c(((luc) zscVar2).shortcut_id);
                            if (c != null) {
                                q99Var.b.remove(c);
                                q99Var.a(c.b);
                                int i3 = c.a;
                                xl7 b0 = xl7.b0(i2);
                                b0.a.b(new nj7(b0, i3, (byte) 5));
                                q99Var.l();
                                yv7.f(i2).k(yv7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            q99 q99Var2 = this.b;
                            int i4 = q99Var2.a;
                            muc mucVar = (muc) zscVar2;
                            p99 c2 = q99Var2.c(mucVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - mucVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = mucVar.messages;
                                xa7 xa7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(xa7Var != null ? xa7Var.j1() : c2.d)) && c2.e != null) {
                                    q99Var2.l();
                                    yv7.f(i4).k(yv7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = b6f.h(i4).e();
                                    xl7 b02 = xl7.b0(i4);
                                    b02.a.b(new o99((Object) q99Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<blc> arrayList2 = ((cxc) zscVar2).quick_replies;
                            ArrayList arrayList3 = q99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                blc blcVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        p99Var = null;
                                    } else if (((p99) arrayList4.get(i6)).a == blcVar.shortcut_id) {
                                        p99Var = (p99) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (p99Var == null) {
                                    p99Var = new p99();
                                }
                                p99Var.a = blcVar.shortcut_id;
                                p99Var.b = blcVar.shortcut;
                                p99Var.f = blcVar.count;
                                p99Var.c = i5;
                                p99Var.d = blcVar.top_message;
                                xa7 xa7Var2 = p99Var.e;
                                if (xa7Var2 != null && xa7Var2.j1() != blcVar.top_message) {
                                    p99Var.e = null;
                                }
                                arrayList3.add(p99Var);
                                q99Var.a(p99Var.b);
                            }
                            q99Var.l();
                            yv7.f(q99Var.a).k(yv7.H1, new Object[0]);
                            break;
                        default:
                            q99 q99Var3 = this.b;
                            ArrayList arrayList5 = q99Var3.b;
                            int i7 = q99Var3.a;
                            blc blcVar2 = ((hwc) zscVar2).quick_reply;
                            p99 c3 = q99Var3.c(blcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = blcVar2.shortcut;
                                c3.f = blcVar2.count;
                                c3.d = blcVar2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.j1() != blcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = b6f.h(i7).e();
                                    xl7 b03 = xl7.b0(i7);
                                    b03.a.b(new o99((Object) q99Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                p99 p99Var2 = new p99();
                                p99Var2.a = blcVar2.shortcut_id;
                                p99Var2.b = blcVar2.shortcut;
                                p99Var2.f = blcVar2.count;
                                p99Var2.d = blcVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((p99) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(p99Var2);
                                q99Var3.a(p99Var2.b);
                            }
                            q99Var3.l();
                            yv7.f(i7).k(yv7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (zscVar instanceof hwc) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: n99
                public final /* synthetic */ q99 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    p99 p99Var;
                    byte b32 = b3;
                    q99 q99Var = this.b;
                    zsc zscVar2 = zscVar;
                    switch (b32) {
                        case 0:
                            int i2 = q99Var.a;
                            p99 c = q99Var.c(((luc) zscVar2).shortcut_id);
                            if (c != null) {
                                q99Var.b.remove(c);
                                q99Var.a(c.b);
                                int i3 = c.a;
                                xl7 b0 = xl7.b0(i2);
                                b0.a.b(new nj7(b0, i3, (byte) 5));
                                q99Var.l();
                                yv7.f(i2).k(yv7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            q99 q99Var2 = this.b;
                            int i4 = q99Var2.a;
                            muc mucVar = (muc) zscVar2;
                            p99 c2 = q99Var2.c(mucVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - mucVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = mucVar.messages;
                                xa7 xa7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(xa7Var != null ? xa7Var.j1() : c2.d)) && c2.e != null) {
                                    q99Var2.l();
                                    yv7.f(i4).k(yv7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = b6f.h(i4).e();
                                    xl7 b02 = xl7.b0(i4);
                                    b02.a.b(new o99((Object) q99Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<blc> arrayList2 = ((cxc) zscVar2).quick_replies;
                            ArrayList arrayList3 = q99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                blc blcVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        p99Var = null;
                                    } else if (((p99) arrayList4.get(i6)).a == blcVar.shortcut_id) {
                                        p99Var = (p99) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (p99Var == null) {
                                    p99Var = new p99();
                                }
                                p99Var.a = blcVar.shortcut_id;
                                p99Var.b = blcVar.shortcut;
                                p99Var.f = blcVar.count;
                                p99Var.c = i5;
                                p99Var.d = blcVar.top_message;
                                xa7 xa7Var2 = p99Var.e;
                                if (xa7Var2 != null && xa7Var2.j1() != blcVar.top_message) {
                                    p99Var.e = null;
                                }
                                arrayList3.add(p99Var);
                                q99Var.a(p99Var.b);
                            }
                            q99Var.l();
                            yv7.f(q99Var.a).k(yv7.H1, new Object[0]);
                            break;
                        default:
                            q99 q99Var3 = this.b;
                            ArrayList arrayList5 = q99Var3.b;
                            int i7 = q99Var3.a;
                            blc blcVar2 = ((hwc) zscVar2).quick_reply;
                            p99 c3 = q99Var3.c(blcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = blcVar2.shortcut;
                                c3.f = blcVar2.count;
                                c3.d = blcVar2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.j1() != blcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = b6f.h(i7).e();
                                    xl7 b03 = xl7.b0(i7);
                                    b03.a.b(new o99((Object) q99Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                p99 p99Var2 = new p99();
                                p99Var2.a = blcVar2.shortcut_id;
                                p99Var2.b = blcVar2.shortcut;
                                p99Var2.f = blcVar2.count;
                                p99Var2.d = blcVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((p99) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(p99Var2);
                                q99Var3.a(p99Var2.b);
                            }
                            q99Var3.l();
                            yv7.f(i7).k(yv7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (zscVar instanceof luc) {
            b(new Runnable(this) { // from class: n99
                public final /* synthetic */ q99 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    p99 p99Var;
                    byte b32 = b4;
                    q99 q99Var = this.b;
                    zsc zscVar2 = zscVar;
                    switch (b32) {
                        case 0:
                            int i2 = q99Var.a;
                            p99 c = q99Var.c(((luc) zscVar2).shortcut_id);
                            if (c != null) {
                                q99Var.b.remove(c);
                                q99Var.a(c.b);
                                int i3 = c.a;
                                xl7 b0 = xl7.b0(i2);
                                b0.a.b(new nj7(b0, i3, (byte) 5));
                                q99Var.l();
                                yv7.f(i2).k(yv7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            q99 q99Var2 = this.b;
                            int i4 = q99Var2.a;
                            muc mucVar = (muc) zscVar2;
                            p99 c2 = q99Var2.c(mucVar.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - mucVar.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    q99Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = mucVar.messages;
                                xa7 xa7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(xa7Var != null ? xa7Var.j1() : c2.d)) && c2.e != null) {
                                    q99Var2.l();
                                    yv7.f(i4).k(yv7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = b6f.h(i4).e();
                                    xl7 b02 = xl7.b0(i4);
                                    b02.a.b(new o99((Object) q99Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<blc> arrayList2 = ((cxc) zscVar2).quick_replies;
                            ArrayList arrayList3 = q99Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                blc blcVar = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        p99Var = null;
                                    } else if (((p99) arrayList4.get(i6)).a == blcVar.shortcut_id) {
                                        p99Var = (p99) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (p99Var == null) {
                                    p99Var = new p99();
                                }
                                p99Var.a = blcVar.shortcut_id;
                                p99Var.b = blcVar.shortcut;
                                p99Var.f = blcVar.count;
                                p99Var.c = i5;
                                p99Var.d = blcVar.top_message;
                                xa7 xa7Var2 = p99Var.e;
                                if (xa7Var2 != null && xa7Var2.j1() != blcVar.top_message) {
                                    p99Var.e = null;
                                }
                                arrayList3.add(p99Var);
                                q99Var.a(p99Var.b);
                            }
                            q99Var.l();
                            yv7.f(q99Var.a).k(yv7.H1, new Object[0]);
                            break;
                        default:
                            q99 q99Var3 = this.b;
                            ArrayList arrayList5 = q99Var3.b;
                            int i7 = q99Var3.a;
                            blc blcVar2 = ((hwc) zscVar2).quick_reply;
                            p99 c3 = q99Var3.c(blcVar2.shortcut_id);
                            if (c3 != null) {
                                c3.b = blcVar2.shortcut;
                                c3.f = blcVar2.count;
                                c3.d = blcVar2.top_message;
                                xa7 xa7Var3 = c3.e;
                                if (xa7Var3 != null && xa7Var3.j1() != blcVar2.top_message) {
                                    c3.e = null;
                                    long e2 = b6f.h(i7).e();
                                    xl7 b03 = xl7.b0(i7);
                                    b03.a.b(new o99((Object) q99Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                p99 p99Var2 = new p99();
                                p99Var2.a = blcVar2.shortcut_id;
                                p99Var2.b = blcVar2.shortcut;
                                p99Var2.f = blcVar2.count;
                                p99Var2.d = blcVar2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((p99) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(p99Var2);
                                q99Var3.a(p99Var2.b);
                            }
                            q99Var3.l();
                            yv7.f(i7).k(yv7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(zscVar instanceof muc)) {
            return false;
        }
        b(new Runnable(this) { // from class: n99
            public final /* synthetic */ q99 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                p99 p99Var;
                byte b32 = b;
                q99 q99Var = this.b;
                zsc zscVar2 = zscVar;
                switch (b32) {
                    case 0:
                        int i2 = q99Var.a;
                        p99 c = q99Var.c(((luc) zscVar2).shortcut_id);
                        if (c != null) {
                            q99Var.b.remove(c);
                            q99Var.a(c.b);
                            int i3 = c.a;
                            xl7 b0 = xl7.b0(i2);
                            b0.a.b(new nj7(b0, i3, (byte) 5));
                            q99Var.l();
                            yv7.f(i2).k(yv7.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        q99 q99Var2 = this.b;
                        int i4 = q99Var2.a;
                        muc mucVar = (muc) zscVar2;
                        p99 c2 = q99Var2.c(mucVar.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - mucVar.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                q99Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = mucVar.messages;
                            xa7 xa7Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(xa7Var != null ? xa7Var.j1() : c2.d)) && c2.e != null) {
                                q99Var2.l();
                                yv7.f(i4).k(yv7.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = b6f.h(i4).e();
                                xl7 b02 = xl7.b0(i4);
                                b02.a.b(new o99((Object) q99Var2, (Object) b02, (Object) c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<blc> arrayList2 = ((cxc) zscVar2).quick_replies;
                        ArrayList arrayList3 = q99Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            blc blcVar = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    p99Var = null;
                                } else if (((p99) arrayList4.get(i6)).a == blcVar.shortcut_id) {
                                    p99Var = (p99) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (p99Var == null) {
                                p99Var = new p99();
                            }
                            p99Var.a = blcVar.shortcut_id;
                            p99Var.b = blcVar.shortcut;
                            p99Var.f = blcVar.count;
                            p99Var.c = i5;
                            p99Var.d = blcVar.top_message;
                            xa7 xa7Var2 = p99Var.e;
                            if (xa7Var2 != null && xa7Var2.j1() != blcVar.top_message) {
                                p99Var.e = null;
                            }
                            arrayList3.add(p99Var);
                            q99Var.a(p99Var.b);
                        }
                        q99Var.l();
                        yv7.f(q99Var.a).k(yv7.H1, new Object[0]);
                        break;
                    default:
                        q99 q99Var3 = this.b;
                        ArrayList arrayList5 = q99Var3.b;
                        int i7 = q99Var3.a;
                        blc blcVar2 = ((hwc) zscVar2).quick_reply;
                        p99 c3 = q99Var3.c(blcVar2.shortcut_id);
                        if (c3 != null) {
                            c3.b = blcVar2.shortcut;
                            c3.f = blcVar2.count;
                            c3.d = blcVar2.top_message;
                            xa7 xa7Var3 = c3.e;
                            if (xa7Var3 != null && xa7Var3.j1() != blcVar2.top_message) {
                                c3.e = null;
                                long e2 = b6f.h(i7).e();
                                xl7 b03 = xl7.b0(i7);
                                b03.a.b(new o99((Object) q99Var3, (Object) b03, (Object) c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            p99 p99Var2 = new p99();
                            p99Var2.a = blcVar2.shortcut_id;
                            p99Var2.b = blcVar2.shortcut;
                            p99Var2.f = blcVar2.count;
                            p99Var2.d = blcVar2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((p99) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(p99Var2);
                            q99Var3.a(p99Var2.b);
                        }
                        q99Var3.l();
                        yv7.f(i7).k(yv7.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        p99 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        dxd dxdVar = new dxd();
        dxdVar.shortcut_id = i;
        dxdVar.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(dxdVar, new ag1((byte) 9));
        l();
        yv7.f(i2).k(yv7.H1, new Object[0]);
    }

    public final void l() {
        xl7 b0 = xl7.b0(this.a);
        b0.a.b(new e89(this, b0, (byte) 7));
    }
}

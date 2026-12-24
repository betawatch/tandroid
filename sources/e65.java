// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class e65 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ h65 c;

    public e65(h65 h65Var) {
        this.c = h65Var;
    }

    public static void a(o37 o37Var, int i, Object obj, int i2) {
        u37 u37Var = o37Var.a;
        n37 n37Var = o37Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    n37Var.l((w37) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    n37Var.a();
                    break;
                case 514:
                    n37Var.c();
                    break;
                case 515:
                    n37Var.b();
                    break;
            }
        }
        s37 s37Var = (i == 264 || i == 262) ? (s37) ((a88) obj).b : (s37) obj;
        s37 s37Var2 = (i == 264 || i == 262) ? (s37) ((a88) obj).a : null;
        if (s37Var != null) {
            boolean z = true;
            if ((o37Var.d & 2) == 0 && !s37Var.h(o37Var.c)) {
                w37 w37Var = u37.c().u;
                z = ((w37Var == null ? false : w37Var.d) && s37Var.d() && i == 262 && i2 == 3 && s37Var2 != null) ? true ^ s37Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case xw7.f4 /* 257 */:
                        n37Var.d(s37Var);
                        break;
                    case xw7.g4 /* 258 */:
                        n37Var.f(s37Var);
                        break;
                    case xw7.h4 /* 259 */:
                        n37Var.e(s37Var);
                        break;
                    case xw7.i4 /* 260 */:
                        n37Var.k(s37Var);
                        break;
                    case xw7.j4 /* 261 */:
                        n37Var.getClass();
                        break;
                    case xw7.k4 /* 262 */:
                        n37Var.h(u37Var, s37Var, i2);
                        break;
                    case xw7.l4 /* 263 */:
                        n37Var.j(u37Var, s37Var, i2);
                        break;
                    case xw7.m4 /* 264 */:
                        n37Var.h(u37Var, s37Var, i2);
                        break;
                }
            }
        }
    }

    public final void b(int i, Object obj) {
        obtainMessage(i, obj).sendToTarget();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int q;
        ArrayList arrayList = this.a;
        h65 h65Var = this.c;
        ArrayList arrayList2 = h65Var.i;
        xp8 xp8Var = h65Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && h65Var.e().c.equals(((s37) obj).c)) {
            h65Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            s37 s37Var = (s37) ((a88) obj).b;
            xp8Var.x(s37Var);
            if (h65Var.v != null && s37Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    xp8Var.w((s37) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case xw7.f4 /* 257 */:
                    xp8Var.v((s37) obj);
                    break;
                case xw7.g4 /* 258 */:
                    xp8Var.w((s37) obj);
                    break;
                case xw7.h4 /* 259 */:
                    s37 s37Var2 = (s37) obj;
                    xp8Var.getClass();
                    if (s37Var2.c() != xp8Var && (q = xp8Var.q(s37Var2)) >= 0) {
                        xp8Var.C((wp8) xp8Var.I.get(q));
                        break;
                    }
                    break;
            }
        } else {
            s37 s37Var3 = (s37) ((a88) obj).b;
            arrayList3.add(s37Var3);
            xp8Var.v(s37Var3);
            xp8Var.x(s37Var3);
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((o37) obj3, i, obj, i2);
                    }
                    return;
                }
                u37 u37Var = (u37) ((WeakReference) arrayList2.get(size2)).get();
                if (u37Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(u37Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

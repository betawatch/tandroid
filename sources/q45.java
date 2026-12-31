// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q45 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ t45 c;

    public q45(t45 t45Var) {
        this.c = t45Var;
    }

    public static void a(tz6 tz6Var, int i, Object obj, int i2) {
        zz6 zz6Var = tz6Var.a;
        sz6 sz6Var = tz6Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    sz6Var.l((b07) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    sz6Var.a();
                    break;
                case 514:
                    sz6Var.c();
                    break;
                case 515:
                    sz6Var.b();
                    break;
            }
        }
        xz6 xz6Var = (i == 264 || i == 262) ? (xz6) ((v38) obj).b : (xz6) obj;
        xz6 xz6Var2 = (i == 264 || i == 262) ? (xz6) ((v38) obj).a : null;
        if (xz6Var != null) {
            boolean z = true;
            if ((tz6Var.d & 2) == 0 && !xz6Var.h(tz6Var.c)) {
                b07 b07Var = zz6.c().u;
                z = ((b07Var == null ? false : b07Var.d) && xz6Var.d() && i == 262 && i2 == 3 && xz6Var2 != null) ? true ^ xz6Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case ws7.f4 /* 257 */:
                        sz6Var.d(xz6Var);
                        break;
                    case ws7.g4 /* 258 */:
                        sz6Var.f(xz6Var);
                        break;
                    case ws7.h4 /* 259 */:
                        sz6Var.e(xz6Var);
                        break;
                    case ws7.i4 /* 260 */:
                        sz6Var.k(xz6Var);
                        break;
                    case ws7.j4 /* 261 */:
                        sz6Var.getClass();
                        break;
                    case ws7.k4 /* 262 */:
                        sz6Var.h(zz6Var, xz6Var, i2);
                        break;
                    case ws7.l4 /* 263 */:
                        sz6Var.j(zz6Var, xz6Var, i2);
                        break;
                    case ws7.m4 /* 264 */:
                        sz6Var.h(zz6Var, xz6Var, i2);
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
        t45 t45Var = this.c;
        ArrayList arrayList2 = t45Var.i;
        tk8 tk8Var = t45Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && t45Var.e().c.equals(((xz6) obj).c)) {
            t45Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            xz6 xz6Var = (xz6) ((v38) obj).b;
            tk8Var.x(xz6Var);
            if (t45Var.v != null && xz6Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    tk8Var.w((xz6) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case ws7.f4 /* 257 */:
                    tk8Var.v((xz6) obj);
                    break;
                case ws7.g4 /* 258 */:
                    tk8Var.w((xz6) obj);
                    break;
                case ws7.h4 /* 259 */:
                    xz6 xz6Var2 = (xz6) obj;
                    tk8Var.getClass();
                    if (xz6Var2.c() != tk8Var && (q = tk8Var.q(xz6Var2)) >= 0) {
                        tk8Var.C((sk8) tk8Var.L.get(q));
                        break;
                    }
                    break;
            }
        } else {
            xz6 xz6Var3 = (xz6) ((v38) obj).b;
            arrayList3.add(xz6Var3);
            tk8Var.v(xz6Var3);
            tk8Var.x(xz6Var3);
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
                        a((tz6) obj3, i, obj, i2);
                    }
                    return;
                }
                zz6 zz6Var = (zz6) ((WeakReference) arrayList2.get(size2)).get();
                if (zz6Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(zz6Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g35 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ j35 c;

    public g35(j35 j35Var) {
        this.c = j35Var;
    }

    public static void a(b07 b07Var, int i, Object obj, int i2) {
        h07 h07Var = b07Var.a;
        a07 a07Var = b07Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    a07Var.l((j07) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    a07Var.a();
                    break;
                case 514:
                    a07Var.c();
                    break;
                case 515:
                    a07Var.b();
                    break;
            }
        }
        f07 f07Var = (i == 264 || i == 262) ? (f07) ((q28) obj).b : (f07) obj;
        f07 f07Var2 = (i == 264 || i == 262) ? (f07) ((q28) obj).a : null;
        if (f07Var != null) {
            boolean z = true;
            if ((b07Var.d & 2) == 0 && !f07Var.h(b07Var.c)) {
                j07 j07Var = h07.c().u;
                z = ((j07Var == null ? false : j07Var.d) && f07Var.d() && i == 262 && i2 == 3 && f07Var2 != null) ? true ^ f07Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case ds7.f4 /* 257 */:
                        a07Var.d(f07Var);
                        break;
                    case ds7.g4 /* 258 */:
                        a07Var.f(f07Var);
                        break;
                    case ds7.h4 /* 259 */:
                        a07Var.e(f07Var);
                        break;
                    case ds7.i4 /* 260 */:
                        a07Var.k(f07Var);
                        break;
                    case ds7.j4 /* 261 */:
                        a07Var.getClass();
                        break;
                    case ds7.k4 /* 262 */:
                        a07Var.h(h07Var, f07Var, i2);
                        break;
                    case ds7.l4 /* 263 */:
                        a07Var.j(h07Var, f07Var, i2);
                        break;
                    case ds7.m4 /* 264 */:
                        a07Var.h(h07Var, f07Var, i2);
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
        j35 j35Var = this.c;
        ArrayList arrayList2 = j35Var.i;
        pk8 pk8Var = j35Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && j35Var.e().c.equals(((f07) obj).c)) {
            j35Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            f07 f07Var = (f07) ((q28) obj).b;
            pk8Var.x(f07Var);
            if (j35Var.v != null && f07Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    pk8Var.w((f07) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case ds7.f4 /* 257 */:
                    pk8Var.v((f07) obj);
                    break;
                case ds7.g4 /* 258 */:
                    pk8Var.w((f07) obj);
                    break;
                case ds7.h4 /* 259 */:
                    f07 f07Var2 = (f07) obj;
                    pk8Var.getClass();
                    if (f07Var2.c() != pk8Var && (q = pk8Var.q(f07Var2)) >= 0) {
                        pk8Var.C((ok8) pk8Var.I.get(q));
                        break;
                    }
                    break;
            }
        } else {
            f07 f07Var3 = (f07) ((q28) obj).b;
            arrayList3.add(f07Var3);
            pk8Var.v(f07Var3);
            pk8Var.x(f07Var3);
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
                        a((b07) obj3, i, obj, i2);
                    }
                    return;
                }
                h07 h07Var = (h07) ((WeakReference) arrayList2.get(size2)).get();
                if (h07Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(h07Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

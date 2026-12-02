// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class h35 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ k35 c;

    public h35(k35 k35Var) {
        this.c = k35Var;
    }

    public static void a(c07 c07Var, int i, Object obj, int i2) {
        i07 i07Var = c07Var.a;
        b07 b07Var = c07Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    b07Var.l((k07) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    b07Var.a();
                    break;
                case 514:
                    b07Var.c();
                    break;
                case 515:
                    b07Var.b();
                    break;
            }
        }
        g07 g07Var = (i == 264 || i == 262) ? (g07) ((r28) obj).b : (g07) obj;
        g07 g07Var2 = (i == 264 || i == 262) ? (g07) ((r28) obj).a : null;
        if (g07Var != null) {
            boolean z = true;
            if ((c07Var.d & 2) == 0 && !g07Var.h(c07Var.c)) {
                k07 k07Var = i07.c().u;
                z = ((k07Var == null ? false : k07Var.d) && g07Var.d() && i == 262 && i2 == 3 && g07Var2 != null) ? true ^ g07Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case es7.f4 /* 257 */:
                        b07Var.d(g07Var);
                        break;
                    case es7.g4 /* 258 */:
                        b07Var.f(g07Var);
                        break;
                    case es7.h4 /* 259 */:
                        b07Var.e(g07Var);
                        break;
                    case es7.i4 /* 260 */:
                        b07Var.k(g07Var);
                        break;
                    case es7.j4 /* 261 */:
                        b07Var.getClass();
                        break;
                    case es7.k4 /* 262 */:
                        b07Var.h(i07Var, g07Var, i2);
                        break;
                    case es7.l4 /* 263 */:
                        b07Var.j(i07Var, g07Var, i2);
                        break;
                    case es7.m4 /* 264 */:
                        b07Var.h(i07Var, g07Var, i2);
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
        k35 k35Var = this.c;
        ArrayList arrayList2 = k35Var.i;
        qk8 qk8Var = k35Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && k35Var.e().c.equals(((g07) obj).c)) {
            k35Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            g07 g07Var = (g07) ((r28) obj).b;
            qk8Var.x(g07Var);
            if (k35Var.v != null && g07Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    qk8Var.w((g07) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case es7.f4 /* 257 */:
                    qk8Var.v((g07) obj);
                    break;
                case es7.g4 /* 258 */:
                    qk8Var.w((g07) obj);
                    break;
                case es7.h4 /* 259 */:
                    g07 g07Var2 = (g07) obj;
                    qk8Var.getClass();
                    if (g07Var2.c() != qk8Var && (q = qk8Var.q(g07Var2)) >= 0) {
                        qk8Var.C((pk8) qk8Var.I.get(q));
                        break;
                    }
                    break;
            }
        } else {
            g07 g07Var3 = (g07) ((r28) obj).b;
            arrayList3.add(g07Var3);
            qk8Var.v(g07Var3);
            qk8Var.x(g07Var3);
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
                        a((c07) obj3, i, obj, i2);
                    }
                    return;
                }
                i07 i07Var = (i07) ((WeakReference) arrayList2.get(size2)).get();
                if (i07Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(i07Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mb5 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ pb5 c;

    public mb5(pb5 pb5Var) {
        this.c = pb5Var;
    }

    public static void a(h97 h97Var, int i, Object obj, int i2) {
        n97 n97Var = h97Var.a;
        g97 g97Var = h97Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    g97Var.l((p97) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    g97Var.a();
                    break;
                case 514:
                    g97Var.c();
                    break;
                case 515:
                    g97Var.b();
                    break;
            }
        }
        l97 l97Var = (i == 264 || i == 262) ? (l97) ((he8) obj).b : (l97) obj;
        l97 l97Var2 = (i == 264 || i == 262) ? (l97) ((he8) obj).a : null;
        if (l97Var != null) {
            boolean z = true;
            if ((h97Var.d & 2) == 0 && !l97Var.h(h97Var.c)) {
                p97 p97Var = n97.c().u;
                z = ((p97Var == null ? false : p97Var.d) && l97Var.d() && i == 262 && i2 == 3 && l97Var2 != null) ? true ^ l97Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case e38.f4 /* 257 */:
                        g97Var.d(l97Var);
                        break;
                    case e38.g4 /* 258 */:
                        g97Var.f(l97Var);
                        break;
                    case e38.h4 /* 259 */:
                        g97Var.e(l97Var);
                        break;
                    case e38.i4 /* 260 */:
                        g97Var.k(l97Var);
                        break;
                    case e38.j4 /* 261 */:
                        g97Var.getClass();
                        break;
                    case e38.k4 /* 262 */:
                        g97Var.h(n97Var, l97Var, i2);
                        break;
                    case e38.l4 /* 263 */:
                        g97Var.j(n97Var, l97Var, i2);
                        break;
                    case e38.m4 /* 264 */:
                        g97Var.h(n97Var, l97Var, i2);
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
        pb5 pb5Var = this.c;
        ArrayList arrayList2 = pb5Var.i;
        fw8 fw8Var = pb5Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && pb5Var.e().c.equals(((l97) obj).c)) {
            pb5Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            l97 l97Var = (l97) ((he8) obj).b;
            fw8Var.x(l97Var);
            if (pb5Var.v != null && l97Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    fw8Var.w((l97) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case e38.f4 /* 257 */:
                    fw8Var.v((l97) obj);
                    break;
                case e38.g4 /* 258 */:
                    fw8Var.w((l97) obj);
                    break;
                case e38.h4 /* 259 */:
                    l97 l97Var2 = (l97) obj;
                    fw8Var.getClass();
                    if (l97Var2.c() != fw8Var && (q = fw8Var.q(l97Var2)) >= 0) {
                        fw8Var.C((ew8) fw8Var.L.get(q));
                        break;
                    }
                    break;
            }
        } else {
            l97 l97Var3 = (l97) ((he8) obj).b;
            arrayList3.add(l97Var3);
            fw8Var.v(l97Var3);
            fw8Var.x(l97Var3);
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
                        a((h97) obj3, i, obj, i2);
                    }
                    return;
                }
                n97 n97Var = (n97) ((WeakReference) arrayList2.get(size2)).get();
                if (n97Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(n97Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

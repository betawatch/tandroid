// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j75 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ m75 c;

    public j75(m75 m75Var) {
        this.c = m75Var;
    }

    public static void a(k27 k27Var, int i, Object obj, int i2) {
        q27 q27Var = k27Var.a;
        j27 j27Var = k27Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    j27Var.l((s27) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    j27Var.a();
                    break;
                case 514:
                    j27Var.c();
                    break;
                case 515:
                    j27Var.b();
                    break;
            }
        }
        o27 o27Var = (i == 264 || i == 262) ? (o27) ((n68) obj).b : (o27) obj;
        o27 o27Var2 = (i == 264 || i == 262) ? (o27) ((n68) obj).a : null;
        if (o27Var != null) {
            boolean z = true;
            if ((k27Var.d & 2) == 0 && !o27Var.h(k27Var.c)) {
                s27 s27Var = q27.c().u;
                z = ((s27Var == null ? false : s27Var.d) && o27Var.d() && i == 262 && i2 == 3 && o27Var2 != null) ? true ^ o27Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case yv7.f4 /* 257 */:
                        j27Var.d(o27Var);
                        break;
                    case yv7.g4 /* 258 */:
                        j27Var.f(o27Var);
                        break;
                    case yv7.h4 /* 259 */:
                        j27Var.e(o27Var);
                        break;
                    case yv7.i4 /* 260 */:
                        j27Var.k(o27Var);
                        break;
                    case yv7.j4 /* 261 */:
                        j27Var.getClass();
                        break;
                    case yv7.k4 /* 262 */:
                        j27Var.h(q27Var, o27Var, i2);
                        break;
                    case yv7.l4 /* 263 */:
                        j27Var.j(q27Var, o27Var, i2);
                        break;
                    case yv7.m4 /* 264 */:
                        j27Var.h(q27Var, o27Var, i2);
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
        m75 m75Var = this.c;
        ArrayList arrayList2 = m75Var.i;
        vn8 vn8Var = m75Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && m75Var.e().c.equals(((o27) obj).c)) {
            m75Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            o27 o27Var = (o27) ((n68) obj).b;
            vn8Var.x(o27Var);
            if (m75Var.v != null && o27Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    vn8Var.w((o27) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case yv7.f4 /* 257 */:
                    vn8Var.v((o27) obj);
                    break;
                case yv7.g4 /* 258 */:
                    vn8Var.w((o27) obj);
                    break;
                case yv7.h4 /* 259 */:
                    o27 o27Var2 = (o27) obj;
                    vn8Var.getClass();
                    if (o27Var2.c() != vn8Var && (q = vn8Var.q(o27Var2)) >= 0) {
                        vn8Var.C((un8) vn8Var.L.get(q));
                        break;
                    }
                    break;
            }
        } else {
            o27 o27Var3 = (o27) ((n68) obj).b;
            arrayList3.add(o27Var3);
            vn8Var.v(o27Var3);
            vn8Var.x(o27Var3);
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
                        a((k27) obj3, i, obj, i2);
                    }
                    return;
                }
                q27 q27Var = (q27) ((WeakReference) arrayList2.get(size2)).get();
                if (q27Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(q27Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

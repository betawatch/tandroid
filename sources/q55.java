// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class q55 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ t55 c;

    public q55(t55 t55Var) {
        this.c = t55Var;
    }

    public static void a(f27 f27Var, int i, Object obj, int i2) {
        l27 l27Var = f27Var.a;
        e27 e27Var = f27Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    e27Var.l((n27) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    e27Var.a();
                    break;
                case 514:
                    e27Var.c();
                    break;
                case 515:
                    e27Var.b();
                    break;
            }
        }
        j27 j27Var = (i == 264 || i == 262) ? (j27) ((d68) obj).b : (j27) obj;
        j27 j27Var2 = (i == 264 || i == 262) ? (j27) ((d68) obj).a : null;
        if (j27Var != null) {
            boolean z = true;
            if ((f27Var.d & 2) == 0 && !j27Var.h(f27Var.c)) {
                n27 n27Var = l27.c().u;
                z = ((n27Var == null ? false : n27Var.d) && j27Var.d() && i == 262 && i2 == 3 && j27Var2 != null) ? true ^ j27Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case ov7.f4 /* 257 */:
                        e27Var.d(j27Var);
                        break;
                    case ov7.g4 /* 258 */:
                        e27Var.f(j27Var);
                        break;
                    case ov7.h4 /* 259 */:
                        e27Var.e(j27Var);
                        break;
                    case ov7.i4 /* 260 */:
                        e27Var.k(j27Var);
                        break;
                    case ov7.j4 /* 261 */:
                        e27Var.getClass();
                        break;
                    case ov7.k4 /* 262 */:
                        e27Var.h(l27Var, j27Var, i2);
                        break;
                    case ov7.l4 /* 263 */:
                        e27Var.j(l27Var, j27Var, i2);
                        break;
                    case ov7.m4 /* 264 */:
                        e27Var.h(l27Var, j27Var, i2);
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
        t55 t55Var = this.c;
        ArrayList arrayList2 = t55Var.i;
        bo8 bo8Var = t55Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && t55Var.e().c.equals(((j27) obj).c)) {
            t55Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            j27 j27Var = (j27) ((d68) obj).b;
            bo8Var.x(j27Var);
            if (t55Var.v != null && j27Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    bo8Var.w((j27) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case ov7.f4 /* 257 */:
                    bo8Var.v((j27) obj);
                    break;
                case ov7.g4 /* 258 */:
                    bo8Var.w((j27) obj);
                    break;
                case ov7.h4 /* 259 */:
                    j27 j27Var2 = (j27) obj;
                    bo8Var.getClass();
                    if (j27Var2.c() != bo8Var && (q = bo8Var.q(j27Var2)) >= 0) {
                        bo8Var.C((ao8) bo8Var.I.get(q));
                        break;
                    }
                    break;
            }
        } else {
            j27 j27Var3 = (j27) ((d68) obj).b;
            arrayList3.add(j27Var3);
            bo8Var.v(j27Var3);
            bo8Var.x(j27Var3);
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
                        a((f27) obj3, i, obj, i2);
                    }
                    return;
                }
                l27 l27Var = (l27) ((WeakReference) arrayList2.get(size2)).get();
                if (l27Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(l27Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n25 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ q25 c;

    public n25(q25 q25Var) {
        this.c = q25Var;
    }

    public static void a(jz6 jz6Var, int i, Object obj, int i2) {
        pz6 pz6Var = jz6Var.a;
        iz6 iz6Var = jz6Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    iz6Var.l((rz6) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    iz6Var.a();
                    break;
                case 514:
                    iz6Var.c();
                    break;
                case 515:
                    iz6Var.b();
                    break;
            }
        }
        nz6 nz6Var = (i == 264 || i == 262) ? (nz6) ((a28) obj).b : (nz6) obj;
        nz6 nz6Var2 = (i == 264 || i == 262) ? (nz6) ((a28) obj).a : null;
        if (nz6Var != null) {
            boolean z = true;
            if ((jz6Var.d & 2) == 0 && !nz6Var.h(jz6Var.c)) {
                rz6 rz6Var = pz6.c().u;
                z = ((rz6Var == null ? false : rz6Var.d) && nz6Var.d() && i == 262 && i2 == 3 && nz6Var2 != null) ? true ^ nz6Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case nr7.f4 /* 257 */:
                        iz6Var.d(nz6Var);
                        break;
                    case nr7.g4 /* 258 */:
                        iz6Var.f(nz6Var);
                        break;
                    case nr7.h4 /* 259 */:
                        iz6Var.e(nz6Var);
                        break;
                    case nr7.i4 /* 260 */:
                        iz6Var.k(nz6Var);
                        break;
                    case nr7.j4 /* 261 */:
                        iz6Var.getClass();
                        break;
                    case nr7.k4 /* 262 */:
                        iz6Var.h(pz6Var, nz6Var, i2);
                        break;
                    case nr7.l4 /* 263 */:
                        iz6Var.j(pz6Var, nz6Var, i2);
                        break;
                    case nr7.m4 /* 264 */:
                        iz6Var.h(pz6Var, nz6Var, i2);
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
        q25 q25Var = this.c;
        ArrayList arrayList2 = q25Var.i;
        yj8 yj8Var = q25Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && q25Var.e().c.equals(((nz6) obj).c)) {
            q25Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            nz6 nz6Var = (nz6) ((a28) obj).b;
            yj8Var.x(nz6Var);
            if (q25Var.v != null && nz6Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    yj8Var.w((nz6) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case nr7.f4 /* 257 */:
                    yj8Var.v((nz6) obj);
                    break;
                case nr7.g4 /* 258 */:
                    yj8Var.w((nz6) obj);
                    break;
                case nr7.h4 /* 259 */:
                    nz6 nz6Var2 = (nz6) obj;
                    yj8Var.getClass();
                    if (nz6Var2.c() != yj8Var && (q = yj8Var.q(nz6Var2)) >= 0) {
                        yj8Var.C((xj8) yj8Var.I.get(q));
                        break;
                    }
                    break;
            }
        } else {
            nz6 nz6Var3 = (nz6) ((a28) obj).b;
            arrayList3.add(nz6Var3);
            yj8Var.v(nz6Var3);
            yj8Var.x(nz6Var3);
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
                        a((jz6) obj3, i, obj, i2);
                    }
                    return;
                }
                pz6 pz6Var = (pz6) ((WeakReference) arrayList2.get(size2)).get();
                if (pz6Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(pz6Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

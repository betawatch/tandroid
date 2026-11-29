// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q15 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ t15 c;

    public q15(t15 t15Var) {
        this.c = t15Var;
    }

    public static void a(cy6 cy6Var, int i, Object obj, int i2) {
        iy6 iy6Var = cy6Var.a;
        by6 by6Var = cy6Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    by6Var.l((ky6) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    by6Var.a();
                    break;
                case 514:
                    by6Var.c();
                    break;
                case 515:
                    by6Var.b();
                    break;
            }
        }
        gy6 gy6Var = (i == 264 || i == 262) ? (gy6) ((b08) obj).b : (gy6) obj;
        gy6 gy6Var2 = (i == 264 || i == 262) ? (gy6) ((b08) obj).a : null;
        if (gy6Var != null) {
            boolean z = true;
            if ((cy6Var.d & 2) == 0 && !gy6Var.h(cy6Var.c)) {
                ky6 ky6Var = iy6.c().u;
                z = ((ky6Var == null ? false : ky6Var.d) && gy6Var.d() && i == 262 && i2 == 3 && gy6Var2 != null) ? true ^ gy6Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case op7.f4 /* 257 */:
                        by6Var.d(gy6Var);
                        break;
                    case op7.g4 /* 258 */:
                        by6Var.f(gy6Var);
                        break;
                    case op7.h4 /* 259 */:
                        by6Var.e(gy6Var);
                        break;
                    case op7.i4 /* 260 */:
                        by6Var.k(gy6Var);
                        break;
                    case op7.j4 /* 261 */:
                        by6Var.getClass();
                        break;
                    case op7.k4 /* 262 */:
                        by6Var.h(iy6Var, gy6Var, i2);
                        break;
                    case op7.l4 /* 263 */:
                        by6Var.j(iy6Var, gy6Var, i2);
                        break;
                    case op7.m4 /* 264 */:
                        by6Var.h(iy6Var, gy6Var, i2);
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
        t15 t15Var = this.c;
        ArrayList arrayList2 = t15Var.i;
        vh8 vh8Var = t15Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && t15Var.e().c.equals(((gy6) obj).c)) {
            t15Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            gy6 gy6Var = (gy6) ((b08) obj).b;
            vh8Var.x(gy6Var);
            if (t15Var.v != null && gy6Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    vh8Var.w((gy6) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case op7.f4 /* 257 */:
                    vh8Var.v((gy6) obj);
                    break;
                case op7.g4 /* 258 */:
                    vh8Var.w((gy6) obj);
                    break;
                case op7.h4 /* 259 */:
                    gy6 gy6Var2 = (gy6) obj;
                    vh8Var.getClass();
                    if (gy6Var2.c() != vh8Var && (q = vh8Var.q(gy6Var2)) >= 0) {
                        vh8Var.C((uh8) vh8Var.I.get(q));
                        break;
                    }
                    break;
            }
        } else {
            gy6 gy6Var3 = (gy6) ((b08) obj).b;
            arrayList3.add(gy6Var3);
            vh8Var.v(gy6Var3);
            vh8Var.x(gy6Var3);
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
                        a((cy6) obj3, i, obj, i2);
                    }
                    return;
                }
                iy6 iy6Var = (iy6) ((WeakReference) arrayList2.get(size2)).get();
                if (iy6Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(iy6Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

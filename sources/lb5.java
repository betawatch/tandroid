// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lb5 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ ob5 c;

    public lb5(ob5 ob5Var) {
        this.c = ob5Var;
    }

    public static void a(t87 t87Var, int i, Object obj, int i2) {
        z87 z87Var = t87Var.a;
        s87 s87Var = t87Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    s87Var.l((b97) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    s87Var.a();
                    break;
                case 514:
                    s87Var.c();
                    break;
                case 515:
                    s87Var.b();
                    break;
            }
        }
        x87 x87Var = (i == 264 || i == 262) ? (x87) ((hd8) obj).b : (x87) obj;
        x87 x87Var2 = (i == 264 || i == 262) ? (x87) ((hd8) obj).a : null;
        if (x87Var != null) {
            boolean z = true;
            if ((t87Var.d & 2) == 0 && !x87Var.h(t87Var.c)) {
                b97 b97Var = z87.c().u;
                z = ((b97Var == null ? false : b97Var.d) && x87Var.d() && i == 262 && i2 == 3 && x87Var2 != null) ? true ^ x87Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case q28.f4 /* 257 */:
                        s87Var.d(x87Var);
                        break;
                    case q28.g4 /* 258 */:
                        s87Var.f(x87Var);
                        break;
                    case q28.h4 /* 259 */:
                        s87Var.e(x87Var);
                        break;
                    case q28.i4 /* 260 */:
                        s87Var.k(x87Var);
                        break;
                    case q28.j4 /* 261 */:
                        s87Var.getClass();
                        break;
                    case q28.k4 /* 262 */:
                        s87Var.h(z87Var, x87Var, i2);
                        break;
                    case q28.l4 /* 263 */:
                        s87Var.j(z87Var, x87Var, i2);
                        break;
                    case q28.m4 /* 264 */:
                        s87Var.h(z87Var, x87Var, i2);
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
        ob5 ob5Var = this.c;
        ArrayList arrayList2 = ob5Var.i;
        fv8 fv8Var = ob5Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && ob5Var.e().c.equals(((x87) obj).c)) {
            ob5Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            x87 x87Var = (x87) ((hd8) obj).b;
            fv8Var.x(x87Var);
            if (ob5Var.v != null && x87Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    fv8Var.w((x87) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case q28.f4 /* 257 */:
                    fv8Var.v((x87) obj);
                    break;
                case q28.g4 /* 258 */:
                    fv8Var.w((x87) obj);
                    break;
                case q28.h4 /* 259 */:
                    x87 x87Var2 = (x87) obj;
                    fv8Var.getClass();
                    if (x87Var2.c() != fv8Var && (q = fv8Var.q(x87Var2)) >= 0) {
                        fv8Var.C((ev8) fv8Var.L.get(q));
                        break;
                    }
                    break;
            }
        } else {
            x87 x87Var3 = (x87) ((hd8) obj).b;
            arrayList3.add(x87Var3);
            fv8Var.v(x87Var3);
            fv8Var.x(x87Var3);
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
                        a((t87) obj3, i, obj, i2);
                    }
                    return;
                }
                z87 z87Var = (z87) ((WeakReference) arrayList2.get(size2)).get();
                if (z87Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(z87Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b55 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ e55 c;

    public b55(e55 e55Var) {
        this.c = e55Var;
    }

    public static void a(x17 x17Var, int i, Object obj, int i2) {
        d27 d27Var = x17Var.a;
        w17 w17Var = x17Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    w17Var.l((f27) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    w17Var.a();
                    break;
                case 514:
                    w17Var.c();
                    break;
                case 515:
                    w17Var.b();
                    break;
            }
        }
        b27 b27Var = (i == 264 || i == 262) ? (b27) ((n58) obj).b : (b27) obj;
        b27 b27Var2 = (i == 264 || i == 262) ? (b27) ((n58) obj).a : null;
        if (b27Var != null) {
            boolean z = true;
            if ((x17Var.d & 2) == 0 && !b27Var.h(x17Var.c)) {
                f27 f27Var = d27.c().u;
                z = ((f27Var == null ? false : f27Var.d) && b27Var.d() && i == 262 && i2 == 3 && b27Var2 != null) ? true ^ b27Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case dv7.f4 /* 257 */:
                        w17Var.d(b27Var);
                        break;
                    case dv7.g4 /* 258 */:
                        w17Var.f(b27Var);
                        break;
                    case dv7.h4 /* 259 */:
                        w17Var.e(b27Var);
                        break;
                    case dv7.i4 /* 260 */:
                        w17Var.k(b27Var);
                        break;
                    case dv7.j4 /* 261 */:
                        w17Var.getClass();
                        break;
                    case dv7.k4 /* 262 */:
                        w17Var.h(d27Var, b27Var, i2);
                        break;
                    case dv7.l4 /* 263 */:
                        w17Var.j(d27Var, b27Var, i2);
                        break;
                    case dv7.m4 /* 264 */:
                        w17Var.h(d27Var, b27Var, i2);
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
        e55 e55Var = this.c;
        ArrayList arrayList2 = e55Var.i;
        ln8 ln8Var = e55Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && e55Var.e().c.equals(((b27) obj).c)) {
            e55Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            b27 b27Var = (b27) ((n58) obj).b;
            ln8Var.x(b27Var);
            if (e55Var.v != null && b27Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    ln8Var.w((b27) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case dv7.f4 /* 257 */:
                    ln8Var.v((b27) obj);
                    break;
                case dv7.g4 /* 258 */:
                    ln8Var.w((b27) obj);
                    break;
                case dv7.h4 /* 259 */:
                    b27 b27Var2 = (b27) obj;
                    ln8Var.getClass();
                    if (b27Var2.c() != ln8Var && (q = ln8Var.q(b27Var2)) >= 0) {
                        ln8Var.C((kn8) ln8Var.I.get(q));
                        break;
                    }
                    break;
            }
        } else {
            b27 b27Var3 = (b27) ((n58) obj).b;
            arrayList3.add(b27Var3);
            ln8Var.v(b27Var3);
            ln8Var.x(b27Var3);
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
                        a((x17) obj3, i, obj, i2);
                    }
                    return;
                }
                d27 d27Var = (d27) ((WeakReference) arrayList2.get(size2)).get();
                if (d27Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(d27Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

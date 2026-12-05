// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class q35 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ t35 c;

    public q35(t35 t35Var) {
        this.c = t35Var;
    }

    public static void a(n07 n07Var, int i, Object obj, int i2) {
        t07 t07Var = n07Var.a;
        m07 m07Var = n07Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    m07Var.l((v07) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    m07Var.a();
                    break;
                case 514:
                    m07Var.c();
                    break;
                case 515:
                    m07Var.b();
                    break;
            }
        }
        r07 r07Var = (i == 264 || i == 262) ? (r07) ((z38) obj).b : (r07) obj;
        r07 r07Var2 = (i == 264 || i == 262) ? (r07) ((z38) obj).a : null;
        if (r07Var != null) {
            boolean z = true;
            if ((n07Var.d & 2) == 0 && !r07Var.h(n07Var.c)) {
                v07 v07Var = t07.c().u;
                z = ((v07Var == null ? false : v07Var.d) && r07Var.d() && i == 262 && i2 == 3 && r07Var2 != null) ? true ^ r07Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case rt7.f4 /* 257 */:
                        m07Var.d(r07Var);
                        break;
                    case rt7.g4 /* 258 */:
                        m07Var.f(r07Var);
                        break;
                    case rt7.h4 /* 259 */:
                        m07Var.e(r07Var);
                        break;
                    case rt7.i4 /* 260 */:
                        m07Var.k(r07Var);
                        break;
                    case rt7.j4 /* 261 */:
                        m07Var.getClass();
                        break;
                    case rt7.k4 /* 262 */:
                        m07Var.h(t07Var, r07Var, i2);
                        break;
                    case rt7.l4 /* 263 */:
                        m07Var.j(t07Var, r07Var, i2);
                        break;
                    case rt7.m4 /* 264 */:
                        m07Var.h(t07Var, r07Var, i2);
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
        t35 t35Var = this.c;
        ArrayList arrayList2 = t35Var.i;
        xl8 xl8Var = t35Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && t35Var.e().c.equals(((r07) obj).c)) {
            t35Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            r07 r07Var = (r07) ((z38) obj).b;
            xl8Var.x(r07Var);
            if (t35Var.v != null && r07Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    xl8Var.w((r07) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case rt7.f4 /* 257 */:
                    xl8Var.v((r07) obj);
                    break;
                case rt7.g4 /* 258 */:
                    xl8Var.w((r07) obj);
                    break;
                case rt7.h4 /* 259 */:
                    r07 r07Var2 = (r07) obj;
                    xl8Var.getClass();
                    if (r07Var2.c() != xl8Var && (q = xl8Var.q(r07Var2)) >= 0) {
                        xl8Var.C((wl8) xl8Var.I.get(q));
                        break;
                    }
                    break;
            }
        } else {
            r07 r07Var3 = (r07) ((z38) obj).b;
            arrayList3.add(r07Var3);
            xl8Var.v(r07Var3);
            xl8Var.x(r07Var3);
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
                        a((n07) obj3, i, obj, i2);
                    }
                    return;
                }
                t07 t07Var = (t07) ((WeakReference) arrayList2.get(size2)).get();
                if (t07Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(t07Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

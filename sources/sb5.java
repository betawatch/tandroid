// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sb5 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ vb5 c;

    public sb5(vb5 vb5Var) {
        this.c = vb5Var;
    }

    public static void a(p97 p97Var, int i, Object obj, int i2) {
        v97 v97Var = p97Var.a;
        o97 o97Var = p97Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    o97Var.l((x97) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    o97Var.a();
                    break;
                case 514:
                    o97Var.c();
                    break;
                case 515:
                    o97Var.b();
                    break;
            }
        }
        t97 t97Var = (i == 264 || i == 262) ? (t97) ((me8) obj).b : (t97) obj;
        t97 t97Var2 = (i == 264 || i == 262) ? (t97) ((me8) obj).a : null;
        if (t97Var != null) {
            boolean z = true;
            if ((p97Var.d & 2) == 0 && !t97Var.h(p97Var.c)) {
                x97 x97Var = v97.c().u;
                z = ((x97Var == null ? false : x97Var.d) && t97Var.d() && i == 262 && i2 == 3 && t97Var2 != null) ? true ^ t97Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case j38.f4 /* 257 */:
                        o97Var.d(t97Var);
                        break;
                    case j38.g4 /* 258 */:
                        o97Var.f(t97Var);
                        break;
                    case j38.h4 /* 259 */:
                        o97Var.e(t97Var);
                        break;
                    case j38.i4 /* 260 */:
                        o97Var.k(t97Var);
                        break;
                    case j38.j4 /* 261 */:
                        o97Var.getClass();
                        break;
                    case j38.k4 /* 262 */:
                        o97Var.h(v97Var, t97Var, i2);
                        break;
                    case j38.l4 /* 263 */:
                        o97Var.j(v97Var, t97Var, i2);
                        break;
                    case j38.m4 /* 264 */:
                        o97Var.h(v97Var, t97Var, i2);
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
        vb5 vb5Var = this.c;
        ArrayList arrayList2 = vb5Var.i;
        kw8 kw8Var = vb5Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && vb5Var.e().c.equals(((t97) obj).c)) {
            vb5Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            t97 t97Var = (t97) ((me8) obj).b;
            kw8Var.x(t97Var);
            if (vb5Var.v != null && t97Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    kw8Var.w((t97) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case j38.f4 /* 257 */:
                    kw8Var.v((t97) obj);
                    break;
                case j38.g4 /* 258 */:
                    kw8Var.w((t97) obj);
                    break;
                case j38.h4 /* 259 */:
                    t97 t97Var2 = (t97) obj;
                    kw8Var.getClass();
                    if (t97Var2.c() != kw8Var && (q = kw8Var.q(t97Var2)) >= 0) {
                        kw8Var.C((jw8) kw8Var.L.get(q));
                        break;
                    }
                    break;
            }
        } else {
            t97 t97Var3 = (t97) ((me8) obj).b;
            arrayList3.add(t97Var3);
            kw8Var.v(t97Var3);
            kw8Var.x(t97Var3);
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
                        a((p97) obj3, i, obj, i2);
                    }
                    return;
                }
                v97 v97Var = (v97) ((WeakReference) arrayList2.get(size2)).get();
                if (v97Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(v97Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

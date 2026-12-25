// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pb5 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ sb5 c;

    public pb5(sb5 sb5Var) {
        this.c = sb5Var;
    }

    public static void a(a97 a97Var, int i, Object obj, int i2) {
        g97 g97Var = a97Var.a;
        z87 z87Var = a97Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    z87Var.l((i97) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    z87Var.a();
                    break;
                case 514:
                    z87Var.c();
                    break;
                case 515:
                    z87Var.b();
                    break;
            }
        }
        e97 e97Var = (i == 264 || i == 262) ? (e97) ((md8) obj).b : (e97) obj;
        e97 e97Var2 = (i == 264 || i == 262) ? (e97) ((md8) obj).a : null;
        if (e97Var != null) {
            boolean z = true;
            if ((a97Var.d & 2) == 0 && !e97Var.h(a97Var.c)) {
                i97 i97Var = g97.c().u;
                z = ((i97Var == null ? false : i97Var.d) && e97Var.d() && i == 262 && i2 == 3 && e97Var2 != null) ? true ^ e97Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case v28.f4 /* 257 */:
                        z87Var.d(e97Var);
                        break;
                    case v28.g4 /* 258 */:
                        z87Var.f(e97Var);
                        break;
                    case v28.h4 /* 259 */:
                        z87Var.e(e97Var);
                        break;
                    case v28.i4 /* 260 */:
                        z87Var.k(e97Var);
                        break;
                    case v28.j4 /* 261 */:
                        z87Var.getClass();
                        break;
                    case v28.k4 /* 262 */:
                        z87Var.h(g97Var, e97Var, i2);
                        break;
                    case v28.l4 /* 263 */:
                        z87Var.j(g97Var, e97Var, i2);
                        break;
                    case v28.m4 /* 264 */:
                        z87Var.h(g97Var, e97Var, i2);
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
        sb5 sb5Var = this.c;
        ArrayList arrayList2 = sb5Var.i;
        kv8 kv8Var = sb5Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && sb5Var.e().c.equals(((e97) obj).c)) {
            sb5Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            e97 e97Var = (e97) ((md8) obj).b;
            kv8Var.x(e97Var);
            if (sb5Var.v != null && e97Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    kv8Var.w((e97) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case v28.f4 /* 257 */:
                    kv8Var.v((e97) obj);
                    break;
                case v28.g4 /* 258 */:
                    kv8Var.w((e97) obj);
                    break;
                case v28.h4 /* 259 */:
                    e97 e97Var2 = (e97) obj;
                    kv8Var.getClass();
                    if (e97Var2.c() != kv8Var && (q = kv8Var.q(e97Var2)) >= 0) {
                        kv8Var.C((jv8) kv8Var.L.get(q));
                        break;
                    }
                    break;
            }
        } else {
            e97 e97Var3 = (e97) ((md8) obj).b;
            arrayList3.add(e97Var3);
            kv8Var.v(e97Var3);
            kv8Var.x(e97Var3);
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
                        a((a97) obj3, i, obj, i2);
                    }
                    return;
                }
                g97 g97Var = (g97) ((WeakReference) arrayList2.get(size2)).get();
                if (g97Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(g97Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u25 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ x25 c;

    public u25(x25 x25Var) {
        this.c = x25Var;
    }

    public static void a(mx6 mx6Var, int i, Object obj, int i2) {
        sx6 sx6Var = mx6Var.a;
        lx6 lx6Var = mx6Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    lx6Var.l((ux6) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    lx6Var.a();
                    break;
                case 514:
                    lx6Var.c();
                    break;
                case 515:
                    lx6Var.b();
                    break;
            }
        }
        qx6 qx6Var = (i == 264 || i == 262) ? (qx6) ((f18) obj).b : (qx6) obj;
        qx6 qx6Var2 = (i == 264 || i == 262) ? (qx6) ((f18) obj).a : null;
        if (qx6Var != null) {
            boolean z = true;
            if ((mx6Var.d & 2) == 0 && !qx6Var.h(mx6Var.c)) {
                ux6 ux6Var = sx6.c().u;
                z = ((ux6Var == null ? false : ux6Var.d) && qx6Var.d() && i == 262 && i2 == 3 && qx6Var2 != null) ? true ^ qx6Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case jq7.f4 /* 257 */:
                        lx6Var.d(qx6Var);
                        break;
                    case jq7.g4 /* 258 */:
                        lx6Var.f(qx6Var);
                        break;
                    case jq7.h4 /* 259 */:
                        lx6Var.e(qx6Var);
                        break;
                    case jq7.i4 /* 260 */:
                        lx6Var.k(qx6Var);
                        break;
                    case jq7.j4 /* 261 */:
                        lx6Var.getClass();
                        break;
                    case jq7.k4 /* 262 */:
                        lx6Var.h(sx6Var, qx6Var, i2);
                        break;
                    case jq7.l4 /* 263 */:
                        lx6Var.j(sx6Var, qx6Var, i2);
                        break;
                    case jq7.m4 /* 264 */:
                        lx6Var.h(sx6Var, qx6Var, i2);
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
        x25 x25Var = this.c;
        ArrayList arrayList2 = x25Var.i;
        zh8 zh8Var = x25Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && x25Var.e().c.equals(((qx6) obj).c)) {
            x25Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            qx6 qx6Var = (qx6) ((f18) obj).b;
            zh8Var.x(qx6Var);
            if (x25Var.v != null && qx6Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    zh8Var.w((qx6) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case jq7.f4 /* 257 */:
                    zh8Var.v((qx6) obj);
                    break;
                case jq7.g4 /* 258 */:
                    zh8Var.w((qx6) obj);
                    break;
                case jq7.h4 /* 259 */:
                    qx6 qx6Var2 = (qx6) obj;
                    zh8Var.getClass();
                    if (qx6Var2.c() != zh8Var && (q = zh8Var.q(qx6Var2)) >= 0) {
                        zh8Var.C((yh8) zh8Var.L.get(q));
                        break;
                    }
                    break;
            }
        } else {
            qx6 qx6Var3 = (qx6) ((f18) obj).b;
            arrayList3.add(qx6Var3);
            zh8Var.v(qx6Var3);
            zh8Var.x(qx6Var3);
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
                        a((mx6) obj3, i, obj, i2);
                    }
                    return;
                }
                sx6 sx6Var = (sx6) ((WeakReference) arrayList2.get(size2)).get();
                if (sx6Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(sx6Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

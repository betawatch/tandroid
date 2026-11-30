// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class p15 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ s15 c;

    public p15(s15 s15Var) {
        this.c = s15Var;
    }

    public static void a(ky6 ky6Var, int i, Object obj, int i2) {
        qy6 qy6Var = ky6Var.a;
        jy6 jy6Var = ky6Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    jy6Var.l((sy6) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    jy6Var.a();
                    break;
                case 514:
                    jy6Var.c();
                    break;
                case 515:
                    jy6Var.b();
                    break;
            }
        }
        oy6 oy6Var = (i == 264 || i == 262) ? (oy6) ((w08) obj).b : (oy6) obj;
        oy6 oy6Var2 = (i == 264 || i == 262) ? (oy6) ((w08) obj).a : null;
        if (oy6Var != null) {
            boolean z = true;
            if ((ky6Var.d & 2) == 0 && !oy6Var.h(ky6Var.c)) {
                sy6 sy6Var = qy6.c().u;
                z = ((sy6Var == null ? false : sy6Var.d) && oy6Var.d() && i == 262 && i2 == 3 && oy6Var2 != null) ? true ^ oy6Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case lq7.f4 /* 257 */:
                        jy6Var.d(oy6Var);
                        break;
                    case lq7.g4 /* 258 */:
                        jy6Var.f(oy6Var);
                        break;
                    case lq7.h4 /* 259 */:
                        jy6Var.e(oy6Var);
                        break;
                    case lq7.i4 /* 260 */:
                        jy6Var.k(oy6Var);
                        break;
                    case lq7.j4 /* 261 */:
                        jy6Var.getClass();
                        break;
                    case lq7.k4 /* 262 */:
                        jy6Var.h(qy6Var, oy6Var, i2);
                        break;
                    case lq7.l4 /* 263 */:
                        jy6Var.j(qy6Var, oy6Var, i2);
                        break;
                    case lq7.m4 /* 264 */:
                        jy6Var.h(qy6Var, oy6Var, i2);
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
        s15 s15Var = this.c;
        ArrayList arrayList2 = s15Var.i;
        ui8 ui8Var = s15Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && s15Var.e().c.equals(((oy6) obj).c)) {
            s15Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            oy6 oy6Var = (oy6) ((w08) obj).b;
            ui8Var.x(oy6Var);
            if (s15Var.v != null && oy6Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    ui8Var.w((oy6) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case lq7.f4 /* 257 */:
                    ui8Var.v((oy6) obj);
                    break;
                case lq7.g4 /* 258 */:
                    ui8Var.w((oy6) obj);
                    break;
                case lq7.h4 /* 259 */:
                    oy6 oy6Var2 = (oy6) obj;
                    ui8Var.getClass();
                    if (oy6Var2.c() != ui8Var && (q = ui8Var.q(oy6Var2)) >= 0) {
                        ui8Var.C((ti8) ui8Var.I.get(q));
                        break;
                    }
                    break;
            }
        } else {
            oy6 oy6Var3 = (oy6) ((w08) obj).b;
            arrayList3.add(oy6Var3);
            ui8Var.v(oy6Var3);
            ui8Var.x(oy6Var3);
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
                        a((ky6) obj3, i, obj, i2);
                    }
                    return;
                }
                qy6 qy6Var = (qy6) ((WeakReference) arrayList2.get(size2)).get();
                if (qy6Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(qy6Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

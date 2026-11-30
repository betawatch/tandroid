// default package

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u05 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ x05 c;

    public u05(x05 x05Var) {
        this.c = x05Var;
    }

    public static void a(jx6 jx6Var, int i, Object obj, int i2) {
        px6 px6Var = jx6Var.a;
        ix6 ix6Var = jx6Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    ix6Var.l((rx6) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    ix6Var.a();
                    break;
                case 514:
                    ix6Var.c();
                    break;
                case 515:
                    ix6Var.b();
                    break;
            }
        }
        nx6 nx6Var = (i == 264 || i == 262) ? (nx6) ((pz7) obj).b : (nx6) obj;
        nx6 nx6Var2 = (i == 264 || i == 262) ? (nx6) ((pz7) obj).a : null;
        if (nx6Var != null) {
            boolean z = true;
            if ((jx6Var.d & 2) == 0 && !nx6Var.h(jx6Var.c)) {
                rx6 rx6Var = px6.c().u;
                z = ((rx6Var == null ? false : rx6Var.d) && nx6Var.d() && i == 262 && i2 == 3 && nx6Var2 != null) ? true ^ nx6Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case ep7.f4 /* 257 */:
                        ix6Var.d(nx6Var);
                        break;
                    case ep7.g4 /* 258 */:
                        ix6Var.f(nx6Var);
                        break;
                    case ep7.h4 /* 259 */:
                        ix6Var.e(nx6Var);
                        break;
                    case ep7.i4 /* 260 */:
                        ix6Var.k(nx6Var);
                        break;
                    case ep7.j4 /* 261 */:
                        ix6Var.getClass();
                        break;
                    case ep7.k4 /* 262 */:
                        ix6Var.h(px6Var, nx6Var, i2);
                        break;
                    case ep7.l4 /* 263 */:
                        ix6Var.j(px6Var, nx6Var, i2);
                        break;
                    case ep7.m4 /* 264 */:
                        ix6Var.h(px6Var, nx6Var, i2);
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
        x05 x05Var = this.c;
        ArrayList arrayList2 = x05Var.i;
        mh8 mh8Var = x05Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && x05Var.e().c.equals(((nx6) obj).c)) {
            x05Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            nx6 nx6Var = (nx6) ((pz7) obj).b;
            mh8Var.x(nx6Var);
            if (x05Var.v != null && nx6Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    mh8Var.w((nx6) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case ep7.f4 /* 257 */:
                    mh8Var.v((nx6) obj);
                    break;
                case ep7.g4 /* 258 */:
                    mh8Var.w((nx6) obj);
                    break;
                case ep7.h4 /* 259 */:
                    nx6 nx6Var2 = (nx6) obj;
                    mh8Var.getClass();
                    if (nx6Var2.c() != mh8Var && (q = mh8Var.q(nx6Var2)) >= 0) {
                        mh8Var.C((lh8) mh8Var.I.get(q));
                        break;
                    }
                    break;
            }
        } else {
            nx6 nx6Var3 = (nx6) ((pz7) obj).b;
            arrayList3.add(nx6Var3);
            mh8Var.v(nx6Var3);
            mh8Var.x(nx6Var3);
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
                        a((jx6) obj3, i, obj, i2);
                    }
                    return;
                }
                px6 px6Var = (px6) ((WeakReference) arrayList2.get(size2)).get();
                if (px6Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(px6Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}

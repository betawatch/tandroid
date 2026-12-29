// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j61 {
    public static volatile j61[] e = new j61[4];
    public static final Object[] f = new Object[4];
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c = false;
    public boolean d = false;

    static {
        for (int i = 0; i < 4; i++) {
            f[i] = new Object();
        }
    }

    public j61(int i) {
        this.a = i;
    }

    public static j61 d(int i) {
        j61 j61Var;
        j61 j61Var2 = e[i];
        if (j61Var2 != null) {
            return j61Var2;
        }
        synchronized (f[i]) {
            j61Var = e[i];
            if (j61Var == null) {
                j61[] j61VarArr = e;
                j61 j61Var3 = new j61(i);
                j61VarArr[i] = j61Var3;
                j61Var = j61Var3;
            }
        }
        return j61Var;
    }

    public final void a(f61 f61Var, String str) {
        eub c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            ex7.f(this.a).k(ex7.L1, new Object[0]);
            byte b = 8;
            v41.b0(f61Var).U(fj6.M0(2131752658, null), true, new qm7(this, indexOf, c, b), new kw0(this, str, c, b)).j();
        }
    }

    public final void b(eub eubVar, u4c u4cVar, hx1 hx1Var) {
        end endVar = new end();
        endVar.slug = eubVar.link;
        if (!u4cVar.entities.isEmpty()) {
            u4cVar.flags |= 1;
        }
        if (!TextUtils.isEmpty(u4cVar.title)) {
            u4cVar.flags |= 2;
        }
        endVar.link = u4cVar;
        ConnectionsManager.getInstance(this.a).sendRequest(endVar, new dp0((Object) this, (Object) eubVar, (Object) hx1Var, (byte) 9));
    }

    public final eub c(String str) {
        eub eubVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return null;
            }
            eubVar = (eub) arrayList.get(i);
            if (!TextUtils.equals(eubVar.link, str)) {
                if (!TextUtils.equals(eubVar.link, "https://" + str)) {
                    if (!TextUtils.equals(eubVar.link, "https://t.me/m/" + str)) {
                        if (TextUtils.equals(eubVar.link, "tg://message?slug=" + str)) {
                            break;
                        }
                        i++;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        return eubVar;
    }

    public final void e(boolean z, boolean z2) {
        if (this.c) {
            return;
        }
        if (!this.d || (z2 && !z)) {
            this.c = true;
            int i = this.a;
            if (z) {
                cn7 c0 = cn7.c0(i);
                c0.a.b(new lh7((Object) this, (Object) c0, z2, (byte) 6));
            } else {
                ConnectionsManager.getInstance(i).sendRequest(new cnd((byte) 4), new h61(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        cn7 c0 = cn7.c0(this.a);
        c0.a.b(new i61(c0, arrayList, (byte) 0));
    }
}

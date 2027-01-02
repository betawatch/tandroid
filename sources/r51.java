// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r51 {
    public static volatile r51[] e = new r51[4];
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

    public r51(int i) {
        this.a = i;
    }

    public static r51 d(int i) {
        r51 r51Var;
        r51 r51Var2 = e[i];
        if (r51Var2 != null) {
            return r51Var2;
        }
        synchronized (f[i]) {
            r51Var = e[i];
            if (r51Var == null) {
                r51[] r51VarArr = e;
                r51 r51Var3 = new r51(i);
                r51VarArr[i] = r51Var3;
                r51Var = r51Var3;
            }
        }
        return r51Var;
    }

    public final void a(n51 n51Var, String str) {
        cib c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            jq7.f(this.a).k(jq7.L1, new Object[0]);
            byte b = 8;
            d41.b0(n51Var).U(md6.M0(2131752658, null), true, new ce7(this, indexOf, c, b), new vv0(this, str, c, b)).j();
        }
    }

    public final void b(cib cibVar, dyb dybVar, tv1 tv1Var) {
        lwd lwdVar = new lwd();
        lwdVar.slug = cibVar.link;
        if (!dybVar.entities.isEmpty()) {
            dybVar.flags |= 1;
        }
        if (TextUtils.isEmpty(dybVar.title)) {
            dybVar.title = null;
        }
        lwdVar.link = dybVar;
        ConnectionsManager.getInstance(this.a).sendRequest(lwdVar, new to0((Object) this, (Object) cibVar, (Object) tv1Var, (byte) 9));
    }

    public final cib c(String str) {
        cib cibVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return null;
            }
            cibVar = (cib) arrayList.get(i);
            if (!TextUtils.equals(cibVar.link, str)) {
                if (!TextUtils.equals(cibVar.link, "https://" + str)) {
                    if (!TextUtils.equals(cibVar.link, "https://t.me/m/" + str)) {
                        if (TextUtils.equals(cibVar.link, "tg://message?slug=" + str)) {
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
        return cibVar;
    }

    public final void e(boolean z, boolean z2) {
        if (this.c) {
            return;
        }
        if (!this.d || (z2 && !z)) {
            this.c = true;
            int i = this.a;
            if (z) {
                hg7 c0 = hg7.c0(i);
                c0.a.b(new xa7((Object) this, (Object) c0, z2, (byte) 6));
            } else {
                ConnectionsManager.getInstance(i).sendRequest(new jwd((byte) 4), new p51(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        hg7 c0 = hg7.c0(this.a);
        c0.a.b(new q51(c0, arrayList, (byte) 0));
    }
}

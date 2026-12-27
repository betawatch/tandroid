// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k71 {
    public static volatile k71[] e = new k71[4];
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

    public k71(int i) {
        this.a = i;
    }

    public static k71 d(int i) {
        k71 k71Var;
        k71 k71Var2 = e[i];
        if (k71Var2 != null) {
            return k71Var2;
        }
        synchronized (f[i]) {
            k71Var = e[i];
            if (k71Var == null) {
                k71[] k71VarArr = e;
                k71 k71Var3 = new k71(i);
                k71VarArr[i] = k71Var3;
                k71Var = k71Var3;
            }
        }
        return k71Var;
    }

    public final void a(g71 g71Var, String str) {
        TL_account.TL_businessChatLink c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            q28.f(this.a).k(q28.L1, new Object[0]);
            w51.b0(g71Var).U(oo6.M0(2131752658, null), true, new bs7((Object) this, indexOf, (Object) c, (byte) 8), new fy0(this, str, c, (byte) 7)).j();
        }
    }

    public final void b(TL_account.TL_businessChatLink tL_businessChatLink, TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink, az1 az1Var) {
        rqc rqcVar = new rqc();
        rqcVar.slug = tL_businessChatLink.link;
        if (!tL_inputBusinessChatLink.entities.isEmpty()) {
            tL_inputBusinessChatLink.flags |= 1;
        }
        if (!TextUtils.isEmpty(tL_inputBusinessChatLink.title)) {
            tL_inputBusinessChatLink.flags |= 2;
        }
        rqcVar.link = tL_inputBusinessChatLink;
        ConnectionsManager.getInstance(this.a).sendRequest(rqcVar, new aq0((Object) this, (Object) tL_businessChatLink, (Object) az1Var, (byte) 9));
    }

    public final TL_account.TL_businessChatLink c(String str) {
        TL_account.TL_businessChatLink tL_businessChatLink;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return null;
            }
            tL_businessChatLink = (TL_account.TL_businessChatLink) arrayList.get(i);
            if (!TextUtils.equals(tL_businessChatLink.link, str)) {
                if (!TextUtils.equals(tL_businessChatLink.link, "https://" + str)) {
                    if (!TextUtils.equals(tL_businessChatLink.link, "https://t.me/m/" + str)) {
                        if (TextUtils.equals(tL_businessChatLink.link, "tg://message?slug=" + str)) {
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
        return tL_businessChatLink;
    }

    public final void e(boolean z, boolean z2) {
        if (this.c) {
            return;
        }
        if (!this.d || (z2 && !z)) {
            this.c = true;
            int i = this.a;
            if (z) {
                ms7 b0 = ms7.b0(i);
                b0.a.b(new an7((Object) this, (Object) b0, z2, (byte) 6));
            } else {
                ConnectionsManager.getInstance(i).sendRequest(new sqc((byte) 2), new i71(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        ms7 b0 = ms7.b0(this.a);
        b0.a.b(new j71(b0, arrayList, (byte) 0));
    }
}

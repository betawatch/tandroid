// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d51 {
    public static volatile d51[] e = new d51[4];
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

    public d51(int i) {
        this.a = i;
    }

    public static d51 d(int i) {
        d51 d51Var;
        d51 d51Var2 = e[i];
        if (d51Var2 != null) {
            return d51Var2;
        }
        synchronized (f[i]) {
            d51Var = e[i];
            if (d51Var == null) {
                d51[] d51VarArr = e;
                d51 d51Var3 = new d51(i);
                d51VarArr[i] = d51Var3;
                d51Var = d51Var3;
            }
        }
        return d51Var;
    }

    public final void a(z41 z41Var, String str) {
        TL_account.TL_businessChatLink c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            nr7.f(this.a).k(nr7.J1, new Object[0]);
            byte b = 8;
            p31.b0(z41Var).U(ve6.M0(2131752688, null), true, new mi7(this, indexOf, c, b), new fv0(this, str, c, b)).j();
        }
    }

    public final void b(TL_account.TL_businessChatLink tL_businessChatLink, TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink, uw1 uw1Var) {
        TL_account.editBusinessChatLink editbusinesschatlink = new TL_account.editBusinessChatLink();
        editbusinesschatlink.slug = tL_businessChatLink.link;
        if (!tL_inputBusinessChatLink.entities.isEmpty()) {
            tL_inputBusinessChatLink.flags |= 1;
        }
        if (!TextUtils.isEmpty(tL_inputBusinessChatLink.title)) {
            tL_inputBusinessChatLink.flags |= 2;
        }
        editbusinesschatlink.link = tL_inputBusinessChatLink;
        ConnectionsManager.getInstance(this.a).sendRequest(editbusinesschatlink, new qn0((Object) this, (Object) tL_businessChatLink, (Object) uw1Var, (byte) 9));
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
                vi7 a0 = vi7.a0(i);
                a0.a.c(new kd7((Object) this, (Object) a0, z2, (byte) 6));
            } else {
                ConnectionsManager.getInstance(i).sendRequest(new TL_account.getBusinessChatLinks(), new b51(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        vi7 a0 = vi7.a0(this.a);
        a0.a.c(new c51(a0, arrayList, (byte) 0));
    }
}

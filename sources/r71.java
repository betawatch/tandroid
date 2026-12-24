// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_editBusinessChatLink;
import org.telegram.tlgen.TLMethod_account_getBusinessChatLinks;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r71 {
    public static volatile r71[] e = new r71[4];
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

    public r71(int i) {
        this.a = i;
    }

    public static r71 d(int i) {
        r71 r71Var;
        r71 r71Var2 = e[i];
        if (r71Var2 != null) {
            return r71Var2;
        }
        synchronized (f[i]) {
            r71Var = e[i];
            if (r71Var == null) {
                r71[] r71VarArr = e;
                r71 r71Var3 = new r71(i);
                r71VarArr[i] = r71Var3;
                r71Var = r71Var3;
            }
        }
        return r71Var;
    }

    public final void a(n71 n71Var, String str) {
        TL_account.TL_businessChatLink c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            j38.f(this.a).k(j38.L1, new Object[0]);
            d61.b0(n71Var).U(xo6.M0(2131752658, null), true, new us7((Object) this, indexOf, (Object) c, (byte) 8), new ky0(this, str, c, (byte) 7)).j();
        }
    }

    public final void b(TL_account.TL_businessChatLink tL_businessChatLink, TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink, iz1 iz1Var) {
        TLMethod_account_editBusinessChatLink tLMethod_account_editBusinessChatLink = new TLMethod_account_editBusinessChatLink();
        tLMethod_account_editBusinessChatLink.slug = tL_businessChatLink.link;
        if (!tL_inputBusinessChatLink.entities.isEmpty()) {
            tL_inputBusinessChatLink.flags |= 1;
        }
        if (!TextUtils.isEmpty(tL_inputBusinessChatLink.title)) {
            tL_inputBusinessChatLink.flags |= 2;
        }
        tLMethod_account_editBusinessChatLink.link = tL_inputBusinessChatLink;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_editBusinessChatLink, new eq0((Object) this, (Object) tL_businessChatLink, (Object) iz1Var, (byte) 9));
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
                et7 a0 = et7.a0(i);
                a0.a.b(new xn7((Object) this, (Object) a0, z2, (byte) 6));
            } else {
                ConnectionsManager.getInstance(i).sendRequest(new TLMethod_account_getBusinessChatLinks(), new p71(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        et7 a0 = et7.a0(this.a);
        a0.a.b(new q71(a0, arrayList, (byte) 0));
    }
}

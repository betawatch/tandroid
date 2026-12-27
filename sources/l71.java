// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l71 {
    public static volatile l71[] e = new l71[4];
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

    public l71(int i) {
        this.a = i;
    }

    public static l71 d(int i) {
        l71 l71Var;
        l71 l71Var2 = e[i];
        if (l71Var2 != null) {
            return l71Var2;
        }
        synchronized (f[i]) {
            l71Var = e[i];
            if (l71Var == null) {
                l71[] l71VarArr = e;
                l71 l71Var3 = new l71(i);
                l71VarArr[i] = l71Var3;
                l71Var = l71Var3;
            }
        }
        return l71Var;
    }

    public final void a(h71 h71Var, String str) {
        TL_account.TL_businessChatLink c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            e38.f(this.a).k(e38.L1, new Object[0]);
            x51.b0(h71Var).U(qo6.M0(2131752658, null), true, new ps7((Object) this, indexOf, (Object) c, (byte) 8), new fy0(this, str, c, (byte) 7)).j();
        }
    }

    public final void b(TL_account.TL_businessChatLink tL_businessChatLink, TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink, bz1 bz1Var) {
        zrc zrcVar = new zrc();
        zrcVar.slug = tL_businessChatLink.link;
        if (!tL_inputBusinessChatLink.entities.isEmpty()) {
            tL_inputBusinessChatLink.flags |= 1;
        }
        if (!TextUtils.isEmpty(tL_inputBusinessChatLink.title)) {
            tL_inputBusinessChatLink.flags |= 2;
        }
        zrcVar.link = tL_inputBusinessChatLink;
        ConnectionsManager.getInstance(this.a).sendRequest(zrcVar, new aq0((Object) this, (Object) tL_businessChatLink, (Object) bz1Var, (byte) 9));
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
                at7 b0 = at7.b0(i);
                b0.a.b(new pn7((Object) this, (Object) b0, z2, (byte) 6));
            } else {
                ConnectionsManager.getInstance(i).sendRequest(new asc((byte) 2), new j71(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        at7 b0 = at7.b0(this.a);
        b0.a.b(new k71(b0, arrayList, (byte) 0));
    }
}

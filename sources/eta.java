// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class eta extends ai9 {
    public final Context c;
    public final m6a e;
    public dta f;
    public final TLRPC.Chat n;
    public final /* synthetic */ kua s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public eta(kua kuaVar, Context context) {
        this.s = kuaVar;
        this.c = context;
        m6a m6aVar = new m6a(true);
        this.e = m6aVar;
        m6aVar.a = new cta(this);
        this.n = kuaVar.p1.f();
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final TLObject E(int i) {
        m6a m6aVar = this.e;
        int size = m6aVar.g.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return (TLObject) m6aVar.g.get(i);
    }

    public final void F(String str, boolean z) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, false, true, false, bf2.T(this.n) ? this.n.id : 0L, false, 2, 0);
        f();
        byte b = 0;
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.s.V;
            if (i >= gtaVarArr.length) {
                break;
            }
            if (gtaVarArr[i].y == 7 && !TextUtils.isEmpty(str)) {
                this.s.V[i].r.e(true, z);
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        wr3 wr3Var = Utilities.g;
        dta dtaVar = new dta(this, str, b);
        this.f = dtaVar;
        wr3Var.c(dtaVar, 300L);
    }

    @Override // gi9
    public final int b() {
        return this.h;
    }

    @Override // gi9
    public final int d(int i) {
        return 22;
    }

    @Override // gi9
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            kua kuaVar = this.s;
            if (kuaVar.J0) {
                gta gtaVar = kuaVar.V[0];
                if (gtaVar.y == 7 && gtaVar.h.getAdapter() != this) {
                    kuaVar.D1(false);
                }
            }
        }
        super.f();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        TLRPC.User Z1;
        SpannableStringBuilder spannableStringBuilder;
        kua kuaVar = this.s;
        e eVar = kuaVar.h1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            Z1 = eVar.getMessagesController().Z1(Long.valueOf(fc7.F1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (!(E instanceof TLRPC.ChatParticipant)) {
            return;
        } else {
            Z1 = eVar.getMessagesController().Z1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        }
        moc.p(Z1);
        m6a m6aVar = this.e;
        m6aVar.g.size();
        String str = m6aVar.n;
        if (str != null) {
            String r = moc.r(Z1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int C1 = bm.C1(r, str);
            if (C1 != -1) {
                spannableStringBuilder.setSpan(new fs4(p0c.k6, kuaVar.r1), C1, str.length() + C1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = cj9Var.a;
        if (view instanceof xq6) {
            xq6 xq6Var = (xq6) view;
            xq6Var.setTag(Integer.valueOf(i));
            xq6Var.c(Z1, spannableStringBuilder, null, false);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        kua kuaVar = this.s;
        xq6 xq6Var = new xq6(9, 5, kuaVar.r1, this.c, true);
        r1c.h(p0c.X5, kuaVar.r1, xq6Var);
        xq6Var.setDelegate(new cta(this));
        return new lh9(xq6Var);
    }
}

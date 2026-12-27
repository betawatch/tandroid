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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nza extends on9 {
    public final Context c;
    public final pca e;
    public mza f;
    public final TLRPC.Chat n;
    public final /* synthetic */ t0b s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public nza(t0b t0bVar, Context context) {
        this.s = t0bVar;
        this.c = context;
        pca pcaVar = new pca(true);
        this.e = pcaVar;
        pcaVar.a = new lza(this);
        this.n = t0bVar.s1.e();
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof qw6) {
            ((qw6) view).a();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    public final TLObject E(int i) {
        pca pcaVar = this.e;
        int size = pcaVar.g.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return (TLObject) pcaVar.g.get(i);
    }

    public final void F(String str, boolean z) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, false, true, false, xg2.T(this.n) ? this.n.id : 0L, false, 2, 0);
        f();
        byte b = 0;
        int i = 0;
        while (true) {
            pza[] pzaVarArr = this.s.b0;
            if (i >= pzaVarArr.length) {
                break;
            }
            if (pzaVarArr[i].y == 7 && !TextUtils.isEmpty(str)) {
                this.s.b0[i].r.e(true, z);
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        iv3 iv3Var = Utilities.g;
        mza mzaVar = new mza(this, str, b);
        this.f = mzaVar;
        iv3Var.c(mzaVar, 300L);
    }

    @Override // un9
    public final int b() {
        return this.h;
    }

    @Override // un9
    public final int d(int i) {
        return 22;
    }

    @Override // un9
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            t0b t0bVar = this.s;
            if (t0bVar.M0) {
                pza pzaVar = t0bVar.b0[0];
                if (pzaVar.y == 7 && pzaVar.h.getAdapter() != this) {
                    t0bVar.D1(false);
                }
            }
        }
        super.f();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        TLRPC.User b2;
        SpannableStringBuilder spannableStringBuilder;
        t0b t0bVar = this.s;
        e eVar = t0bVar.k1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(hh7.F1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (!(E instanceof TLRPC.ChatParticipant)) {
            return;
        } else {
            b2 = eVar.getMessagesController().b2(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        }
        nee.p(b2);
        pca pcaVar = this.e;
        pcaVar.g.size();
        String str = pcaVar.n;
        if (str != null) {
            String r = nee.r(b2);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int C1 = an.C1(r, str);
            if (C1 != -1) {
                spannableStringBuilder.setSpan(new yw4(fqd.k6, t0bVar.u1), C1, str.length() + C1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = qo9Var.a;
        if (view instanceof qw6) {
            qw6 qw6Var = (qw6) view;
            qw6Var.setTag(Integer.valueOf(i));
            qw6Var.c(b2, spannableStringBuilder, null, false);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        t0b t0bVar = this.s;
        qw6 qw6Var = new qw6(9, 5, t0bVar.u1, this.c, true);
        hrd.h(fqd.X5, t0bVar.u1, qw6Var);
        qw6Var.setDelegate(new lza(this));
        return new zm9(qw6Var);
    }
}

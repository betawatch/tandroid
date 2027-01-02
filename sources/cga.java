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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cga extends z79 {
    public final Context c;
    public final jv9 e;
    public bga f;
    public final jlb n;
    public final /* synthetic */ yga s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public cga(yga ygaVar, Context context) {
        this.s = ygaVar;
        this.c = context;
        jv9 jv9Var = new jv9(true);
        this.e = jv9Var;
        jv9Var.a = new aga(this);
        this.n = ygaVar.s1.k();
    }

    @Override // d89
    public final void A(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof il6) {
            ((il6) view).a();
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    public final TLObject E(int i) {
        jv9 jv9Var = this.e;
        int size = jv9Var.g.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return (TLObject) jv9Var.g.get(i);
    }

    public final void F(String str, boolean z) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, false, true, false, lc2.T(this.n) ? this.n.id : 0L, false, 2, 0);
        f();
        byte b = 0;
        int i = 0;
        while (true) {
            ega[] egaVarArr = this.s.b0;
            if (i >= egaVarArr.length) {
                break;
            }
            if (egaVarArr[i].y == 7 && !TextUtils.isEmpty(str)) {
                this.s.b0[i].r.e(true, z);
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        kp3 kp3Var = Utilities.g;
        bga bgaVar = new bga(this, str, b);
        this.f = bgaVar;
        kp3Var.c(bgaVar, 300L);
    }

    @Override // d89
    public final int b() {
        return this.h;
    }

    @Override // d89
    public final int d(int i) {
        return 22;
    }

    @Override // d89
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            yga ygaVar = this.s;
            if (ygaVar.M0) {
                ega egaVar = ygaVar.b0[0];
                if (egaVar.y == 7 && egaVar.h.getAdapter() != this) {
                    ygaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        w8d b2;
        SpannableStringBuilder spannableStringBuilder;
        yga ygaVar = this.s;
        e eVar = ygaVar.k1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            b2 = eVar.getMessagesController().b2(Long.valueOf(n57.G1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (!(E instanceof qnb)) {
            return;
        } else {
            b2 = eVar.getMessagesController().b2(Long.valueOf(((qnb) E).user_id));
        }
        hif.p(b2);
        jv9 jv9Var = this.e;
        jv9Var.g.size();
        String str = jv9Var.n;
        if (str != null) {
            String r = hif.r(b2);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int C1 = pm.C1(r, str);
            if (C1 != -1) {
                spannableStringBuilder.setSpan(new to4(eve.k6, ygaVar.u1), C1, str.length() + C1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = z89Var.a;
        if (view instanceof il6) {
            il6 il6Var = (il6) view;
            il6Var.setTag(Integer.valueOf(i));
            il6Var.c(b2, spannableStringBuilder, null, false);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        yga ygaVar = this.s;
        il6 il6Var = new il6(9, 5, ygaVar.u1, this.c, true);
        fwe.h(eve.X5, ygaVar.u1, il6Var);
        il6Var.setDelegate(new aga(this));
        return new k79(il6Var);
    }
}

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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jra extends dg9 {
    public final Context c;
    public final q4a e;
    public ira f;
    public final TLRPC.Chat n;
    public final /* synthetic */ rsa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public jra(rsa rsaVar, Context context) {
        this.s = rsaVar;
        this.c = context;
        q4a q4aVar = new q4a(true);
        this.e = q4aVar;
        q4aVar.a = new hra(this);
        this.n = rsaVar.G1.f();
    }

    @Override // jg9
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof fq6) {
            ((fq6) view).a();
        }
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    public final TLObject E(int i) {
        q4a q4aVar = this.e;
        int size = q4aVar.g.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return (TLObject) q4aVar.g.get(i);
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
            lra[] lraVarArr = this.s.n0;
            if (i >= lraVarArr.length) {
                break;
            }
            if (lraVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        tr3 tr3Var = Utilities.g;
        ira iraVar = new ira(this, str, b);
        this.f = iraVar;
        tr3Var.c(iraVar, 300L);
    }

    @Override // jg9
    public final int b() {
        return this.h;
    }

    @Override // jg9
    public final int d(int i) {
        return 22;
    }

    @Override // jg9
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            rsa rsaVar = this.s;
            if (rsaVar.Y0) {
                lra lraVar = rsaVar.n0[0];
                if (lraVar.F == 7 && lraVar.h.getAdapter() != this) {
                    rsaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        rsa rsaVar = this.s;
        e eVar = rsaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(bb7.C1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (!(E instanceof TLRPC.ChatParticipant)) {
            return;
        } else {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        }
        tlc.p(X1);
        q4a q4aVar = this.e;
        q4aVar.g.size();
        String str = q4aVar.n;
        if (str != null) {
            String r = tlc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int B1 = bm.B1(r, str);
            if (B1 != -1) {
                spannableStringBuilder.setSpan(new fs4(eyb.k6, rsaVar.I1), B1, str.length() + B1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = fh9Var.a;
        if (view instanceof fq6) {
            fq6 fq6Var = (fq6) view;
            fq6Var.setTag(Integer.valueOf(i));
            fq6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        rsa rsaVar = this.s;
        fq6 fq6Var = new fq6(this.c, 9, 5, true, rsaVar.I1);
        gzb.h(eyb.X5, rsaVar.I1, fq6Var);
        fq6Var.setDelegate(new hra(this));
        return new of9(fq6Var);
    }
}

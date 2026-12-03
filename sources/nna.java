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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nna extends lc9 {
    public final Context c;
    public final c1a e;
    public mna f;
    public final TLRPC.Chat n;
    public final /* synthetic */ uoa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public nna(uoa uoaVar, Context context) {
        this.s = uoaVar;
        this.c = context;
        c1a c1aVar = new c1a(true);
        this.e = c1aVar;
        c1aVar.a = new lna(this);
        this.n = uoaVar.G1.f();
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final TLObject E(int i) {
        c1a c1aVar = this.e;
        int size = c1aVar.g.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return (TLObject) c1aVar.g.get(i);
    }

    public final void F(String str, boolean z) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, false, true, false, oe2.T(this.n) ? this.n.id : 0L, false, 2, 0);
        f();
        byte b = 0;
        int i = 0;
        while (true) {
            pna[] pnaVarArr = this.s.n0;
            if (i >= pnaVarArr.length) {
                break;
            }
            if (pnaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        vq3 vq3Var = Utilities.g;
        mna mnaVar = new mna(this, str, b);
        this.f = mnaVar;
        vq3Var.c(mnaVar, 300L);
    }

    @Override // sc9
    public final int b() {
        return this.h;
    }

    @Override // sc9
    public final int d(int i) {
        return 22;
    }

    @Override // sc9
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            uoa uoaVar = this.s;
            if (uoaVar.Y0) {
                pna pnaVar = uoaVar.n0[0];
                if (pnaVar.F == 7 && pnaVar.h.getAdapter() != this) {
                    uoaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        uoa uoaVar = this.s;
        e eVar = uoaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(u87.C1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (!(E instanceof TLRPC.ChatParticipant)) {
            return;
        } else {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        }
        mhc.p(X1);
        c1a c1aVar = this.e;
        c1aVar.g.size();
        String str = c1aVar.n;
        if (str != null) {
            String r = mhc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int A1 = pl.A1(r, str);
            if (A1 != -1) {
                spannableStringBuilder.setSpan(new br4(wtb.q6, uoaVar.I1), A1, str.length() + A1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = pd9Var.a;
        if (view instanceof mn6) {
            mn6 mn6Var = (mn6) view;
            mn6Var.setTag(Integer.valueOf(i));
            mn6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        uoa uoaVar = this.s;
        mn6 mn6Var = new mn6(this.c, 9, 5, true, uoaVar.I1);
        uub.h(wtb.d6, uoaVar.I1, mn6Var);
        mn6Var.setDelegate(new lna(this));
        return new wb9(mn6Var);
    }
}

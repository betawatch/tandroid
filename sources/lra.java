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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lra extends fg9 {
    public final Context c;
    public final s4a e;
    public kra f;
    public final TLRPC.Chat n;
    public final /* synthetic */ tsa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public lra(tsa tsaVar, Context context) {
        this.s = tsaVar;
        this.c = context;
        s4a s4aVar = new s4a(true);
        this.e = s4aVar;
        s4aVar.a = new jra(this);
        this.n = tsaVar.G1.f();
    }

    @Override // lg9
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof hq6) {
            ((hq6) view).a();
        }
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    public final TLObject E(int i) {
        s4a s4aVar = this.e;
        int size = s4aVar.g.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return (TLObject) s4aVar.g.get(i);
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
            nra[] nraVarArr = this.s.n0;
            if (i >= nraVarArr.length) {
                break;
            }
            if (nraVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        tr3 tr3Var = Utilities.g;
        kra kraVar = new kra(this, str, b);
        this.f = kraVar;
        tr3Var.c(kraVar, 300L);
    }

    @Override // lg9
    public final int b() {
        return this.h;
    }

    @Override // lg9
    public final int d(int i) {
        return 22;
    }

    @Override // lg9
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            tsa tsaVar = this.s;
            if (tsaVar.Y0) {
                nra nraVar = tsaVar.n0[0];
                if (nraVar.F == 7 && nraVar.h.getAdapter() != this) {
                    tsaVar.E1(false);
                }
            }
        }
        super.f();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        tsa tsaVar = this.s;
        e eVar = tsaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(db7.C1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (!(E instanceof TLRPC.ChatParticipant)) {
            return;
        } else {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        }
        wlc.p(X1);
        s4a s4aVar = this.e;
        s4aVar.g.size();
        String str = s4aVar.n;
        if (str != null) {
            String r = wlc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int B1 = bm.B1(r, str);
            if (B1 != -1) {
                spannableStringBuilder.setSpan(new fs4(gyb.k6, tsaVar.I1), B1, str.length() + B1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = hh9Var.a;
        if (view instanceof hq6) {
            hq6 hq6Var = (hq6) view;
            hq6Var.setTag(Integer.valueOf(i));
            hq6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        tsa tsaVar = this.s;
        hq6 hq6Var = new hq6(this.c, 9, 5, true, tsaVar.I1);
        izb.h(gyb.X5, tsaVar.I1, hq6Var);
        hq6Var.setDelegate(new jra(this));
        return new qf9(hq6Var);
    }
}

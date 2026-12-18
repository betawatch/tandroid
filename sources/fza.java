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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fza extends an9 {
    public final Context c;
    public final ica e;
    public dza f;
    public final TLRPC.Chat n;
    public final /* synthetic */ m0b s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public fza(m0b m0bVar, Context context) {
        this.s = m0bVar;
        this.c = context;
        ica icaVar = new ica(true);
        this.e = icaVar;
        icaVar.a = new cza(this);
        this.n = m0bVar.q1.e();
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final TLObject E(int i) {
        ica icaVar = this.e;
        int size = icaVar.g.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return (TLObject) icaVar.g.get(i);
    }

    public final void F(String str, boolean z) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, false, true, false, dg2.T(this.n) ? this.n.id : 0L, false, 2, 0);
        f();
        byte b = 0;
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.s.b0;
            if (i >= hzaVarArr.length) {
                break;
            }
            if (hzaVarArr[i].y == 7 && !TextUtils.isEmpty(str)) {
                this.s.b0[i].r.e(true, z);
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        iu3 iu3Var = Utilities.g;
        dza dzaVar = new dza(this, str, b);
        this.f = dzaVar;
        iu3Var.c(dzaVar, 300L);
    }

    @Override // gn9
    public final int b() {
        return this.h;
    }

    @Override // gn9
    public final int d(int i) {
        return 22;
    }

    @Override // gn9
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            m0b m0bVar = this.s;
            if (m0bVar.M0) {
                hza hzaVar = m0bVar.b0[0];
                if (hzaVar.y == 7 && hzaVar.h.getAdapter() != this) {
                    m0bVar.C1(false);
                }
            }
        }
        super.f();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        m0b m0bVar = this.s;
        e eVar = m0bVar.i1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(ug7.C1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (!(E instanceof TLRPC.ChatParticipant)) {
            return;
        } else {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        }
        muc.p(X1);
        ica icaVar = this.e;
        icaVar.g.size();
        String str = icaVar.n;
        if (str != null) {
            String r = muc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int B1 = cm.B1(r, str);
            if (B1 != -1) {
                spannableStringBuilder.setSpan(new bw4(j6c.k6, m0bVar.s1), B1, str.length() + B1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = co9Var.a;
        if (view instanceof ov6) {
            ov6 ov6Var = (ov6) view;
            ov6Var.setTag(Integer.valueOf(i));
            ov6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        m0b m0bVar = this.s;
        ov6 ov6Var = new ov6(this.c, 9, 5, true, m0bVar.s1);
        m7c.h(j6c.X5, m0bVar.s1, ov6Var);
        ov6Var.setDelegate(new cza(this));
        return new lm9(ov6Var);
    }
}

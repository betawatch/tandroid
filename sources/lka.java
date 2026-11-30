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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lka extends k99 {
    public final Context c;
    public final cy9 e;
    public kka f;
    public final TLRPC.Chat n;
    public final /* synthetic */ sla s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public lka(sla slaVar, Context context) {
        this.s = slaVar;
        this.c = context;
        cy9 cy9Var = new cy9(true);
        this.e = cy9Var;
        cy9Var.a = new jka(this);
        this.n = slaVar.G1.e();
    }

    @Override // r99
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    public final TLObject E(int i) {
        cy9 cy9Var = this.e;
        int size = cy9Var.g.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return (TLObject) cy9Var.g.get(i);
    }

    public final void F(String str, boolean z) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, false, true, false, fd2.T(this.n) ? this.n.id : 0L, false, 2, 0);
        f();
        byte b = 0;
        int i = 0;
        while (true) {
            nka[] nkaVarArr = this.s.n0;
            if (i >= nkaVarArr.length) {
                break;
            }
            if (nkaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        dp3 dp3Var = Utilities.g;
        kka kkaVar = new kka(this, str, b);
        this.f = kkaVar;
        dp3Var.d(kkaVar, 300L);
    }

    @Override // r99
    public final int b() {
        return this.h;
    }

    @Override // r99
    public final int d(int i) {
        return 22;
    }

    @Override // r99
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            sla slaVar = this.s;
            if (slaVar.Y0) {
                nka nkaVar = slaVar.n0[0];
                if (nkaVar.F == 7 && nkaVar.h.getAdapter() != this) {
                    slaVar.z1(false);
                }
            }
        }
        super.f();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        sla slaVar = this.s;
        e eVar = slaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(y57.B1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (!(E instanceof TLRPC.ChatParticipant)) {
            return;
        } else {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        }
        cec.p(X1);
        cy9 cy9Var = this.e;
        cy9Var.g.size();
        String str = cy9Var.n;
        if (str != null) {
            String r = cec.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int z1 = gl.z1(r, str);
            if (z1 != -1) {
                spannableStringBuilder.setSpan(new fp4(pqb.q6, slaVar.I1), z1, str.length() + z1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = na9Var.a;
        if (view instanceof qk6) {
            qk6 qk6Var = (qk6) view;
            qk6Var.setTag(Integer.valueOf(i));
            qk6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        sla slaVar = this.s;
        qk6 qk6Var = new qk6(this.c, 9, 5, true, slaVar.I1);
        nrb.h(pqb.d6, slaVar.I1, qk6Var);
        qk6Var.setDelegate(new jka(this));
        return new v89(qk6Var);
    }
}

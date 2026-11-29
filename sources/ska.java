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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ska extends t99 {
    public final Context c;
    public final ky9 e;
    public rka f;
    public final TLRPC.Chat n;
    public final /* synthetic */ zla s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public ska(zla zlaVar, Context context) {
        this.s = zlaVar;
        this.c = context;
        ky9 ky9Var = new ky9(true);
        this.e = ky9Var;
        ky9Var.a = new qka(this);
        this.n = zlaVar.G1.e();
    }

    @Override // aa9
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    public final TLObject E(int i) {
        ky9 ky9Var = this.e;
        int size = ky9Var.g.size();
        if (i < 0 || i >= size) {
            return null;
        }
        return (TLObject) ky9Var.g.get(i);
    }

    public final void F(String str, boolean z) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, false, true, false, de2.T(this.n) ? this.n.id : 0L, false, 2, 0);
        f();
        byte b = 0;
        int i = 0;
        while (true) {
            uka[] ukaVarArr = this.s.n0;
            if (i >= ukaVarArr.length) {
                break;
            }
            if (ukaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        aq3 aq3Var = Utilities.g;
        rka rkaVar = new rka(this, str, b);
        this.f = rkaVar;
        aq3Var.d(rkaVar, 300L);
    }

    @Override // aa9
    public final int b() {
        return this.h;
    }

    @Override // aa9
    public final int d(int i) {
        return 22;
    }

    @Override // aa9
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            zla zlaVar = this.s;
            if (zlaVar.Y0) {
                uka ukaVar = zlaVar.n0[0];
                if (ukaVar.F == 7 && ukaVar.h.getAdapter() != this) {
                    zlaVar.z1(false);
                }
            }
        }
        super.f();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        TLRPC.User Y1;
        SpannableStringBuilder spannableStringBuilder;
        zla zlaVar = this.s;
        e eVar = zlaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            Y1 = eVar.getMessagesController().Y1(Long.valueOf(s67.B1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (!(E instanceof TLRPC.ChatParticipant)) {
            return;
        } else {
            Y1 = eVar.getMessagesController().Y1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        }
        nec.p(Y1);
        ky9 ky9Var = this.e;
        ky9Var.g.size();
        String str = ky9Var.n;
        if (str != null) {
            String r = nec.r(Y1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int y1 = hm.y1(r, str);
            if (y1 != -1) {
                spannableStringBuilder.setSpan(new kp4(brb.q6, zlaVar.I1), y1, str.length() + y1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ll6 ll6Var = (ll6) view;
            ll6Var.setTag(Integer.valueOf(i));
            ll6Var.c(Y1, spannableStringBuilder, null, false);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        zla zlaVar = this.s;
        ll6 ll6Var = new ll6(this.c, 9, 5, true, zlaVar.I1);
        asb.h(brb.d6, zlaVar.I1, ll6Var);
        ll6Var.setDelegate(new qka(this));
        return new e99(ll6Var);
    }
}

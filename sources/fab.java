// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fab extends k11 {
    public yq3 R1;

    public fab(Context context) {
        super(context, (e) null, true, false, (h8c) null);
        E();
        this.x1 = true;
        this.w1 = true;
        P0();
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, 0);
        this.m1.l(new lk7(this, (byte) 28));
        this.m1.setOnItemClickListener(new ng9(this, (byte) 12));
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        yq3 yq3Var = new yq3(uo9Var, getContext(), this.a, 0, true, this.K0);
        this.R1 = yq3Var;
        yq3Var.r = false;
        return yq3Var;
    }

    @Override // k11
    public final CharSequence F0() {
        return xo6.M0(2131745380, null);
    }
}

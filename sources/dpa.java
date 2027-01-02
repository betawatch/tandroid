// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dpa extends nz0 {
    public vk3 R1;

    public dpa(Context context) {
        super(context, (e) null, true, false, (ave) null);
        D();
        this.x1 = true;
        this.w1 = true;
        P0();
        a89 a89Var = this.m1;
        int i = this.v0;
        a89Var.setPadding(i, 0, i, 0);
        this.m1.l(new uha(this, (byte) 2));
        this.m1.setOnItemClickListener(new k09(this, (byte) 12));
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        vk3 vk3Var = new vk3(a89Var, getContext(), this.a, 0, true, this.K0);
        this.R1 = vk3Var;
        vk3Var.r = false;
        return vk3Var;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131745350, null);
    }
}

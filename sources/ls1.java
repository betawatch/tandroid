// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ls1 extends zf7 {
    public final /* synthetic */ qx1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(qx1 qx1Var, Context context, int i, hh7 hh7Var) {
        super(context);
        this.f = qx1Var;
        this.a = null;
        if (!hh7Var.s4()) {
            hh7Var.b5();
        }
        ht4 ht4Var = new ht4(context, null);
        this.c = ht4Var;
        ht4Var.e(fqd.A8, fqd.c6, -1);
        ht4Var.setViewType(13);
        ht4Var.setIsSingleCell(false);
        addView(ht4Var, hyg.c(-1.0f, -2));
        nj6 nj6Var = new nj6(context, null);
        this.b = nj6Var;
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setGravity(19);
        hrd.X(nj6Var, fqd.y8, null);
        hrd.G(nj6Var, fqd.Rc, null);
        nj6Var.setEllipsize(TextUtils.TruncateAt.END);
        nj6Var.setSingleLine();
        nj6Var.setLines(1);
        nj6Var.setMaxLines(1);
        addView(nj6Var, hyg.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        lxc lxcVar = new lxc();
        lxcVar.channel = wp7.w1(i).j1(-hh7.E0(hh7Var.k));
        lxcVar.id = hh7Var.i1();
        nj6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(lxcVar, new f52(this, i, (byte) 3));
        setBackground(fqd.W(fqd.v0(null, fqd.C5, false), 6, 0));
        setEnabled(false);
    }
}

// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ms1 extends ng7 {
    public final /* synthetic */ rx1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms1(rx1 rx1Var, Context context, int i, vh7 vh7Var) {
        super(context);
        this.f = rx1Var;
        this.a = null;
        if (!vh7Var.s4()) {
            vh7Var.b5();
        }
        it4 it4Var = new it4(context, null);
        this.c = it4Var;
        it4Var.e(ord.A8, ord.c6, -1);
        it4Var.setViewType(13);
        it4Var.setIsSingleCell(false);
        addView(it4Var, tzg.c(-1.0f, -2));
        pj6 pj6Var = new pj6(context, null);
        this.b = pj6Var;
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setGravity(19);
        qsd.X(pj6Var, ord.y8, null);
        qsd.G(pj6Var, ord.Rc, null);
        pj6Var.setEllipsize(TextUtils.TruncateAt.END);
        pj6Var.setSingleLine();
        pj6Var.setLines(1);
        pj6Var.setMaxLines(1);
        addView(pj6Var, tzg.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        tyc tycVar = new tyc();
        tycVar.channel = kq7.w1(i).j1(-vh7.E0(vh7Var.k));
        tycVar.id = vh7Var.i1();
        pj6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tycVar, new g52(this, i, (byte) 3));
        setBackground(ord.W(ord.v0(null, ord.C5, false), 6, 0));
        setEnabled(false);
    }
}

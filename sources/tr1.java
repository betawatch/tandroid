// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tr1 extends jf7 {
    public final /* synthetic */ zw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr1(zw1 zw1Var, Context context, int i, ug7 ug7Var) {
        super(context);
        this.f = zw1Var;
        this.a = null;
        if (!ug7Var.l4()) {
            ug7Var.U4();
        }
        js4 js4Var = new js4(context, null);
        this.c = js4Var;
        js4Var.e(j6c.A8, j6c.c6, -1);
        js4Var.setViewType(13);
        js4Var.setIsSingleCell(false);
        addView(js4Var, zdf.c(-1.0f, -2));
        mi6 mi6Var = new mi6(context, null);
        this.b = mi6Var;
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setGravity(19);
        m7c.X(mi6Var, j6c.y8, null);
        m7c.G(mi6Var, j6c.Rc, null);
        mi6Var.setEllipsize(TextUtils.TruncateAt.END);
        mi6Var.setSingleLine();
        mi6Var.setLines(1);
        mi6Var.setMaxLines(1);
        addView(mi6Var, zdf.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = ep7.s1(i).h1(-ug7.B0(ug7Var.k));
        tL_channels_getMessageAuthor.id = ug7Var.f1();
        mi6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new q42(this, i, (byte) 3));
        setBackground(j6c.V(j6c.v0(null, j6c.C5, false), 6, 0));
        setEnabled(false);
    }
}

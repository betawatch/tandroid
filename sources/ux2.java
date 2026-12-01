// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ux2 extends LinearLayout {
    public final ne0 a;
    public final era b;
    public final atb c;
    public TLRPC.StickerSetCovered d;

    public ux2(Context context, atb atbVar) {
        super(context);
        this.c = atbVar;
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        era eraVar = new era(context);
        this.b = eraVar;
        eraVar.setTextSize(16);
        eraVar.setTextColor(-1);
        setOrientation(0);
        addView(ne0Var, vxe.t(24, 24, 17, 17, 0, 17, 0));
        addView(eraVar, vxe.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hz2 extends LinearLayout {
    public final mf0 a;
    public final yva b;
    public final cyb c;
    public TLRPC.StickerSetCovered d;

    public hz2(Context context, cyb cybVar) {
        super(context);
        this.c = cybVar;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        yva yvaVar = new yva(context);
        this.b = yvaVar;
        yvaVar.setTextSize(16);
        yvaVar.setTextColor(-1);
        setOrientation(0);
        addView(mf0Var, l3f.t(24, 24, 17, 17, 0, 17, 0));
        addView(yvaVar, l3f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

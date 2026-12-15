// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hz2 extends LinearLayout {
    public final mf0 a;
    public final sva b;
    public final rxb c;
    public TLRPC.StickerSetCovered d;

    public hz2(Context context, rxb rxbVar) {
        super(context);
        this.c = rxbVar;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        sva svaVar = new sva(context);
        this.b = svaVar;
        svaVar.setTextSize(16);
        svaVar.setTextColor(-1);
        setOrientation(0);
        addView(mf0Var, x2f.t(24, 24, 17, 17, 0, 17, 0));
        addView(svaVar, x2f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

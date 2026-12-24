// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ez2 extends LinearLayout {
    public final mf0 a;
    public final xxa b;
    public final k0c c;
    public TLRPC.StickerSetCovered d;

    public ez2(Context context, k0c k0cVar) {
        super(context);
        this.c = k0cVar;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        xxa xxaVar = new xxa(context);
        this.b = xxaVar;
        xxaVar.setTextSize(16);
        xxaVar.setTextColor(-1);
        setOrientation(0);
        addView(mf0Var, o6f.t(24, 24, 17, 17, 0, 17, 0));
        addView(xxaVar, o6f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uy2 extends LinearLayout {
    public final lf0 a;
    public final kua b;
    public final ewb c;
    public TLRPC.StickerSetCovered d;

    public uy2(Context context, ewb ewbVar) {
        super(context);
        this.c = ewbVar;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        kua kuaVar = new kua(context);
        this.b = kuaVar;
        kuaVar.setTextSize(16);
        kuaVar.setTextColor(-1);
        setOrientation(0);
        addView(lf0Var, b1f.t(24, 24, 17, 17, 0, 17, 0));
        addView(kuaVar, b1f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bx2 extends LinearLayout {
    public final de0 a;
    public final xpa b;
    public final trb c;
    public TLRPC.StickerSetCovered d;

    public bx2(Context context, trb trbVar) {
        super(context);
        this.c = trbVar;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        xpa xpaVar = new xpa(context);
        this.b = xpaVar;
        xpaVar.setTextSize(16);
        xpaVar.setTextColor(-1);
        setOrientation(0);
        addView(de0Var, rwe.t(24, 24, 17, 17, 0, 17, 0));
        addView(xpaVar, rwe.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

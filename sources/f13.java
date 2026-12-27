// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f13 extends LinearLayout {
    public final vg0 a;
    public final j4b b;
    public final bqd c;
    public TLRPC.StickerSetCovered d;

    public f13(Context context, bqd bqdVar) {
        super(context);
        this.c = bqdVar;
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        j4b j4bVar = new j4b(context);
        this.b = j4bVar;
        j4bVar.setTextSize(16);
        j4bVar.setTextColor(-1);
        setOrientation(0);
        addView(vg0Var, hyg.t(24, 24, 17, 17, 0, 17, 0));
        addView(j4bVar, hyg.t(-2, -2, 17, 0, 0, 12, 0));
    }
}

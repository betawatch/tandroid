// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gu3 extends gg0 {
    public final gta s;
    public TLObject w;

    public gu3(Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.c.setVisibility(8);
        gta gtaVar = this.e;
        int i = lvb.B6;
        jwb.W(gtaVar, i, hvbVar);
        gta gtaVar2 = new gta(context);
        this.s = gtaVar2;
        gtaVar2.setTextSize(16);
        jwb.W(gtaVar2, i, hvbVar);
        gtaVar2.setGravity(ag6.a0 ? 3 : 5);
        addView(gtaVar2);
        boolean z = ag6.a0;
        gtaVar2.setLayoutParams(j0f.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // gg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

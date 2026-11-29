// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lt3 extends ig0 {
    public final yoa s;
    public TLObject w;

    public lt3(Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.c.setVisibility(8);
        yoa yoaVar = this.e;
        int i = brb.B6;
        asb.W(yoaVar, i, wqbVar);
        yoa yoaVar2 = new yoa(context);
        this.s = yoaVar2;
        yoaVar2.setTextSize(16);
        asb.W(yoaVar2, i, wqbVar);
        yoaVar2.setGravity(nd6.a0 ? 3 : 5);
        addView(yoaVar2);
        boolean z = nd6.a0;
        yoaVar2.setLayoutParams(dve.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // ig0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ev3 extends qg0 {
    public final xxa s;
    public TLObject w;

    public ev3(Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.c.setVisibility(8);
        xxa xxaVar = this.e;
        int i = p0c.v6;
        r1c.W(xxaVar, i, k0cVar);
        xxa xxaVar2 = new xxa(context);
        this.s = xxaVar2;
        xxaVar2.setTextSize(16);
        r1c.W(xxaVar2, i, k0cVar);
        xxaVar2.setGravity(wi6.a0 ? 3 : 5);
        addView(xxaVar2);
        boolean z = wi6.a0;
        xxaVar2.setLayoutParams(o6f.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // qg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

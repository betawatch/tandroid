// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rv3 extends gh0 {
    public final hua s;
    public TLObject w;

    public rv3(Context context, wie wieVar) {
        super(context, wieVar);
        this.c.setVisibility(8);
        hua huaVar = this.e;
        int i = aje.v6;
        cke.W(huaVar, i, wieVar);
        hua huaVar2 = new hua(context);
        this.s = huaVar2;
        huaVar2.setTextSize(16);
        cke.W(huaVar2, i, wieVar);
        huaVar2.setGravity(ki6.a0 ? 3 : 5);
        addView(huaVar2);
        boolean z = ki6.a0;
        huaVar2.setLayoutParams(nqh.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // gh0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class av3 extends qg0 {
    public final sva s;
    public TLObject w;

    public av3(Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.c.setVisibility(8);
        sva svaVar = this.e;
        int i = vxb.v6;
        xyb.W(svaVar, i, rxbVar);
        sva svaVar2 = new sva(context);
        this.s = svaVar2;
        svaVar2.setTextSize(16);
        xyb.W(svaVar2, i, rxbVar);
        svaVar2.setGravity(fi6.a0 ? 3 : 5);
        addView(svaVar2);
        boolean z = fi6.a0;
        svaVar2.setLayoutParams(x2f.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // qg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

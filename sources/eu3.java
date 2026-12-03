// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class eu3 extends fg0 {
    public final tra s;
    public TLObject w;

    public eu3(Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.c.setVisibility(8);
        tra traVar = this.e;
        int i = wtb.B6;
        uub.W(traVar, i, rtbVar);
        tra traVar2 = new tra(context);
        this.s = traVar2;
        traVar2.setTextSize(16);
        uub.W(traVar2, i, rtbVar);
        traVar2.setGravity(of6.a0 ? 3 : 5);
        addView(traVar2);
        boolean z = of6.a0;
        traVar2.setLayoutParams(sye.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // fg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dv3 extends qg0 {
    public final yva s;
    public TLObject w;

    public dv3(Context context, cyb cybVar) {
        super(context, cybVar);
        this.c.setVisibility(8);
        yva yvaVar = this.e;
        int i = gyb.v6;
        izb.W(yvaVar, i, cybVar);
        yva yvaVar2 = new yva(context);
        this.s = yvaVar2;
        yvaVar2.setTextSize(16);
        izb.W(yvaVar2, i, cybVar);
        yvaVar2.setGravity(ki6.a0 ? 3 : 5);
        addView(yvaVar2);
        boolean z = ki6.a0;
        yvaVar2.setLayoutParams(l3f.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // qg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

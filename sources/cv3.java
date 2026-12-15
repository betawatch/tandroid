// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cv3 extends qg0 {
    public final vva s;
    public TLObject w;

    public cv3(Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.c.setVisibility(8);
        vva vvaVar = this.e;
        int i = cyb.v6;
        ezb.W(vvaVar, i, yxbVar);
        vva vvaVar2 = new vva(context);
        this.s = vvaVar2;
        vvaVar2.setTextSize(16);
        ezb.W(vvaVar2, i, yxbVar);
        vvaVar2.setGravity(hi6.a0 ? 3 : 5);
        addView(vvaVar2);
        boolean z = hi6.a0;
        vvaVar2.setLayoutParams(h3f.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // qg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

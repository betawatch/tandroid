// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kt3 extends sf0 {
    public final era s;
    public TLObject w;

    public kt3(Context context, atb atbVar) {
        super(context, atbVar);
        this.c.setVisibility(8);
        era eraVar = this.e;
        int i = etb.B6;
        cub.W(eraVar, i, atbVar);
        era eraVar2 = new era(context);
        this.s = eraVar2;
        eraVar2.setTextSize(16);
        cub.W(eraVar2, i, atbVar);
        eraVar2.setGravity(ue6.a0 ? 3 : 5);
        addView(eraVar2);
        boolean z = ue6.a0;
        eraVar2.setLayoutParams(vxe.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // sf0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

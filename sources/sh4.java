// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sh4 extends xi5 {
    public final ek r;

    public sh4(Context context, wue wueVar) {
        super(context);
        ek ekVar = new ek(context, true, true, true, (byte) 1);
        this.r = ekVar;
        ekVar.setGravity(rf6.a0 ? 3 : 5);
        bwe.U(ekVar, ave.F6, wueVar);
        ekVar.setTextSize(pm.O(15.0f));
        addView(ekVar, g2i.d(-1, 18.0f, (rf6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        u8i.b(ekVar, 0.04f, 1.2f);
    }
}

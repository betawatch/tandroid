// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cu3 extends ah0 {
    public final kpa s;
    public TLObject w;

    public cu3(Context context, wue wueVar) {
        super(context, wueVar);
        this.c.setVisibility(8);
        kpa kpaVar = this.e;
        int i = ave.v6;
        bwe.W(kpaVar, i, wueVar);
        kpa kpaVar2 = new kpa(context);
        this.s = kpaVar2;
        kpaVar2.setTextSize(16);
        bwe.W(kpaVar2, i, wueVar);
        kpaVar2.setGravity(rf6.a0 ? 3 : 5);
        addView(kpaVar2);
        boolean z = rf6.a0;
        kpaVar2.setLayoutParams(g2i.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // ah0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sv3 extends gh0 {
    public final bwa s;
    public TLObject w;

    public sv3(Context context, ule uleVar) {
        super(context, uleVar);
        this.c.setVisibility(8);
        bwa bwaVar = this.e;
        int i = yle.v6;
        ane.W(bwaVar, i, uleVar);
        bwa bwaVar2 = new bwa(context);
        this.s = bwaVar2;
        bwaVar2.setTextSize(16);
        ane.W(bwaVar2, i, uleVar);
        bwaVar2.setGravity(fj6.a0 ? 3 : 5);
        addView(bwaVar2);
        boolean z = fj6.a0;
        bwaVar2.setLayoutParams(euh.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // gh0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

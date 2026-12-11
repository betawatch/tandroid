// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mu3 extends qg0 {
    public final kua s;
    public TLObject w;

    public mu3(Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.c.setVisibility(8);
        kua kuaVar = this.e;
        int i = jwb.B6;
        hxb.W(kuaVar, i, ewbVar);
        kua kuaVar2 = new kua(context);
        this.s = kuaVar2;
        kuaVar2.setTextSize(16);
        hxb.W(kuaVar2, i, ewbVar);
        kuaVar2.setGravity(jh6.a0 ? 3 : 5);
        addView(kuaVar2);
        boolean z = jh6.a0;
        kuaVar2.setLayoutParams(b1f.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // qg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

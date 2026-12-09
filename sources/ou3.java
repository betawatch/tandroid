// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ou3 extends qg0 {
    public final qua s;
    public TLObject w;

    public ou3(Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.c.setVisibility(8);
        qua quaVar = this.e;
        int i = nwb.B6;
        lxb.W(quaVar, i, iwbVar);
        qua quaVar2 = new qua(context);
        this.s = quaVar2;
        quaVar2.setTextSize(16);
        lxb.W(quaVar2, i, iwbVar);
        quaVar2.setGravity(kh6.a0 ? 3 : 5);
        addView(quaVar2);
        boolean z = kh6.a0;
        quaVar2.setLayoutParams(k1f.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // qg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

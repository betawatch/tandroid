// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ku3 extends lg0 {
    public final tta s;
    public TLObject w;

    public ku3(Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.c.setVisibility(8);
        tta ttaVar = this.e;
        int i = svb.B6;
        qwb.W(ttaVar, i, nvbVar);
        tta ttaVar2 = new tta(context);
        this.s = ttaVar2;
        ttaVar2.setTextSize(16);
        qwb.W(ttaVar2, i, nvbVar);
        ttaVar2.setGravity(fg6.a0 ? 3 : 5);
        addView(ttaVar2);
        boolean z = fg6.a0;
        ttaVar2.setLayoutParams(n0f.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // lg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

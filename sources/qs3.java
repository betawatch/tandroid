// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qs3 extends if0 {
    public final xpa s;
    public TLObject w;

    public qs3(Context context, trb trbVar) {
        super(context, trbVar);
        this.c.setVisibility(8);
        xpa xpaVar = this.e;
        int i = xrb.B6;
        vsb.W(xpaVar, i, trbVar);
        xpa xpaVar2 = new xpa(context);
        this.s = xpaVar2;
        xpaVar2.setTextSize(16);
        vsb.W(xpaVar2, i, trbVar);
        xpaVar2.setGravity(xd6.a0 ? 3 : 5);
        addView(xpaVar2);
        boolean z = xd6.a0;
        xpaVar2.setLayoutParams(rwe.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // if0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

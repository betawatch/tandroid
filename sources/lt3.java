// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lt3 extends sf0 {
    public final dra s;
    public TLObject w;

    public lt3(Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.c.setVisibility(8);
        dra draVar = this.e;
        int i = ctb.B6;
        aub.W(draVar, i, ysbVar);
        dra draVar2 = new dra(context);
        this.s = draVar2;
        draVar2.setTextSize(16);
        aub.W(draVar2, i, ysbVar);
        draVar2.setGravity(ve6.a0 ? 3 : 5);
        addView(draVar2);
        boolean z = ve6.a0;
        draVar2.setLayoutParams(uxe.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // sf0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

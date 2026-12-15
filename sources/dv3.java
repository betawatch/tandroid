// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dv3 extends qg0 {
    public final wva s;
    public TLObject w;

    public dv3(Context context, ayb aybVar) {
        super(context, aybVar);
        this.c.setVisibility(8);
        wva wvaVar = this.e;
        int i = eyb.v6;
        gzb.W(wvaVar, i, aybVar);
        wva wvaVar2 = new wva(context);
        this.s = wvaVar2;
        wvaVar2.setTextSize(16);
        gzb.W(wvaVar2, i, aybVar);
        wvaVar2.setGravity(ii6.a0 ? 3 : 5);
        addView(wvaVar2);
        boolean z = ii6.a0;
        wvaVar2.setLayoutParams(j3f.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // qg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

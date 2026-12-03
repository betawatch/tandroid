// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fu3 extends gg0 {
    public final ura s;
    public TLObject w;

    public fu3(Context context, stb stbVar) {
        super(context, stbVar);
        this.c.setVisibility(8);
        ura uraVar = this.e;
        int i = wtb.B6;
        uub.W(uraVar, i, stbVar);
        ura uraVar2 = new ura(context);
        this.s = uraVar2;
        uraVar2.setTextSize(16);
        uub.W(uraVar2, i, stbVar);
        uraVar2.setGravity(qf6.a0 ? 3 : 5);
        addView(uraVar2);
        boolean z = qf6.a0;
        uraVar2.setLayoutParams(sye.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // gg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

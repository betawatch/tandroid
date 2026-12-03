// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class eu3 extends fg0 {
    public final ura s;
    public TLObject w;

    public eu3(Context context, stb stbVar) {
        super(context, stbVar);
        this.c.setVisibility(8);
        ura uraVar = this.e;
        int i = xtb.B6;
        vub.W(uraVar, i, stbVar);
        ura uraVar2 = new ura(context);
        this.s = uraVar2;
        uraVar2.setTextSize(16);
        vub.W(uraVar2, i, stbVar);
        uraVar2.setGravity(pf6.a0 ? 3 : 5);
        addView(uraVar2);
        boolean z = pf6.a0;
        uraVar2.setLayoutParams(tye.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // fg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qx3 extends bh0 {
    public final t3b s;
    public TLObject w;

    public qx3(Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.c.setVisibility(8);
        t3b t3bVar = this.e;
        int i = j6c.v6;
        m7c.W(t3bVar, i, f6cVar);
        t3b t3bVar2 = new t3b(context);
        this.s = t3bVar2;
        t3bVar2.setTextSize(16);
        m7c.W(t3bVar2, i, f6cVar);
        t3bVar2.setGravity(on6.a0 ? 3 : 5);
        addView(t3bVar2);
        boolean z = on6.a0;
        t3bVar2.setLayoutParams(zdf.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // bh0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

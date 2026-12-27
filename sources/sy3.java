// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sy3 extends zh0 {
    public final i5b s;
    public TLObject w;

    public sy3(Context context, krd krdVar) {
        super(context, krdVar);
        this.c.setVisibility(8);
        i5b i5bVar = this.e;
        int i = ord.v6;
        qsd.W(i5bVar, i, krdVar);
        i5b i5bVar2 = new i5b(context);
        this.s = i5bVar2;
        i5bVar2.setTextSize(16);
        qsd.W(i5bVar2, i, krdVar);
        i5bVar2.setGravity(qo6.a0 ? 3 : 5);
        addView(i5bVar2);
        boolean z = qo6.a0;
        i5bVar2.setLayoutParams(tzg.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // zh0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ry3 extends zh0 {
    public final j4b s;
    public TLObject w;

    public ry3(Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.c.setVisibility(8);
        j4b j4bVar = this.e;
        int i = fqd.v6;
        hrd.W(j4bVar, i, bqdVar);
        j4b j4bVar2 = new j4b(context);
        this.s = j4bVar2;
        j4bVar2.setTextSize(16);
        hrd.W(j4bVar2, i, bqdVar);
        j4bVar2.setGravity(oo6.a0 ? 3 : 5);
        addView(j4bVar2);
        boolean z = oo6.a0;
        j4bVar2.setLayoutParams(hyg.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // zh0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

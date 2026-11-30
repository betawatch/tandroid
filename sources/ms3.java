// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ms3 extends if0 {
    public final qoa s;
    public TLObject w;

    public ms3(Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.c.setVisibility(8);
        qoa qoaVar = this.e;
        int i = pqb.B6;
        nrb.W(qoaVar, i, kqbVar);
        qoa qoaVar2 = new qoa(context);
        this.s = qoaVar2;
        qoaVar2.setTextSize(16);
        nrb.W(qoaVar2, i, kqbVar);
        qoaVar2.setGravity(sc6.a0 ? 3 : 5);
        addView(qoaVar2);
        boolean z = sc6.a0;
        qoaVar2.setLayoutParams(que.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // if0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

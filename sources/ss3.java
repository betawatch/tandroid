// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ss3 extends zg0 {
    public final nka s;
    public TLObject w;

    public ss3(Context context, ave aveVar) {
        super(context, aveVar);
        this.c.setVisibility(8);
        nka nkaVar = this.e;
        int i = eve.v6;
        fwe.W(nkaVar, i, aveVar);
        nka nkaVar2 = new nka(context);
        this.s = nkaVar2;
        nkaVar2.setTextSize(16);
        fwe.W(nkaVar2, i, aveVar);
        nkaVar2.setGravity(md6.a0 ? 3 : 5);
        addView(nkaVar2);
        boolean z = md6.a0;
        nkaVar2.setLayoutParams(f2i.d(-1, -2.0f, (z ? 3 : 5) | 16, z ? 20.0f : 0.0f, 0.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    @Override // zg0
    public final boolean b() {
        return true;
    }

    public Object getGifCode() {
        return this.w;
    }
}

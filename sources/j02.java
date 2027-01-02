// default package

import android.content.Context;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j02 extends oy1 {
    public final /* synthetic */ f12 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j02(f12 f12Var, ave aveVar, Context context) {
        super(R.drawable.send_plane_24, aveVar, context, false);
        this.C0 = f12Var;
    }

    @Override // oy1
    public final boolean b() {
        return false;
    }

    @Override // oy1
    public final boolean e() {
        return !this.C0.g2;
    }

    @Override // oy1
    public final int getFillColor() {
        return eve.u0(eve.M5, this.C0.a);
    }
}

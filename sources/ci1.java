// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ci1 extends q5a {
    public final /* synthetic */ ai1 i2;
    public final /* synthetic */ h5a[] j2;
    public final /* synthetic */ ti1 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci1(ti1 ti1Var, ti1 ti1Var2, Activity activity, Integer num, int i, wue wueVar, int i2, int i3, ai1 ai1Var, h5a[] h5aVarArr) {
        super(ti1Var2, activity, true, num, i, true, wueVar, i2, i3);
        this.k2 = ti1Var;
        this.i2 = ai1Var;
        this.j2 = h5aVarArr;
    }

    @Override // q5a
    public final long getDialogId() {
        return this.k2.a;
    }

    @Override // q5a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // q5a
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        this.i2.a(Long.valueOf(l == null ? 0L : l.longValue()), num, nxcVar);
        h5a h5aVar = this.j2[0];
        if (h5aVar != null) {
            this.k2.U = null;
            h5aVar.dismiss();
        }
    }
}

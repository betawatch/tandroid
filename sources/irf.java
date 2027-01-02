// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class irf extends rrf {
    public final /* synthetic */ srf y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public irf(srf srfVar, Context context, boolean z, int i, ave aveVar) {
        super(i, aveVar, context, z);
        this.y0 = srfVar;
    }

    @Override // rrf
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.y0.z(f <= 0.5f ? i : i2, i < i2);
    }
}

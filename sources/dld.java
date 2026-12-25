// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class dld implements RequestTimeDelegate {
    public final /* synthetic */ fld a;
    public final /* synthetic */ eld b;

    public /* synthetic */ dld(fld fldVar, eld eldVar) {
        this.a = fldVar;
        this.b = eldVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        cn.g3(new wxa((Object) this.a, (Object) this.b, j, (byte) 20));
    }
}

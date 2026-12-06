// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd implements td, qm0 {
    public final /* synthetic */ wd a;

    public /* synthetic */ fd(wd wdVar) {
        this.a = wdVar;
    }

    @Override // qm0
    public final int l(nvb nvbVar, boolean z) {
        wd wdVar = this.a;
        return qo2.k(svb.r1(wdVar.C0, wdVar.S0), qo2.o(-16777216, (int) (wdVar.O0 * 255.0f)));
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        wd wdVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = wdVar2.K;
        if (onCancelListener != null) {
            onCancelListener.onCancel(wdVar2);
        }
        wdVar2.dismiss();
    }
}

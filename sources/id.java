// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class id implements mn0, wd {
    public final /* synthetic */ ee a;

    public /* synthetic */ id(ee eeVar) {
        this.a = eeVar;
    }

    @Override // mn0
    public final int o(f6c f6cVar, boolean z) {
        ee eeVar = this.a;
        de deVar = eeVar.j1;
        return lq2.k(j6c.p1(eeVar.E0, eeVar.V0), lq2.o(-16777216, (int) ((deVar != null ? deVar.h() : eeVar.R0) * 255.0f)));
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        ee eeVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = eeVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(eeVar2);
        }
        eeVar2.dismiss();
    }
}

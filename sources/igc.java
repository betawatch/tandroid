// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class igc extends qgc {
    public final /* synthetic */ eyb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public igc(Context context, String str, String str2, CharSequence charSequence, eyb eybVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = eybVar;
    }

    @Override // qgc, ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        eyb eybVar = this.P1;
        if (eybVar != null) {
            eybVar.run();
        }
    }
}

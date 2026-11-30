// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h7c extends p7c {
    public final /* synthetic */ qbb T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7c(Context context, String str, String str2, CharSequence charSequence, qbb qbbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.T1 = qbbVar;
    }

    @Override // p7c, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        qbb qbbVar = this.T1;
        if (qbbVar != null) {
            qbbVar.run();
        }
    }
}

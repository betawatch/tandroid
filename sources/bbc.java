// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bbc extends jbc {
    public final /* synthetic */ rcb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bbc(Context context, String str, String str2, CharSequence charSequence, rcb rcbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = rcbVar;
    }

    @Override // jbc, qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        rcb rcbVar = this.P1;
        if (rcbVar != null) {
            rcbVar.run();
        }
    }
}

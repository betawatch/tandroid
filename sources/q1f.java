// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q1f extends h2f {
    public final /* synthetic */ vib f2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1f(Context context, String str, String str2, CharSequence charSequence, vib vibVar) {
        super(context, str, str2, charSequence, null, null, 0, false, null);
        this.f2 = vibVar;
    }

    @Override // h2f, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        vib vibVar = this.f2;
        if (vibVar != null) {
            vibVar.run();
        }
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g9c implements View.OnClickListener {
    public final /* synthetic */ z9c a;

    public g9c(z9c z9cVar) {
        this.a = z9cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        z9c z9cVar = this.a;
        if (z9cVar.N) {
            dk.g0(z9cVar, -z9cVar.a, null, z9cVar.f(), null, false, z9cVar.K, new mg1(this, (byte) 7), z9cVar.getResourceProvider());
            return;
        }
        z9cVar.getMessagesController().k(z9cVar.a, z9cVar.getUserConfig().f(), null, z9cVar, false, new ms4(z9cVar, (byte) 3), new b9c(z9cVar));
        rv7.e().k(rv7.N4, new Object[0]);
        z9cVar.T0(false);
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i9c implements View.OnClickListener {
    public final /* synthetic */ bac a;

    public i9c(bac bacVar) {
        this.a = bacVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        bac bacVar = this.a;
        if (bacVar.N) {
            dk.g0(bacVar, -bacVar.a, null, bacVar.f(), null, false, bacVar.K, new mg1(this, (byte) 7), bacVar.getResourceProvider());
            return;
        }
        bacVar.getMessagesController().k(bacVar.a, bacVar.getUserConfig().f(), null, bacVar, false, new ns4(bacVar, (byte) 3), new d9c(bacVar));
        sv7.e().k(sv7.N4, new Object[0]);
        bacVar.T0(false);
    }
}

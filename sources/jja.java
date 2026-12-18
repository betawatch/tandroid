// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jja implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nja b;

    public /* synthetic */ jja(nja njaVar, byte b) {
        this.a = b;
        this.b = njaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nja njaVar = this.b;
        switch (b) {
            case 0:
                njaVar.Y1.clear();
                njaVar.S1.d.b(true);
                njaVar.d1(true, false);
                break;
            default:
                njaVar.Y0(false);
                break;
        }
    }
}

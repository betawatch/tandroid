// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class faa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;

    public /* synthetic */ faa(jaa jaaVar, byte b) {
        this.a = b;
        this.b = jaaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.V1.clear();
                jaaVar.P1.d.b(true);
                jaaVar.d1(true, false);
                break;
            default:
                jaaVar.Y0(false);
                break;
        }
    }
}

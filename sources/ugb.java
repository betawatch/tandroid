// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ugb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zgb b;

    public /* synthetic */ ugb(zgb zgbVar, byte b) {
        this.a = b;
        this.b = zgbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zgb zgbVar = this.b;
        switch (b) {
            case 0:
                zgbVar.U0();
                break;
            default:
                zgbVar.X0();
                break;
        }
    }
}

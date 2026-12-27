// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yka b;

    public /* synthetic */ uka(yka ykaVar, byte b) {
        this.a = b;
        this.b = ykaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yka ykaVar = this.b;
        switch (b) {
            case 0:
                ykaVar.Y1.clear();
                ykaVar.S1.d.b(true);
                ykaVar.e1(true, false);
                break;
            default:
                ykaVar.Z0(false);
                break;
        }
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cla implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gla b;

    public /* synthetic */ cla(gla glaVar, byte b) {
        this.a = b;
        this.b = glaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gla glaVar = this.b;
        switch (b) {
            case 0:
                glaVar.Y1.clear();
                glaVar.S1.d.b(true);
                glaVar.e1(true, false);
                break;
            default:
                glaVar.Z0(false);
                break;
        }
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lsb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsb b;

    public /* synthetic */ lsb(qsb qsbVar, byte b) {
        this.a = b;
        this.b = qsbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qsb qsbVar = this.b;
        switch (b) {
            case 0:
                qsbVar.V0();
                break;
            default:
                qsbVar.Y0();
                break;
        }
    }
}

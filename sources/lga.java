// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lga implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pga b;

    public /* synthetic */ lga(pga pgaVar, byte b) {
        this.a = b;
        this.b = pgaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pga pgaVar = this.b;
        switch (b) {
            case 0:
                if (pgaVar.d0 == null) {
                    pgaVar.dismiss();
                    break;
                }
                break;
            default:
                pgaVar.dismiss();
                break;
        }
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d2a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i2a b;

    public /* synthetic */ d2a(i2a i2aVar, byte b) {
        this.a = b;
        this.b = i2aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        i2a i2aVar = this.b;
        switch (b) {
            case 0:
                if (i2aVar.d0 == null) {
                    i2aVar.dismiss();
                    break;
                }
                break;
            default:
                i2aVar.dismiss();
                break;
        }
    }
}

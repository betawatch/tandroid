// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class lbb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qbb b;

    public /* synthetic */ lbb(qbb qbbVar, byte b) {
        this.a = b;
        this.b = qbbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qbb qbbVar = this.b;
        switch (b) {
            case 0:
                qbbVar.V0();
                break;
            default:
                qbbVar.Y0();
                break;
        }
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l6a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q6a b;

    public /* synthetic */ l6a(q6a q6aVar, byte b) {
        this.a = b;
        this.b = q6aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        q6a q6aVar = this.b;
        switch (b) {
            case 0:
                q6aVar.Y1.clear();
                q6aVar.S1.d.b(true);
                q6aVar.e1(true, false);
                break;
            default:
                q6aVar.Z0(false);
                break;
        }
    }
}

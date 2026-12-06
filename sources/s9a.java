// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class s9a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9a b;

    public /* synthetic */ s9a(w9a w9aVar, byte b) {
        this.a = b;
        this.b = w9aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                w9aVar.V1.clear();
                w9aVar.P1.d.b(true);
                w9aVar.d1(true, false);
                break;
            default:
                w9aVar.Y0(false);
                break;
        }
    }
}

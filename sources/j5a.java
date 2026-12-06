// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class j5a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n5a b;

    public /* synthetic */ j5a(n5a n5aVar, byte b) {
        this.a = b;
        this.b = n5aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        n5a n5aVar = this.b;
        switch (b) {
            case 0:
                if (n5aVar.Z == null) {
                    n5aVar.dismiss();
                    break;
                }
                break;
            default:
                n5aVar.dismiss();
                break;
        }
    }
}

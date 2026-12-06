// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np4 b;

    public /* synthetic */ dp4(np4 np4Var, byte b) {
        this.a = b;
        this.b = np4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        np4 np4Var = this.b;
        switch (b) {
            case 0:
                np4Var.f();
                break;
            case 1:
                np4Var.f();
                break;
            default:
                np4Var.f();
                break;
        }
    }
}

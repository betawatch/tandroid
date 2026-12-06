// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class egb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jgb b;

    public /* synthetic */ egb(jgb jgbVar, byte b) {
        this.a = b;
        this.b = jgbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                jgbVar.U0();
                break;
            default:
                jgbVar.X0();
                break;
        }
    }
}

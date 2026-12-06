// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o0b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;

    public /* synthetic */ o0b(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.Y1();
                break;
            case 1:
                m2bVar.onBackPressed();
                break;
            case 2:
                m2bVar.O1(false);
                break;
            case 3:
                m2bVar.a2();
                break;
            case 4:
                m2bVar.onBackPressed();
                break;
            default:
                m2bVar.S1();
                break;
        }
    }
}

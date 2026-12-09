// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;

    public /* synthetic */ j1b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.Y1();
                break;
            case 1:
                h3bVar.Y1();
                break;
            case 2:
                h3bVar.onBackPressed();
                break;
            case 3:
                h3bVar.O1(false);
                break;
            case 4:
                h3bVar.a2();
                break;
            case 5:
                h3bVar.onBackPressed();
                break;
            default:
                h3bVar.S1();
                break;
        }
    }
}

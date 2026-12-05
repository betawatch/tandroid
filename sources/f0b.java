// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f0b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;

    public /* synthetic */ f0b(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.Y1();
                break;
            case 1:
                d2bVar.onBackPressed();
                break;
            case 2:
                d2bVar.O1(false);
                break;
            case 3:
                d2bVar.a2();
                break;
            case 4:
                d2bVar.onBackPressed();
                break;
            default:
                d2bVar.S1();
                break;
        }
    }
}

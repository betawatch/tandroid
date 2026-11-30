// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;

    public /* synthetic */ uwa(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.e2();
                break;
            case 1:
                syaVar.onBackPressed();
                break;
            case 2:
                syaVar.U1(false);
                break;
            case 3:
                syaVar.g2();
                break;
            case 4:
                syaVar.onBackPressed();
                break;
            default:
                syaVar.Y1();
                break;
        }
    }
}

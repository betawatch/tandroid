// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;

    public /* synthetic */ rya(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.Y1();
                break;
            case 1:
                p0bVar.onBackPressed();
                break;
            case 2:
                p0bVar.O1(false);
                break;
            case 3:
                p0bVar.a2();
                break;
            case 4:
                p0bVar.onBackPressed();
                break;
            default:
                p0bVar.S1();
                break;
        }
    }
}

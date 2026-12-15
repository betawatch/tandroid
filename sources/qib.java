// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qib implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vib b;

    public /* synthetic */ qib(vib vibVar, byte b) {
        this.a = b;
        this.b = vibVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vib vibVar = this.b;
        switch (b) {
            case 0:
                vibVar.U0();
                break;
            default:
                vibVar.X0();
                break;
        }
    }
}

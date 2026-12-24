// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a9a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9a b;

    public /* synthetic */ a9a(e9a e9aVar, byte b) {
        this.a = b;
        this.b = e9aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e9a e9aVar = this.b;
        switch (b) {
            case 0:
                if (e9aVar.Z == null) {
                    e9aVar.dismiss();
                    break;
                }
                break;
            default:
                e9aVar.dismiss();
                break;
        }
    }
}

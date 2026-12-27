// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tja implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yja b;

    public /* synthetic */ tja(yja yjaVar, byte b) {
        this.a = b;
        this.b = yjaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yja yjaVar = this.b;
        switch (b) {
            case 0:
                yjaVar.Y1.clear();
                yjaVar.S1.d.b(true);
                yjaVar.e1(true, false);
                break;
            default:
                yjaVar.Z0(false);
                break;
        }
    }
}

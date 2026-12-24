// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qkb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vkb b;

    public /* synthetic */ qkb(vkb vkbVar, byte b) {
        this.a = b;
        this.b = vkbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vkb vkbVar = this.b;
        switch (b) {
            case 0:
                vkbVar.V0();
                break;
            default:
                vkbVar.Y0();
                break;
        }
    }
}

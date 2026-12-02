// default package

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d29 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ d29(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((i29) eVar).c0();
                break;
            default:
                ((xzc) eVar).k0(true);
                break;
        }
    }
}

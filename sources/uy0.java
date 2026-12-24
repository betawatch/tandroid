// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class uy0 extends sz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public l61 Q1;

    public uy0(Context context, k0c k0cVar) {
        super(context, (e) null, false, false, k0cVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // sz0
    public final CharSequence F0() {
        return null;
    }

    @Override // ry0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.k1.setTitle(charSequence);
    }
}

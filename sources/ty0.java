// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class ty0 extends rz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public g61 Q1;

    public ty0(Context context, nvb nvbVar) {
        super(context, null, false, false, nvbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        return new ry0(this, (byte) 0);
    }

    @Override // rz0
    public final CharSequence E0() {
        return null;
    }

    @Override // qy0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.k1.setTitle(charSequence);
    }
}

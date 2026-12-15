// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rd4 extends TextView implements oxb {
    public final boolean a;
    public final /* synthetic */ sd4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd4(sd4 sd4Var, Context context, boolean z) {
        super(context);
        this.b = sd4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(bm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        setMinWidth(bm.M(72.0f));
        h9f.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // oxb
    public final void updateColors() {
        float f;
        rxb rxbVar = this.b.a;
        boolean z = this.a;
        int u0 = vxb.u0(z ? vxb.xi : vxb.h6, rxbVar);
        int u02 = vxb.u0(z ? vxb.Bi : vxb.h6, rxbVar);
        setTextColor(isEnabled() ? u02 : vxb.p1(0.6f, u02));
        setBackground(vxb.Y(bm.M(15.0f), z ? u0 : vxb.p1(0.1f, u0)));
        int M = bm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int p1 = vxb.p1(f, u0);
        setForeground(vxb.g0(M, M, M, M, 0, p1, p1));
        invalidate();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

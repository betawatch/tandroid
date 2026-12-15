// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class td4 extends TextView implements vxb {
    public final boolean a;
    public final /* synthetic */ ud4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td4(ud4 ud4Var, Context context, boolean z) {
        super(context);
        this.b = ud4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(bm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        setMinWidth(bm.M(72.0f));
        r9f.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // vxb
    public final void updateColors() {
        float f;
        yxb yxbVar = this.b.a;
        boolean z = this.a;
        int u0 = cyb.u0(z ? cyb.xi : cyb.h6, yxbVar);
        int u02 = cyb.u0(z ? cyb.Bi : cyb.h6, yxbVar);
        setTextColor(isEnabled() ? u02 : cyb.p1(0.6f, u02));
        setBackground(cyb.Y(bm.M(15.0f), z ? u0 : cyb.p1(0.1f, u0)));
        int M = bm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int p1 = cyb.p1(f, u0);
        setForeground(cyb.g0(M, M, M, M, 0, p1, p1));
        invalidate();
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

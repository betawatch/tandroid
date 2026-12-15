// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ud4 extends TextView implements zxb {
    public final boolean a;
    public final /* synthetic */ vd4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud4(vd4 vd4Var, Context context, boolean z) {
        super(context);
        this.b = vd4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(bm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        setMinWidth(bm.M(72.0f));
        v9f.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // zxb
    public final void updateColors() {
        float f;
        cyb cybVar = this.b.a;
        boolean z = this.a;
        int u0 = gyb.u0(z ? gyb.xi : gyb.h6, cybVar);
        int u02 = gyb.u0(z ? gyb.Bi : gyb.h6, cybVar);
        setTextColor(isEnabled() ? u02 : gyb.p1(0.6f, u02));
        setBackground(gyb.Y(bm.M(15.0f), z ? u0 : gyb.p1(0.1f, u0)));
        int M = bm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int p1 = gyb.p1(f, u0);
        setForeground(gyb.g0(M, M, M, M, 0, p1, p1));
        invalidate();
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

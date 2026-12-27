// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class di4 extends TextView implements ypd {
    public final boolean a;
    public final /* synthetic */ ei4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di4(ei4 ei4Var, Context context, boolean z) {
        super(context);
        this.b = ei4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(an.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        setMinWidth(an.M(72.0f));
        y4h.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // ypd
    public final void updateColors() {
        float f;
        bqd bqdVar = this.b.a;
        boolean z = this.a;
        int u0 = fqd.u0(z ? fqd.xi : fqd.h6, bqdVar);
        int u02 = fqd.u0(z ? fqd.Bi : fqd.h6, bqdVar);
        setTextColor(isEnabled() ? u02 : fqd.q1(0.6f, u02));
        setBackground(fqd.Z(an.M(15.0f), z ? u0 : fqd.q1(0.1f, u0)));
        int M = an.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q1 = fqd.q1(f, u0);
        setForeground(fqd.h0(M, M, M, M, 0, q1, q1));
        invalidate();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

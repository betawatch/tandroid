// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ei4 extends TextView implements hrd {
    public final boolean a;
    public final /* synthetic */ fi4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei4(fi4 fi4Var, Context context, boolean z) {
        super(context);
        this.b = fi4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(an.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        setMinWidth(an.M(72.0f));
        m6h.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // hrd
    public final void updateColors() {
        float f;
        krd krdVar = this.b.a;
        boolean z = this.a;
        int u0 = ord.u0(z ? ord.xi : ord.h6, krdVar);
        int u02 = ord.u0(z ? ord.Bi : ord.h6, krdVar);
        setTextColor(isEnabled() ? u02 : ord.q1(0.6f, u02));
        setBackground(ord.Z(an.M(15.0f), z ? u0 : ord.q1(0.1f, u0)));
        int M = an.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q1 = ord.q1(f, u0);
        setForeground(ord.h0(M, M, M, M, 0, q1, q1));
        invalidate();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}

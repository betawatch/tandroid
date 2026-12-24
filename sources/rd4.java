// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rd4 extends TextView implements h0c {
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
        bdf.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // h0c
    public final void updateColors() {
        float f;
        k0c k0cVar = this.b.a;
        boolean z = this.a;
        int u0 = p0c.u0(z ? p0c.xi : p0c.h6, k0cVar);
        int u02 = p0c.u0(z ? p0c.Bi : p0c.h6, k0cVar);
        setTextColor(isEnabled() ? u02 : p0c.p1(0.6f, u02));
        setBackground(p0c.Z(bm.M(15.0f), z ? u0 : p0c.p1(0.1f, u0)));
        int M = bm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int p1 = p0c.p1(f, u0);
        setForeground(p0c.h0(M, M, M, M, 0, p1, p1));
        invalidate();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}

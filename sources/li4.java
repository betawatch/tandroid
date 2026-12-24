// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class li4 extends TextView implements e8c {
    public final boolean a;
    public final /* synthetic */ mi4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li4(mi4 mi4Var, Context context, boolean z) {
        super(context);
        this.b = mi4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(cn.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        setMinWidth(cn.M(72.0f));
        anf.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // e8c
    public final void updateColors() {
        float f;
        h8c h8cVar = this.b.a;
        boolean z = this.a;
        int u0 = l8c.u0(z ? l8c.xi : l8c.h6, h8cVar);
        int u02 = l8c.u0(z ? l8c.Bi : l8c.h6, h8cVar);
        setTextColor(isEnabled() ? u02 : l8c.q1(0.6f, u02));
        setBackground(l8c.Z(cn.M(15.0f), z ? u0 : l8c.q1(0.1f, u0)));
        int M = cn.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q1 = l8c.q1(f, u0);
        setForeground(l8c.h0(M, M, M, M, 0, q1, q1));
        invalidate();
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}

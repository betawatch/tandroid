// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lc4 extends TextView implements tue {
    public final boolean a;
    public final /* synthetic */ mc4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc4(mc4 mc4Var, Context context, boolean z) {
        super(context);
        this.b = mc4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(pm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        setMinWidth(pm.M(72.0f));
        u8i.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // tue
    public final void updateColors() {
        float f;
        wue wueVar = this.b.a;
        boolean z = this.a;
        int u0 = ave.u0(z ? ave.xi : ave.h6, wueVar);
        int u02 = ave.u0(z ? ave.Bi : ave.h6, wueVar);
        setTextColor(isEnabled() ? u02 : ave.q1(0.6f, u02));
        setBackground(ave.Z(pm.M(15.0f), z ? u0 : ave.q1(0.1f, u0)));
        int M = pm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q1 = ave.q1(f, u0);
        setForeground(ave.h0(M, M, M, M, 0, q1, q1));
        invalidate();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}

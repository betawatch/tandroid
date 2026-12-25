// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ji4 extends TextView implements w6c {
    public final boolean a;
    public final /* synthetic */ ki4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji4(ki4 ki4Var, Context context, boolean z) {
        super(context);
        this.b = ki4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(cn.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        setMinWidth(cn.M(72.0f));
        slf.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // w6c
    public final void updateColors() {
        float f;
        z6c z6cVar = this.b.a;
        boolean z = this.a;
        int u0 = d7c.u0(z ? d7c.xi : d7c.h6, z6cVar);
        int u02 = d7c.u0(z ? d7c.Bi : d7c.h6, z6cVar);
        setTextColor(isEnabled() ? u02 : d7c.q1(0.6f, u02));
        setBackground(d7c.Z(cn.M(15.0f), z ? u0 : d7c.q1(0.1f, u0)));
        int M = cn.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q1 = d7c.q1(f, u0);
        setForeground(d7c.h0(M, M, M, M, 0, q1, q1));
        invalidate();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

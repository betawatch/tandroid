// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hh4 extends TextView implements c6c {
    public final boolean a;
    public final /* synthetic */ ih4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh4(ih4 ih4Var, Context context, boolean z) {
        super(context);
        this.b = ih4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(cm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        setMinWidth(cm.M(72.0f));
        nkf.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // c6c
    public final void updateColors() {
        float f;
        f6c f6cVar = this.b.a;
        boolean z = this.a;
        int u0 = j6c.u0(z ? j6c.xi : j6c.h6, f6cVar);
        int u02 = j6c.u0(z ? j6c.Bi : j6c.h6, f6cVar);
        setTextColor(isEnabled() ? u02 : j6c.p1(0.6f, u02));
        setBackground(j6c.Y(cm.M(15.0f), z ? u0 : j6c.p1(0.1f, u0)));
        int M = cm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int p1 = j6c.p1(f, u0);
        setForeground(j6c.g0(M, M, M, M, 0, p1, p1));
        invalidate();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

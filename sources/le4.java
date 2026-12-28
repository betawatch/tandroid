// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class le4 extends TextView implements tie {
    public final boolean a;
    public final /* synthetic */ me4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le4(me4 me4Var, Context context, boolean z) {
        super(context);
        this.b = me4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(nm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        setMinWidth(nm.M(72.0f));
        cxh.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // tie
    public final void updateColors() {
        float f;
        wie wieVar = this.b.a;
        boolean z = this.a;
        int u0 = aje.u0(z ? aje.xi : aje.h6, wieVar);
        int u02 = aje.u0(z ? aje.Bi : aje.h6, wieVar);
        setTextColor(isEnabled() ? u02 : aje.q1(0.6f, u02));
        setBackground(aje.Z(nm.M(15.0f), z ? u0 : aje.q1(0.1f, u0)));
        int M = nm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q1 = aje.q1(f, u0);
        setForeground(aje.h0(M, M, M, M, 0, q1, q1));
        invalidate();
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}

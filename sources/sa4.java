// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sa4 extends TextView implements xue {
    public final boolean a;
    public final /* synthetic */ ta4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa4(ta4 ta4Var, Context context, boolean z) {
        super(context);
        this.b = ta4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(pm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        setMinWidth(pm.M(72.0f));
        bai.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // xue
    public final void updateColors() {
        float f;
        ave aveVar = this.b.a;
        boolean z = this.a;
        int u0 = eve.u0(z ? eve.xi : eve.h6, aveVar);
        int u02 = eve.u0(z ? eve.Bi : eve.h6, aveVar);
        setTextColor(isEnabled() ? u02 : eve.q1(0.6f, u02));
        setBackground(eve.Z(pm.M(15.0f), z ? u0 : eve.q1(0.1f, u0)));
        int M = pm.M(15.0f);
        if (z) {
            f = 0.18f;
            u0 = u02;
        } else {
            f = 0.25f;
        }
        int q1 = eve.q1(f, u0);
        setForeground(eve.h0(M, M, M, M, 0, q1, q1));
        invalidate();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}

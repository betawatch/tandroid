// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dd4 extends TextView implements bwb {
    public final boolean a;
    public final /* synthetic */ ed4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd4(ed4 ed4Var, Context context, boolean z) {
        super(context);
        this.b = ed4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(am.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        setMinWidth(am.M(72.0f));
        n7f.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // bwb
    public final void updateColors() {
        float f;
        ewb ewbVar = this.b.a;
        boolean z = this.a;
        int w0 = jwb.w0(z ? jwb.Di : jwb.n6, ewbVar);
        int w02 = jwb.w0(z ? jwb.Hi : jwb.n6, ewbVar);
        setTextColor(isEnabled() ? w02 : jwb.r1(0.6f, w02));
        setBackground(jwb.b0(am.M(15.0f), z ? w0 : jwb.r1(0.1f, w0)));
        int M = am.M(15.0f);
        if (z) {
            f = 0.18f;
            w0 = w02;
        } else {
            f = 0.25f;
        }
        int r1 = jwb.r1(f, w0);
        setForeground(jwb.i0(M, M, M, M, 0, r1, r1));
        invalidate();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

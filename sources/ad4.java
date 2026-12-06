// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ad4 extends TextView implements kvb {
    public final boolean a;
    public final /* synthetic */ bd4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad4(bd4 bd4Var, Context context, boolean z) {
        super(context);
        this.b = bd4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(ul.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        setMinWidth(ul.M(72.0f));
        b7f.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // kvb
    public final void updateColors() {
        float f;
        nvb nvbVar = this.b.a;
        boolean z = this.a;
        int w0 = svb.w0(z ? svb.Di : svb.n6, nvbVar);
        int w02 = svb.w0(z ? svb.Hi : svb.n6, nvbVar);
        setTextColor(isEnabled() ? w02 : svb.r1(0.6f, w02));
        setBackground(svb.b0(ul.M(15.0f), z ? w0 : svb.r1(0.1f, w0)));
        int M = ul.M(15.0f);
        if (z) {
            f = 0.18f;
            w0 = w02;
        } else {
            f = 0.25f;
        }
        int r1 = svb.r1(f, w0);
        setForeground(svb.i0(M, M, M, M, 0, r1, r1));
        invalidate();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}

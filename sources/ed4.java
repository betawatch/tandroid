// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ed4 extends TextView implements fwb {
    public final boolean a;
    public final /* synthetic */ fd4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed4(fd4 fd4Var, Context context, boolean z) {
        super(context);
        this.b = fd4Var;
        this.a = z;
        setTextSize(14.0f);
        setTypeface(bm.o());
        setIncludeFontPadding(false);
        setGravity(17);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        setMinWidth(bm.M(72.0f));
        w7f.b(this, 0.04f, 1.2f);
        updateColors();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateColors();
    }

    @Override // fwb
    public final void updateColors() {
        float f;
        iwb iwbVar = this.b.a;
        boolean z = this.a;
        int w0 = nwb.w0(z ? nwb.Di : nwb.n6, iwbVar);
        int w02 = nwb.w0(z ? nwb.Hi : nwb.n6, iwbVar);
        setTextColor(isEnabled() ? w02 : nwb.r1(0.6f, w02));
        setBackground(nwb.b0(bm.M(15.0f), z ? w0 : nwb.r1(0.1f, w0)));
        int M = bm.M(15.0f);
        if (z) {
            f = 0.18f;
            w0 = w02;
        } else {
            f = 0.25f;
        }
        int r1 = nwb.r1(f, w0);
        setForeground(nwb.i0(M, M, M, M, 0, r1, r1));
        invalidate();
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

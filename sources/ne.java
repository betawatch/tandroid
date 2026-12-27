// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ne extends dpd {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ne(Context context, byte b) {
        super(context);
        this.d = b;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setEnabled(boolean z) {
        switch (this.d) {
            case 0:
                super.setEnabled(z);
                setAlpha(z ? 1.0f : 0.5f);
                break;
            case 1:
                super.setEnabled(z);
                setAlpha(z ? 1.0f : 0.5f);
                break;
            case 2:
                super.setEnabled(z);
                setAlpha(z ? 1.0f : 0.5f);
                break;
            default:
                super.setEnabled(z);
                setAlpha(z ? 1.0f : 0.5f);
                break;
        }
    }

    @Override // dpd, android.widget.TextView
    public final void setTextColor(int i) {
        switch (this.d) {
            case 0:
                super.setTextColor(i);
                setBackground(fqd.H0(an.M(20.0f), i));
                break;
            case 1:
                super.setTextColor(i);
                setBackground(fqd.H0(an.M(20.0f), i));
                break;
            case 2:
                super.setTextColor(i);
                setBackground(fqd.H0(an.M(20.0f), i));
                break;
            default:
                super.setTextColor(i);
                setBackgroundDrawable(fqd.H0(an.M(20.0f), i));
                break;
        }
    }
}

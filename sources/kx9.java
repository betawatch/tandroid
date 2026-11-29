// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px9 b;

    public /* synthetic */ kx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                px9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                px9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}

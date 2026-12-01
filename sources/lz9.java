// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz9 b;

    public /* synthetic */ lz9(qz9 qz9Var, byte b) {
        this.a = b;
        this.b = qz9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qz9 qz9Var = this.b;
        switch (b) {
            case 0:
                qz9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                qz9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}

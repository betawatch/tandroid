// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz9 b;

    public /* synthetic */ mz9(rz9 rz9Var, byte b) {
        this.a = b;
        this.b = rz9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rz9 rz9Var = this.b;
        switch (b) {
            case 0:
                rz9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                rz9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}

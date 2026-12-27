// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oca implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tca b;

    public /* synthetic */ oca(tca tcaVar, byte b) {
        this.a = b;
        this.b = tcaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tca tcaVar = this.b;
        switch (b) {
            case 0:
                tcaVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                tcaVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}

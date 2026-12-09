// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p2a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2a b;

    public /* synthetic */ p2a(u2a u2aVar, byte b) {
        this.a = b;
        this.b = u2aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        u2a u2aVar = this.b;
        switch (b) {
            case 0:
                u2aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                u2aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}

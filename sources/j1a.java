// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o1a b;

    public /* synthetic */ j1a(o1a o1aVar, byte b) {
        this.a = b;
        this.b = o1aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                o1aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                o1aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}

// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g0a b;

    public /* synthetic */ b0a(g0a g0aVar, byte b) {
        this.a = b;
        this.b = g0aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g0a g0aVar = this.b;
        switch (b) {
            case 0:
                g0aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                g0aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}

// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iba implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nba b;

    public /* synthetic */ iba(nba nbaVar, byte b) {
        this.a = b;
        this.b = nbaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nba nbaVar = this.b;
        switch (b) {
            case 0:
                nbaVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                nbaVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}

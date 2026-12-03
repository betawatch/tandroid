// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c0a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h0a b;

    public /* synthetic */ c0a(h0a h0aVar, byte b) {
        this.a = b;
        this.b = h0aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                h0aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                h0aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}

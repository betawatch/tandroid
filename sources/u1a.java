// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class u1a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z1a b;

    public /* synthetic */ u1a(z1a z1aVar, byte b) {
        this.a = b;
        this.b = z1aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z1a z1aVar = this.b;
        switch (b) {
            case 0:
                z1aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                z1aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}

// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ule c;

    public /* synthetic */ k00(Context context, ule uleVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = uleVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new b9b(this.b, this.c).show();
                break;
            case 1:
                new b9b(this.b, this.c).show();
                break;
            case 2:
                new b9b(this.b, this.c).show();
                break;
            default:
                new b9b(this.b, this.c).show();
                break;
        }
    }
}

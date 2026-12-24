// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ h8c c;

    public /* synthetic */ b10(Context context, h8c h8cVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = h8cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new tib(this.b, this.c).show();
                break;
            case 1:
                new tib(this.b, this.c).show();
                break;
            case 2:
                new tib(this.b, this.c).show();
                break;
            default:
                new tib(this.b, this.c).show();
                break;
        }
    }
}

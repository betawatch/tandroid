// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ f6c c;

    public /* synthetic */ b00(Context context, f6c f6cVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = f6cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new vgb(this.b, this.c).show();
                break;
            case 1:
                new vgb(this.b, this.c).show();
                break;
            case 2:
                new vgb(this.b, this.c).show();
                break;
            default:
                new vgb(this.b, this.c).show();
                break;
        }
    }
}

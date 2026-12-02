// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ stb c;

    public /* synthetic */ jz(Context context, stb stbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = stbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new w4b(this.b, this.c).show();
                break;
            case 1:
                new w4b(this.b, this.c).show();
                break;
            case 2:
                new w4b(this.b, this.c).show();
                break;
            default:
                new w4b(this.b, this.c).show();
                break;
        }
    }
}

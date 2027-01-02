// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ave c;

    public /* synthetic */ f00(Context context, ave aveVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = aveVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new exa(this.b, this.c).show();
                break;
            case 1:
                new exa(this.b, this.c).show();
                break;
            case 2:
                new exa(this.b, this.c).show();
                break;
            default:
                new exa(this.b, this.c).show();
                break;
        }
    }
}

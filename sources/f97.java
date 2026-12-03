// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p97 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ f97(p97 p97Var, Context context, byte b) {
        this.a = b;
        this.b = p97Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        p97 p97Var = this.b;
        switch (b) {
            case 0:
                p97Var.d0.a(false);
                ol.d3(new f97(p97Var, context, (byte) 1));
                break;
            default:
                if (ol.D1(context)) {
                    new dq8(43, p97Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}

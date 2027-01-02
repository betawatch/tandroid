// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class or4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ kjd c;

    public /* synthetic */ or4(Activity activity, kjd kjdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = kjdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                i4h.u(this.b, this.c.url);
                break;
            default:
                i4h.u(this.b, this.c.url);
                break;
        }
    }
}

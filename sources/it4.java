// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class it4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ gjd c;

    public /* synthetic */ it4(Activity activity, gjd gjdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = gjdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                j4h.u(this.b, this.c.url);
                break;
            default:
                j4h.u(this.b, this.c.url);
                break;
        }
    }
}

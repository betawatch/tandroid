// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hm b;

    public /* synthetic */ mq1(hm hmVar, byte b) {
        this.a = b;
        this.b = hmVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        hm hmVar = this.b;
        switch (b) {
            case 0:
                hmVar.a();
                break;
            case 1:
                hmVar.a();
                break;
            default:
                hmVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        hm hmVar = this.b;
        switch (b) {
            case 0:
                hmVar.b();
                break;
            case 1:
                hmVar.b();
                break;
            default:
                hmVar.b();
                break;
        }
    }
}

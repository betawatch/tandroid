// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rm4 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewTreeObserver.OnPreDrawListener d;
    public final /* synthetic */ ViewGroup e;

    public /* synthetic */ rm4(ViewGroup viewGroup, View view, FrameLayout frameLayout, ViewTreeObserver.OnPreDrawListener onPreDrawListener, byte b) {
        this.a = b;
        this.e = viewGroup;
        this.c = view;
        this.b = frameLayout;
        this.d = onPreDrawListener;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        byte b = this.a;
        View view = this.c;
        ViewGroup viewGroup = this.e;
        switch (b) {
            case 0:
                ((zm4) viewGroup).y = null;
                cb1 cb1Var = (cb1) view;
                cb1Var.animate().cancel();
                cb1Var.animate().alpha(0.0f).setDuration(150L).setListener(new xi2(this, (byte) 29));
                break;
            default:
                ((ni6) viewGroup).s = null;
                cb1 cb1Var2 = (cb1) view;
                cb1Var2.animate().cancel();
                cb1Var2.animate().alpha(0.0f).setDuration(150L).setListener(new qo4(this, (byte) 21));
                break;
        }
    }
}

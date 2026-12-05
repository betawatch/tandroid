// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r98 extends t98 {
    public int H;
    public final /* synthetic */ pa8 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r98(pa8 pa8Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.I = pa8Var;
        this.H = 0;
    }

    @Override // t98
    public final void a() {
        pa8 pa8Var = this.I;
        if (pa8Var.getParentActivity() != null) {
            pl.m3(pa8Var.getParentActivity(), pa8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = pa8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = pa8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        pa8Var.K0();
        pa8Var.D0();
    }
}

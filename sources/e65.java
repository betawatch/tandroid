// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn7 b;

    public /* synthetic */ e65(wn7 wn7Var, byte b) {
        this.a = b;
        this.b = wn7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wn7 wn7Var = this.b;
        switch (b) {
            case 0:
                wn7Var.dismiss();
                break;
            default:
                wn7Var.dismiss();
                break;
        }
    }
}

// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ne5 extends r0b {
    public final /* synthetic */ byte O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ne5(Context context, View view, int i, ave aveVar, byte b) {
        super(context, view, i, aveVar);
        this.O = b;
    }

    @Override // r0b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.O) {
            case 0:
                super.onAttachedToWindow();
                this.b.getImageReceiver().u0(false);
                break;
            case 1:
                super.onAttachedToWindow();
                this.b.getImageReceiver().u0(false);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // r0b, android.view.View
    public final void setVisibility(int i) {
        switch (this.O) {
            case 2:
                super.setVisibility(i);
                if (i != 0) {
                    e(false, false);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}

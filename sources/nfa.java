// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nfa extends ClippingImageView {
    public final /* synthetic */ ifa V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nfa(Context context, ifa ifaVar) {
        super(context);
        this.V = ifaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}

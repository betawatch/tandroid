// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ova extends FrameLayout {
    public final kva a;
    public final View b;

    public ova(Context context, iwb iwbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, k1f.o(-1, -1));
        lxb.h(nwb.h5, iwbVar, view);
        kva kvaVar = new kva(context, iwbVar);
        this.a = kvaVar;
        addView(kvaVar, k1f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        lxb.Z(this, getContext(), R.drawable.greydivider_top, nwb.b7);
    }

    public void setCallBack(jva jvaVar) {
        this.a.setCallback(jvaVar);
    }
}

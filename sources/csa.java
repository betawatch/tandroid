// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class csa extends FrameLayout {
    public final yra a;
    public final View b;

    public csa(Context context, ysb ysbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, uxe.o(-1, -1));
        aub.h(ctb.h5, ysbVar, view);
        yra yraVar = new yra(context, ysbVar);
        this.a = yraVar;
        addView(yraVar, uxe.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        aub.Z(this, getContext(), R.drawable.greydivider_top, ctb.b7);
    }

    public void setCallBack(xra xraVar) {
        this.a.setCallback(xraVar);
    }
}

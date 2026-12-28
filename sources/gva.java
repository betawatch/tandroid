// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gva extends FrameLayout {
    public final cva a;
    public final View b;

    public gva(Context context, wie wieVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, nqh.o(-1, -1));
        cke.h(aje.b5, wieVar, view);
        cva cvaVar = new cva(context, wieVar);
        this.a = cvaVar;
        addView(cvaVar, nqh.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        cke.Z(this, getContext(), R.drawable.greydivider_top, aje.V6);
    }

    public void setCallBack(bva bvaVar) {
        this.a.setCallback(bvaVar);
    }
}

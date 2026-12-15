// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qwa extends FrameLayout {
    public final mwa a;
    public final View b;

    public qwa(Context context, rxb rxbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, x2f.o(-1, -1));
        xyb.h(vxb.b5, rxbVar, view);
        mwa mwaVar = new mwa(context, rxbVar);
        this.a = mwaVar;
        addView(mwaVar, x2f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        xyb.Z(this, getContext(), R.drawable.greydivider_top, vxb.V6);
    }

    public void setCallBack(lwa lwaVar) {
        this.a.setCallback(lwaVar);
    }
}

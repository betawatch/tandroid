// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class twa extends FrameLayout {
    public final pwa a;
    public final View b;

    public twa(Context context, yxb yxbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, h3f.o(-1, -1));
        ezb.h(cyb.b5, yxbVar, view);
        pwa pwaVar = new pwa(context, yxbVar);
        this.a = pwaVar;
        addView(pwaVar, h3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        ezb.Z(this, getContext(), R.drawable.greydivider_top, cyb.V6);
    }

    public void setCallBack(owa owaVar) {
        this.a.setCallback(owaVar);
    }
}

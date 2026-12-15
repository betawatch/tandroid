// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uwa extends FrameLayout {
    public final qwa a;
    public final View b;

    public uwa(Context context, ayb aybVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, j3f.o(-1, -1));
        gzb.h(eyb.b5, aybVar, view);
        qwa qwaVar = new qwa(context, aybVar);
        this.a = qwaVar;
        addView(qwaVar, j3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        gzb.Z(this, getContext(), R.drawable.greydivider_top, eyb.V6);
    }

    public void setCallBack(pwa pwaVar) {
        this.a.setCallback(pwaVar);
    }
}

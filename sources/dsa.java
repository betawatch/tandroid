// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class dsa extends FrameLayout {
    public final zra a;
    public final View b;

    public dsa(Context context, atb atbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, vxe.o(-1, -1));
        cub.h(etb.h5, atbVar, view);
        zra zraVar = new zra(context, atbVar);
        this.a = zraVar;
        addView(zraVar, vxe.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        cub.Z(this, getContext(), R.drawable.greydivider_top, etb.b7);
    }

    public void setCallBack(yra yraVar) {
        this.a.setCallback(yraVar);
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q5b extends FrameLayout {
    public final m5b a;
    public final View b;

    public q5b(Context context, z6c z6cVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, eff.o(-1, -1));
        f8c.h(d7c.b5, z6cVar, view);
        m5b m5bVar = new m5b(context, z6cVar);
        this.a = m5bVar;
        addView(m5bVar, eff.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        f8c.Z(this, getContext(), R.drawable.greydivider_top, d7c.V6);
    }

    public void setCallBack(l5b l5bVar) {
        this.a.setCallback(l5bVar);
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rua extends FrameLayout {
    public final nua a;
    public final View b;

    public rua(Context context, nvb nvbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, n0f.o(-1, -1));
        qwb.h(svb.h5, nvbVar, view);
        nua nuaVar = new nua(context, nvbVar);
        this.a = nuaVar;
        addView(nuaVar, n0f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        qwb.Z(this, getContext(), R.drawable.greydivider_top, svb.b7);
    }

    public void setCallBack(mua muaVar) {
        this.a.setCallback(muaVar);
    }
}

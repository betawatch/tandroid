// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qpa extends FrameLayout {
    public final mpa a;
    public final View b;

    public qpa(Context context, kqb kqbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, que.o(-1, -1));
        nrb.h(pqb.h5, kqbVar, view);
        mpa mpaVar = new mpa(context, kqbVar);
        this.a = mpaVar;
        addView(mpaVar, que.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        nrb.Z(this, getContext(), R.drawable.greydivider_top, pqb.b7);
    }

    public void setCallBack(lpa lpaVar) {
        this.a.setCallback(lpaVar);
    }
}

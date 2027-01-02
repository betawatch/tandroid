// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nla extends FrameLayout {
    public final jla a;
    public final View b;

    public nla(Context context, ave aveVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, f2i.o(-1, -1));
        fwe.h(eve.b5, aveVar, view);
        jla jlaVar = new jla(context, aveVar);
        this.a = jlaVar;
        addView(jlaVar, f2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        fwe.Z(this, getContext(), R.drawable.greydivider_top, eve.V6);
    }

    public void setCallBack(ila ilaVar) {
        this.a.setCallback(ilaVar);
    }
}

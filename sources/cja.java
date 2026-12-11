// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cja implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mja b;

    public /* synthetic */ cja(mja mjaVar, byte b) {
        this.a = b;
        this.b = mjaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mja mjaVar = this.b;
        switch (b) {
            case 0:
                v11.u(mjaVar.getParentActivity(), mjaVar.getMessagesController().n4.y2.f);
                mjaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                mjaVar.getClass();
                mjaVar.presentFragment(new w8(3));
                break;
            case 2:
                mjaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                mjaVar.getClass();
                mjaVar.presentFragment(new tfc(8, null));
                break;
            case 4:
                mjaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                mjaVar.e0();
                break;
            default:
                int i = mjaVar.R + 1;
                mjaVar.R = i;
                if (i >= 2) {
                    mjaVar.presentFragment(new rb3());
                    break;
                } else {
                    boolean z = o21.a;
                    try {
                        Toast.makeText(mjaVar.getParentActivity(), jh6.M0(2131751584, null), 0).show();
                        break;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
        }
    }
}

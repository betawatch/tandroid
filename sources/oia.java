// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oia implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yia b;

    public /* synthetic */ oia(yia yiaVar, byte b) {
        this.a = b;
        this.b = yiaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yia yiaVar = this.b;
        switch (b) {
            case 0:
                q11.u(yiaVar.getParentActivity(), yiaVar.getMessagesController().n4.z2.f);
                yiaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                yiaVar.getClass();
                yiaVar.presentFragment(new w8(3));
                break;
            case 2:
                yiaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                yiaVar.getClass();
                yiaVar.presentFragment(new lfc(8, null));
                break;
            case 4:
                yiaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                yiaVar.d0();
                break;
            default:
                int i = yiaVar.R + 1;
                yiaVar.R = i;
                if (i >= 2) {
                    yiaVar.presentFragment(new ob3());
                    break;
                } else {
                    boolean z = j21.a;
                    try {
                        Toast.makeText(yiaVar.getParentActivity(), fg6.M0(2131751583, null), 0).show();
                        break;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
        }
    }
}

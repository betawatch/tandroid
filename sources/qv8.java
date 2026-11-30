// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ qv8(FrameLayout frameLayout, boolean z, int i, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.b = z;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = this.b;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                pia piaVar = (pia) frameLayout;
                if (piaVar.e.h() && piaVar.h.getCurrentPosition() != 0) {
                    piaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        yx4.g1(false, pj0.a(i).b());
                        break;
                    } else {
                        vy4 vy4Var = new vy4(piaVar.getContext(), i, piaVar.c, null, null);
                        vy4Var.b1(pj0.a(i).c(piaVar.c));
                        vy4Var.show();
                        break;
                    }
                }
                break;
            default:
                sla slaVar = (sla) frameLayout;
                e eVar = slaVar.y1;
                if (!z) {
                    eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                    jeb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    slaVar.U0(this.c, slaVar.m1, eVar);
                    break;
                }
        }
    }
}

// default package

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rq8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec7 b;
    public final /* synthetic */ yv1 c;
    public final /* synthetic */ kf9 d;
    public final /* synthetic */ LinearLayout e;
    public final /* synthetic */ g16 f;
    public final /* synthetic */ g16 h;
    public final /* synthetic */ Dialog n;

    public /* synthetic */ rq8(Dialog dialog, ec7 ec7Var, yv1 yv1Var, kf9 kf9Var, LinearLayout linearLayout, g16 g16Var, g16 g16Var2, byte b) {
        this.a = b;
        this.n = dialog;
        this.b = ec7Var;
        this.c = yv1Var;
        this.d = kf9Var;
        this.e = linearLayout;
        this.f = g16Var;
        this.h = g16Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g16 g16Var = this.h;
        g16 g16Var2 = this.f;
        LinearLayout linearLayout = this.e;
        ec7 ec7Var = this.b;
        yv1 yv1Var = this.c;
        Dialog dialog = this.n;
        kf9 kf9Var = this.d;
        switch (b) {
            case 0:
                vq8 vq8Var = (vq8) dialog;
                ArrayList arrayList = ec7Var.b;
                ArrayList arrayList2 = ec7Var.c;
                if (!arrayList2.isEmpty()) {
                    if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                        TLObject tLObject = (TLObject) arrayList2.get(0);
                        if (tLObject != null) {
                            Bundle bundle = new Bundle();
                            if (tLObject instanceof qzc) {
                                bundle.putLong("user_id", ((qzc) tLObject).id);
                            } else if (tLObject instanceof tub) {
                                bundle.putLong("chat_id", ((tub) tLObject).id);
                            }
                            yv1Var.presentFragment(new ProfileActivity(bundle, null));
                            vq8Var.b(false);
                            break;
                        }
                    } else {
                        if (fna.Y0 > 0 && yv1Var.q1.getKeyboardHeight() < nm.M(20.0f)) {
                            n41 t = new u41(h31.a(vq8Var.getContext()), vq8Var.b).t(nm.X2(ki6.M0(2131748127, null)), null);
                            yv1Var.G1 = t;
                            t.j = 4000;
                            t.j();
                            fna.Q(fna.Y0 - 1);
                        }
                        kf9Var.requestLayout();
                        linearLayout.requestLayout();
                        kf9Var.getAdapter().f();
                        g16Var2.N(g16Var);
                        break;
                    }
                }
                break;
            default:
                ooe ooeVar = (ooe) dialog;
                ArrayList arrayList3 = ec7Var.b;
                ArrayList arrayList4 = ec7Var.c;
                if (!arrayList4.isEmpty()) {
                    if (arrayList4.size() == 1 && (arrayList3.size() <= 0 || ((Integer) arrayList3.get(0)).intValue() <= 0)) {
                        TLObject tLObject2 = (TLObject) arrayList4.get(0);
                        if (tLObject2 != null) {
                            Bundle bundle2 = new Bundle();
                            if (tLObject2 instanceof qzc) {
                                bundle2.putLong("user_id", ((qzc) tLObject2).id);
                            } else if (tLObject2 instanceof tub) {
                                bundle2.putLong("chat_id", ((tub) tLObject2).id);
                            }
                            yv1Var.presentFragment(new ProfileActivity(bundle2, null));
                            ooeVar.b(false);
                            break;
                        }
                    } else {
                        if (fna.Y0 > 0 && yv1Var.q1.getKeyboardHeight() < nm.M(20.0f)) {
                            n41 t2 = new u41(h31.a(ooeVar.getContext()), ooeVar.a).t(nm.X2(ki6.M0(2131748127, null)), null);
                            yv1Var.G1 = t2;
                            t2.j = 4000;
                            t2.j();
                            fna.Q(fna.Y0 - 1);
                        }
                        kf9Var.requestLayout();
                        linearLayout.requestLayout();
                        kf9Var.getAdapter().f();
                        g16Var2.N(g16Var);
                        break;
                    }
                }
                break;
        }
    }
}

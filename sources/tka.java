// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ toa b;

    public /* synthetic */ tka(toa toaVar, byte b) {
        this.a = b;
        this.b = toaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        toa toaVar = this.b;
        switch (b) {
            case 0:
                hra hraVar = toaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = hraVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (toaVar.K(toaVar.getClosestTab(), new xc9(toaVar, (byte) 8))) {
                    hraVar.U(null, null);
                    break;
                }
                break;
            case 1:
                toaVar.E(true);
                break;
            case 2:
                tla tlaVar = toaVar.c0;
                qla qlaVar = toaVar.b0;
                if (toaVar.t0.getAlpha() >= 0.1f) {
                    if (qlaVar != null && qlaVar.g()) {
                        qlaVar.i();
                    }
                    if (tlaVar != null && tlaVar.f) {
                        soa t1 = toaVar.t1(toaVar.s1(toaVar.getClosestTab()));
                        nna P = toaVar.P(t1.a);
                        if (P != null) {
                            tlaVar.setReorderingAlbums(false);
                            xla xlaVar = P.h;
                            for (int i = 0; i < xlaVar.getChildCount(); i++) {
                                View childAt = xlaVar.getChildAt(i);
                                if (childAt instanceof xoa) {
                                    ((xoa) childAt).l(false, true);
                                }
                            }
                            roa roaVar = t1.c;
                            if (roaVar != null && roaVar.y) {
                                roaVar.y = false;
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                e eVar = toaVar.y1;
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                nhb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
            default:
                int closestTab = toaVar.getClosestTab();
                by5 K = by5.K(toaVar.y1, view);
                K.O = false;
                if (toaVar.K(closestTab, new xt8(K, (byte) 16))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -ol.M(52.0f));
                    } else {
                        K.j0 = true;
                    }
                    K.s = (short) 0;
                    K.c0();
                    break;
                }
                break;
        }
    }
}

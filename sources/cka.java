// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eoa b;

    public /* synthetic */ cka(eoa eoaVar, byte b) {
        this.a = b;
        this.b = eoaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        eoa eoaVar = this.b;
        switch (b) {
            case 0:
                rqa rqaVar = eoaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = rqaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (eoaVar.K(eoaVar.getClosestTab(), new wm8(eoaVar, (byte) 14))) {
                    rqaVar.U(null, null);
                    break;
                }
                break;
            case 1:
                eoaVar.E(true);
                break;
            case 2:
                fla flaVar = eoaVar.c0;
                bla blaVar = eoaVar.b0;
                if (eoaVar.t0.getAlpha() >= 0.1f) {
                    if (blaVar != null && blaVar.g()) {
                        blaVar.i();
                    }
                    if (flaVar != null && flaVar.f) {
                        doa t1 = eoaVar.t1(eoaVar.s1(eoaVar.getClosestTab()));
                        zma P = eoaVar.P(t1.a);
                        if (P != null) {
                            flaVar.setReorderingAlbums(false);
                            jla jlaVar = P.h;
                            for (int i = 0; i < jlaVar.getChildCount(); i++) {
                                View childAt = jlaVar.getChildAt(i);
                                if (childAt instanceof ioa) {
                                    ((ioa) childAt).l(false, true);
                                }
                            }
                            coa coaVar = t1.c;
                            if (coaVar != null && coaVar.y) {
                                coaVar.y = false;
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                e eVar = eoaVar.y1;
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                ugb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
            default:
                int closestTab = eoaVar.getClosestTab();
                ix5 K = ix5.K(eoaVar.y1, view);
                K.O = false;
                if (eoaVar.K(closestTab, new ic9(K, (byte) 11))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -gl.M(52.0f));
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

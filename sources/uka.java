// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uoa b;

    public /* synthetic */ uka(uoa uoaVar, byte b) {
        this.a = b;
        this.b = uoaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uoa uoaVar = this.b;
        switch (b) {
            case 0:
                ira iraVar = uoaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = iraVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (uoaVar.K(uoaVar.getClosestTab(), new yc9(uoaVar, (byte) 8))) {
                    iraVar.U(null, null);
                    break;
                }
                break;
            case 1:
                uoaVar.E(true);
                break;
            case 2:
                ula ulaVar = uoaVar.c0;
                rla rlaVar = uoaVar.b0;
                if (uoaVar.t0.getAlpha() >= 0.1f) {
                    if (rlaVar != null && rlaVar.g()) {
                        rlaVar.i();
                    }
                    if (ulaVar != null && ulaVar.f) {
                        toa t1 = uoaVar.t1(uoaVar.s1(uoaVar.getClosestTab()));
                        ona P = uoaVar.P(t1.a);
                        if (P != null) {
                            ulaVar.setReorderingAlbums(false);
                            yla ylaVar = P.h;
                            for (int i = 0; i < ylaVar.getChildCount(); i++) {
                                View childAt = ylaVar.getChildAt(i);
                                if (childAt instanceof yoa) {
                                    ((yoa) childAt).l(false, true);
                                }
                            }
                            soa soaVar = t1.c;
                            if (soaVar != null && soaVar.y) {
                                soaVar.y = false;
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                e eVar = uoaVar.y1;
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                ohb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
            default:
                int closestTab = uoaVar.getClosestTab();
                cy5 K = cy5.K(uoaVar.y1, view);
                K.O = false;
                if (uoaVar.K(closestTab, new yt8(K, (byte) 16))) {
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

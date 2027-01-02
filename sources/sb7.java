// default package

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class sb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ sb7(rd7 rd7Var, bvb bvbVar, e eVar, l2e l2eVar, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = rd7Var;
        this.f = bvbVar;
        this.d = eVar;
        this.h = l2eVar;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        Object obj = this.h;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                sk.c0(((rd7) obj4).currentAccount, (bvb) obj3, (e) obj2, (l2e) obj, Boolean.valueOf(z2), Boolean.valueOf(z));
                break;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj4;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj3;
                e eVar = (e) obj2;
                e eVar2 = (e) obj;
                Drawable drawable = ActionBarLayout.z1;
                if (z2) {
                    actionBarLayout.h = true;
                    actionBarLayout.N = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarLayout.e0 = false;
                    actionBarLayout.s.setScaleX(1.0f);
                    actionBarLayout.s.setScaleY(1.0f);
                } else {
                    actionBarLayout.V(eVar, z);
                    actionBarLayout.s.setTranslationX(0.0f);
                }
                if (eVar != null) {
                    eVar.onTransitionAnimationEnd(false, false);
                }
                eVar2.onTransitionAnimationEnd(true, false);
                eVar2.onBecomeFullyVisible();
                break;
            case 2:
                ((is7) obj4).G((ArrayList) obj3, (ArrayList) obj2, this.b, this.c, (CountDownLatch) obj);
                break;
            default:
                ((TwoStepVerificationActivity) obj4).t0((bvb) obj3, (TLObject) obj2, this.b, this.c, (Runnable) obj);
                break;
        }
    }

    public /* synthetic */ sb7(fq7 fq7Var, Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.e = fq7Var;
        this.f = obj;
        this.d = obj2;
        this.b = z;
        this.c = z2;
        this.h = obj3;
    }

    public /* synthetic */ sb7(ActionBarLayout actionBarLayout, boolean z, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z2, e eVar, e eVar2) {
        this.a = (byte) 1;
        this.e = actionBarLayout;
        this.b = z;
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.c = z2;
        this.d = eVar;
        this.h = eVar2;
    }
}

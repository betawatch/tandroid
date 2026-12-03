// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class os4 extends o79 {
    public boolean r;
    public boolean s;
    public final ns4 w;
    public final ns4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [ns4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ns4] */
    public os4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: ns4
            public final /* synthetic */ os4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                os4 os4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = os4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.L(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                l79 l79Var = fragmentContextView2.E;
                                if (z) {
                                    l79Var.I(0);
                                } else {
                                    l79Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            wtb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = os4Var.y;
                        if (os4Var.r && VoIPService.getSharedInstance() != null) {
                            os4Var.r = false;
                            os4Var.s = true;
                            fragmentContextView3.P = false;
                            pl.f3(os4Var.w, 90L);
                            try {
                                fragmentContextView3.y.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.x = new Runnable(this) { // from class: ns4
            public final /* synthetic */ os4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                os4 os4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = os4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.L(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                l79 l79Var = fragmentContextView2.E;
                                if (z) {
                                    l79Var.I(0);
                                } else {
                                    l79Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            wtb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = os4Var.y;
                        if (os4Var.r && VoIPService.getSharedInstance() != null) {
                            os4Var.r = false;
                            os4Var.s = true;
                            fragmentContextView3.P = false;
                            pl.f3(os4Var.w, 90L);
                            try {
                                fragmentContextView3.y.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        };
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        accessibilityNodeInfo.setText(qf6.M0(this.y.P ? 2131742866 : 2131742929, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ns4 ns4Var = this.w;
        ns4 ns4Var2 = this.x;
        if (sharedInstance == null) {
            pl.r(ns4Var2);
            pl.r(ns4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            pl.f3(ns4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pl.r(ns4Var);
            if (this.r) {
                pl.r(ns4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.L(15)) {
                    boolean z = fragmentContextView.P;
                    l79 l79Var = fragmentContextView.E;
                    if (z) {
                        l79Var.I(0);
                    } else {
                        l79Var.I(14);
                    }
                }
                fragmentContextView.y.d();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        fragmentContextView.y.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                this.s = false;
                wtb.E0().c(true);
                fragmentContextView.a.h(true);
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}

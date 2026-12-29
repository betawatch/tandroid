// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nu4 extends lc9 {
    public boolean r;
    public boolean s;
    public final mu4 w;
    public final mu4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [mu4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [mu4] */
    public nu4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: mu4
            public final /* synthetic */ nu4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                nu4 nu4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = nu4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                ic9 ic9Var = fragmentContextView2.H;
                                if (z) {
                                    ic9Var.I(0);
                                } else {
                                    ic9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            yle.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = nu4Var.y;
                        if (nu4Var.r && VoIPService.getSharedInstance() != null) {
                            nu4Var.r = false;
                            nu4Var.s = true;
                            fragmentContextView3.S = false;
                            nm.i3(nu4Var.w, 90L);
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
        this.x = new Runnable(this) { // from class: mu4
            public final /* synthetic */ nu4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                nu4 nu4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = nu4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                ic9 ic9Var = fragmentContextView2.H;
                                if (z) {
                                    ic9Var.I(0);
                                } else {
                                    ic9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            yle.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = nu4Var.y;
                        if (nu4Var.r && VoIPService.getSharedInstance() != null) {
                            nu4Var.r = false;
                            nu4Var.s = true;
                            fragmentContextView3.S = false;
                            nm.i3(nu4Var.w, 90L);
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
        accessibilityNodeInfo.setText(fj6.M0(this.y.S ? 2131742640 : 2131742703, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.a0;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        mu4 mu4Var = this.w;
        mu4 mu4Var2 = this.x;
        if (sharedInstance == null) {
            nm.r(mu4Var2);
            nm.r(mu4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            nm.i3(mu4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nm.r(mu4Var);
            if (this.r) {
                nm.r(mu4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.S = true;
                if (fragmentContextView.H.L(15)) {
                    boolean z = fragmentContextView.S;
                    ic9 ic9Var = fragmentContextView.H;
                    if (z) {
                        ic9Var.I(0);
                    } else {
                        ic9Var.I(14);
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
                yle.E0().c(true);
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

// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mu4 extends sa9 {
    public boolean r;
    public boolean s;
    public final lu4 w;
    public final lu4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [lu4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [lu4] */
    public mu4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: lu4
            public final /* synthetic */ mu4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                mu4 mu4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = mu4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                pa9 pa9Var = fragmentContextView2.H;
                                if (z) {
                                    pa9Var.I(0);
                                } else {
                                    pa9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            aje.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = mu4Var.y;
                        if (mu4Var.r && VoIPService.getSharedInstance() != null) {
                            mu4Var.r = false;
                            mu4Var.s = true;
                            fragmentContextView3.S = false;
                            nm.i3(mu4Var.w, 90L);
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
        this.x = new Runnable(this) { // from class: lu4
            public final /* synthetic */ mu4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                mu4 mu4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = mu4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                pa9 pa9Var = fragmentContextView2.H;
                                if (z) {
                                    pa9Var.I(0);
                                } else {
                                    pa9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            aje.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = mu4Var.y;
                        if (mu4Var.r && VoIPService.getSharedInstance() != null) {
                            mu4Var.r = false;
                            mu4Var.s = true;
                            fragmentContextView3.S = false;
                            nm.i3(mu4Var.w, 90L);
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
        accessibilityNodeInfo.setText(ki6.M0(this.y.S ? 2131742675 : 2131742738, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.a0;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        lu4 lu4Var = this.w;
        lu4 lu4Var2 = this.x;
        if (sharedInstance == null) {
            nm.r(lu4Var2);
            nm.r(lu4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            nm.i3(lu4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nm.r(lu4Var);
            if (this.r) {
                nm.r(lu4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.S = true;
                if (fragmentContextView.H.L(15)) {
                    boolean z = fragmentContextView.S;
                    pa9 pa9Var = fragmentContextView.H;
                    if (z) {
                        pa9Var.I(0);
                    } else {
                        pa9Var.I(14);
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
                aje.E0().c(true);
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

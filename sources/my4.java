// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class my4 extends tj9 {
    public boolean r;
    public boolean s;
    public final ly4 w;
    public final ly4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [ly4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ly4] */
    public my4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: ly4
            public final /* synthetic */ my4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                my4 my4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = my4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                qj9 qj9Var = fragmentContextView2.H;
                                if (z) {
                                    qj9Var.I(0);
                                } else {
                                    qj9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            ord.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = my4Var.y;
                        if (my4Var.r && VoIPService.getSharedInstance() != null) {
                            my4Var.r = false;
                            my4Var.s = true;
                            fragmentContextView3.S = false;
                            an.i3(my4Var.w, 90L);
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
        this.x = new Runnable(this) { // from class: ly4
            public final /* synthetic */ my4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                my4 my4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = my4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                qj9 qj9Var = fragmentContextView2.H;
                                if (z) {
                                    qj9Var.I(0);
                                } else {
                                    qj9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            ord.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = my4Var.y;
                        if (my4Var.r && VoIPService.getSharedInstance() != null) {
                            my4Var.r = false;
                            my4Var.s = true;
                            fragmentContextView3.S = false;
                            an.i3(my4Var.w, 90L);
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
        accessibilityNodeInfo.setText(qo6.M0(this.y.S ? 2131742675 : 2131742738, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.a0;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ly4 ly4Var = this.w;
        ly4 ly4Var2 = this.x;
        if (sharedInstance == null) {
            an.r(ly4Var2);
            an.r(ly4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            an.i3(ly4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            an.r(ly4Var);
            if (this.r) {
                an.r(ly4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.S = true;
                if (fragmentContextView.H.L(15)) {
                    boolean z = fragmentContextView.S;
                    qj9 qj9Var = fragmentContextView.H;
                    if (z) {
                        qj9Var.I(0);
                    } else {
                        qj9Var.I(14);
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
                ord.E0().c(true);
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

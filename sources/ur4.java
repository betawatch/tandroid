// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ur4 extends u69 {
    public boolean r;
    public boolean s;
    public final tr4 w;
    public final tr4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [tr4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [tr4] */
    public ur4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: tr4
            public final /* synthetic */ ur4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ur4 ur4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ur4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.K(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                r69 r69Var = fragmentContextView2.E;
                                if (z) {
                                    r69Var.H(0);
                                } else {
                                    r69Var.H(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            ctb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = ur4Var.y;
                        if (ur4Var.r && VoIPService.getSharedInstance() != null) {
                            ur4Var.r = false;
                            ur4Var.s = true;
                            fragmentContextView3.P = false;
                            gl.e3(ur4Var.w, 90L);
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
        this.x = new Runnable(this) { // from class: tr4
            public final /* synthetic */ ur4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ur4 ur4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ur4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.K(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                r69 r69Var = fragmentContextView2.E;
                                if (z) {
                                    r69Var.H(0);
                                } else {
                                    r69Var.H(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            ctb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = ur4Var.y;
                        if (ur4Var.r && VoIPService.getSharedInstance() != null) {
                            ur4Var.r = false;
                            ur4Var.s = true;
                            fragmentContextView3.P = false;
                            gl.e3(ur4Var.w, 90L);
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
        accessibilityNodeInfo.setText(ve6.M0(this.y.P ? 2131742874 : 2131742937, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        tr4 tr4Var = this.w;
        tr4 tr4Var2 = this.x;
        if (sharedInstance == null) {
            gl.r(tr4Var2);
            gl.r(tr4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            gl.e3(tr4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gl.r(tr4Var);
            if (this.r) {
                gl.r(tr4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.K(15)) {
                    boolean z = fragmentContextView.P;
                    r69 r69Var = fragmentContextView.E;
                    if (z) {
                        r69Var.H(0);
                    } else {
                        r69Var.H(14);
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
                ctb.E0().c(true);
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

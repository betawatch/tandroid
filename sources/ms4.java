// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ms4 extends n79 {
    public boolean r;
    public boolean s;
    public final ls4 w;
    public final ls4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [ls4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ls4] */
    public ms4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: ls4
            public final /* synthetic */ ms4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ms4 ms4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ms4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.L(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                k79 k79Var = fragmentContextView2.E;
                                if (z) {
                                    k79Var.I(0);
                                } else {
                                    k79Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            wtb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = ms4Var.y;
                        if (ms4Var.r && VoIPService.getSharedInstance() != null) {
                            ms4Var.r = false;
                            ms4Var.s = true;
                            fragmentContextView3.P = false;
                            ol.e3(ms4Var.w, 90L);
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
        this.x = new Runnable(this) { // from class: ls4
            public final /* synthetic */ ms4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ms4 ms4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ms4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.L(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                k79 k79Var = fragmentContextView2.E;
                                if (z) {
                                    k79Var.I(0);
                                } else {
                                    k79Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            wtb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = ms4Var.y;
                        if (ms4Var.r && VoIPService.getSharedInstance() != null) {
                            ms4Var.r = false;
                            ms4Var.s = true;
                            fragmentContextView3.P = false;
                            ol.e3(ms4Var.w, 90L);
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
        accessibilityNodeInfo.setText(of6.M0(this.y.P ? 2131742868 : 2131742931, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ls4 ls4Var = this.w;
        ls4 ls4Var2 = this.x;
        if (sharedInstance == null) {
            ol.r(ls4Var2);
            ol.r(ls4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            ol.e3(ls4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ol.r(ls4Var);
            if (this.r) {
                ol.r(ls4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.L(15)) {
                    boolean z = fragmentContextView.P;
                    k79 k79Var = fragmentContextView.E;
                    if (z) {
                        k79Var.I(0);
                    } else {
                        k79Var.I(14);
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

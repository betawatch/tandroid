// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sy4 extends yj9 {
    public boolean r;
    public boolean s;
    public final ry4 w;
    public final ry4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [ry4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ry4] */
    public sy4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: ry4
            public final /* synthetic */ sy4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                sy4 sy4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = sy4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                vj9 vj9Var = fragmentContextView2.H;
                                if (z) {
                                    vj9Var.I(0);
                                } else {
                                    vj9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            l8c.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = sy4Var.y;
                        if (sy4Var.r && VoIPService.getSharedInstance() != null) {
                            sy4Var.r = false;
                            sy4Var.s = true;
                            fragmentContextView3.S = false;
                            cn.h3(sy4Var.w, 90L);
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
        this.x = new Runnable(this) { // from class: ry4
            public final /* synthetic */ sy4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                sy4 sy4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = sy4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                vj9 vj9Var = fragmentContextView2.H;
                                if (z) {
                                    vj9Var.I(0);
                                } else {
                                    vj9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            l8c.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = sy4Var.y;
                        if (sy4Var.r && VoIPService.getSharedInstance() != null) {
                            sy4Var.r = false;
                            sy4Var.s = true;
                            fragmentContextView3.S = false;
                            cn.h3(sy4Var.w, 90L);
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
        accessibilityNodeInfo.setText(xo6.M0(this.y.S ? 2131742672 : 2131742735, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.a0;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ry4 ry4Var = this.w;
        ry4 ry4Var2 = this.x;
        if (sharedInstance == null) {
            cn.r(ry4Var2);
            cn.r(ry4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            cn.h3(ry4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cn.r(ry4Var);
            if (this.r) {
                cn.r(ry4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.S = true;
                if (fragmentContextView.H.L(15)) {
                    boolean z = fragmentContextView.S;
                    vj9 vj9Var = fragmentContextView.H;
                    if (z) {
                        vj9Var.I(0);
                    } else {
                        vj9Var.I(14);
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
                l8c.E0().c(true);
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

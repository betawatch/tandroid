// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class et4 extends la9 {
    public boolean r;
    public boolean s;
    public final dt4 w;
    public final dt4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [dt4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [dt4] */
    public et4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: dt4
            public final /* synthetic */ et4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                et4 et4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = et4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.L(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                ia9 ia9Var = fragmentContextView2.E;
                                if (z) {
                                    ia9Var.I(0);
                                } else {
                                    ia9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            nwb.F0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = et4Var.y;
                        if (et4Var.r && VoIPService.getSharedInstance() != null) {
                            et4Var.r = false;
                            et4Var.s = true;
                            fragmentContextView3.P = false;
                            bm.g3(et4Var.w, 90L);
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
        this.x = new Runnable(this) { // from class: dt4
            public final /* synthetic */ et4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                et4 et4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = et4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.L(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                ia9 ia9Var = fragmentContextView2.E;
                                if (z) {
                                    ia9Var.I(0);
                                } else {
                                    ia9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            nwb.F0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = et4Var.y;
                        if (et4Var.r && VoIPService.getSharedInstance() != null) {
                            et4Var.r = false;
                            et4Var.s = true;
                            fragmentContextView3.P = false;
                            bm.g3(et4Var.w, 90L);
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
        accessibilityNodeInfo.setText(kh6.M0(this.y.P ? 2131742815 : 2131742878, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        dt4 dt4Var = this.w;
        dt4 dt4Var2 = this.x;
        if (sharedInstance == null) {
            bm.r(dt4Var2);
            bm.r(dt4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            bm.g3(dt4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(dt4Var);
            if (this.r) {
                bm.r(dt4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.L(15)) {
                    boolean z = fragmentContextView.P;
                    ia9 ia9Var = fragmentContextView.E;
                    if (z) {
                        ia9Var.I(0);
                    } else {
                        ia9Var.I(14);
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
                nwb.F0().c(true);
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

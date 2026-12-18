// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ox4 extends ei9 {
    public boolean r;
    public boolean s;
    public final nx4 w;
    public final nx4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [nx4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [nx4] */
    public ox4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: nx4
            public final /* synthetic */ ox4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ox4 ox4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ox4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                bi9 bi9Var = fragmentContextView2.H;
                                if (z) {
                                    bi9Var.I(0);
                                } else {
                                    bi9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            j6c.D0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = ox4Var.y;
                        if (ox4Var.r && VoIPService.getSharedInstance() != null) {
                            ox4Var.r = false;
                            ox4Var.s = true;
                            fragmentContextView3.S = false;
                            cm.g3(ox4Var.w, 90L);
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
        this.x = new Runnable(this) { // from class: nx4
            public final /* synthetic */ ox4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                ox4 ox4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = ox4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.H.L(fragmentContextView2.S ? 15 : 29)) {
                                boolean z = fragmentContextView2.S;
                                bi9 bi9Var = fragmentContextView2.H;
                                if (z) {
                                    bi9Var.I(0);
                                } else {
                                    bi9Var.I(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            j6c.D0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = ox4Var.y;
                        if (ox4Var.r && VoIPService.getSharedInstance() != null) {
                            ox4Var.r = false;
                            ox4Var.s = true;
                            fragmentContextView3.S = false;
                            cm.g3(ox4Var.w, 90L);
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
        accessibilityNodeInfo.setText(on6.M0(this.y.S ? 2131742748 : 2131742811, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.a0;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        nx4 nx4Var = this.w;
        nx4 nx4Var2 = this.x;
        if (sharedInstance == null) {
            cm.r(nx4Var2);
            cm.r(nx4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            cm.g3(nx4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cm.r(nx4Var);
            if (this.r) {
                cm.r(nx4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.S = true;
                if (fragmentContextView.H.L(15)) {
                    boolean z = fragmentContextView.S;
                    bi9 bi9Var = fragmentContextView.H;
                    if (z) {
                        bi9Var.I(0);
                    } else {
                        bi9Var.I(14);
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
                j6c.D0().c(true);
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

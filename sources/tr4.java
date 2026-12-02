// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class tr4 extends w69 {
    public boolean r;
    public boolean s;
    public final sr4 w;
    public final sr4 x;
    public final /* synthetic */ FragmentContextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [sr4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [sr4] */
    public tr4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.y = fragmentContextView;
        final byte b = 0;
        this.w = new Runnable(this) { // from class: sr4
            public final /* synthetic */ tr4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                tr4 tr4Var = this.b;
                switch (b2) {
                    case 0:
                        FragmentContextView fragmentContextView2 = tr4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.K(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                t69 t69Var = fragmentContextView2.E;
                                if (z) {
                                    t69Var.H(0);
                                } else {
                                    t69Var.H(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            etb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = tr4Var.y;
                        if (tr4Var.r && VoIPService.getSharedInstance() != null) {
                            tr4Var.r = false;
                            tr4Var.s = true;
                            fragmentContextView3.P = false;
                            gl.e3(tr4Var.w, 90L);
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
        this.x = new Runnable(this) { // from class: sr4
            public final /* synthetic */ tr4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                tr4 tr4Var = this.b;
                switch (b22) {
                    case 0:
                        FragmentContextView fragmentContextView2 = tr4Var.y;
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(false, true, false);
                            if (fragmentContextView2.E.K(fragmentContextView2.P ? 15 : 29)) {
                                boolean z = fragmentContextView2.P;
                                t69 t69Var = fragmentContextView2.E;
                                if (z) {
                                    t69Var.H(0);
                                } else {
                                    t69Var.H(14);
                                }
                            }
                            fragmentContextView2.y.d();
                            etb.E0().c(true);
                            fragmentContextView2.a.h(true);
                            break;
                        }
                        break;
                    default:
                        FragmentContextView fragmentContextView3 = tr4Var.y;
                        if (tr4Var.r && VoIPService.getSharedInstance() != null) {
                            tr4Var.r = false;
                            tr4Var.s = true;
                            fragmentContextView3.P = false;
                            gl.e3(tr4Var.w, 90L);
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
        accessibilityNodeInfo.setText(ue6.M0(this.y.P ? 2131742869 : 2131742932, null));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FragmentContextView fragmentContextView = this.y;
        int i = fragmentContextView.U;
        if (i != 3 && i != 1) {
            return super.onTouchEvent(motionEvent);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        sr4 sr4Var = this.w;
        sr4 sr4Var2 = this.x;
        if (sharedInstance == null) {
            gl.r(sr4Var2);
            gl.r(sr4Var);
            this.r = false;
            this.s = false;
            return true;
        }
        if (motionEvent.getAction() == 0 && sharedInstance.isMicMute()) {
            gl.e3(sr4Var2, 300L);
            this.r = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            gl.r(sr4Var);
            if (this.r) {
                gl.r(sr4Var2);
                this.r = false;
            } else if (this.s) {
                fragmentContextView.P = true;
                if (fragmentContextView.E.K(15)) {
                    boolean z = fragmentContextView.P;
                    t69 t69Var = fragmentContextView.E;
                    if (z) {
                        t69Var.H(0);
                    } else {
                        t69Var.H(14);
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
                etb.E0().c(true);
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

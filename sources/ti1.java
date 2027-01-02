// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ti1 extends p39 {
    public final /* synthetic */ byte r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ti1(byte b, Context context, Object obj) {
        super(context);
        this.r = b;
        this.s = obj;
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case 0:
                super.invalidate();
                ((xi1) obj).f.invalidate();
                break;
            case 1:
            case 2:
            default:
                super.invalidate();
                break;
            case 3:
                super.invalidate();
                ((zb5) obj).invalidate();
                break;
            case 4:
                super.invalidate();
                ((ue5) obj).e.invalidate();
                break;
            case 5:
                super.invalidate();
                ((bi6) obj).h.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (!((be2) obj).F1) {
                    accessibilityNodeInfo.setText(md6.M0(2131754745, null));
                    break;
                } else {
                    accessibilityNodeInfo.setText(md6.M0(2131754746, null));
                    break;
                }
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(Button.class.getName());
                vb5 vb5Var = (vb5) obj;
                byte b2 = vb5Var.y3;
                accessibilityNodeInfo.setEnabled(b2 == 0 || b2 == 1);
                if (vb5Var.y3 == 1) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, md6.M0(2131742639, null)));
                    break;
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.r) {
            case 2:
                vb5 vb5Var = (vb5) this.s;
                m95 m95Var = vb5Var.p4;
                ArrayList arrayList = vb5Var.R3;
                if (motionEvent.getAction() == 0 && vb5Var.y3 == 0 && vb5Var.S2 != null) {
                    pm.i3(m95Var, 300L);
                    vb5Var.J3 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (vb5Var.J3) {
                        pm.r(m95Var);
                        vb5Var.J3 = false;
                    } else if (vb5Var.K3) {
                        pm.r(vb5Var.o4);
                        vb5Var.D1(0, true);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(true, true, false);
                            try {
                                vb5Var.u1.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        arrayList.clear();
                        arrayList.addAll(vb5Var.Q3);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((uc5) arrayList.get(i)).j(true);
                        }
                        vb5Var.K3 = false;
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        super.onTouchEvent(obtain);
                        obtain.recycle();
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case 0:
                super.invalidate(i, i2, i3, i4);
                ((xi1) obj).f.invalidate();
                break;
            case 4:
                super.invalidate(i, i2, i3, i4);
                ((ue5) obj).e.invalidate();
                break;
            case 5:
                super.invalidate(i, i2, i3, i4);
                ((bi6) obj).h.invalidate();
                break;
            default:
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}

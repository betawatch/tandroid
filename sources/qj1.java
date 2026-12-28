// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qj1 extends sa9 {
    public final /* synthetic */ byte r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qj1(byte b, Context context, Object obj) {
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
                ((uj1) obj).f.invalidate();
                break;
            case 1:
            case 2:
            default:
                super.invalidate();
                break;
            case 3:
                super.invalidate();
                ((qg5) obj).invalidate();
                break;
            case 4:
                super.invalidate();
                ((nj5) obj).e.invalidate();
                break;
            case 5:
                super.invalidate();
                ((bn6) obj).h.invalidate();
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
                if (!((hg2) obj).F1) {
                    accessibilityNodeInfo.setText(ki6.M0(2131754745, null));
                    break;
                } else {
                    accessibilityNodeInfo.setText(ki6.M0(2131754746, null));
                    break;
                }
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(Button.class.getName());
                mg5 mg5Var = (mg5) obj;
                byte b2 = mg5Var.y3;
                accessibilityNodeInfo.setEnabled(b2 == 0 || b2 == 1);
                if (mg5Var.y3 == 1) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(2131742738, null)));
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
                mg5 mg5Var = (mg5) this.s;
                ae5 ae5Var = mg5Var.p4;
                ArrayList arrayList = mg5Var.R3;
                if (motionEvent.getAction() == 0 && mg5Var.y3 == 0 && mg5Var.S2 != null) {
                    nm.i3(ae5Var, 300L);
                    mg5Var.J3 = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (mg5Var.J3) {
                        nm.r(ae5Var);
                        mg5Var.J3 = false;
                    } else if (mg5Var.K3) {
                        nm.r(mg5Var.o4);
                        mg5Var.D1(0, true);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setMicMute(true, true, false);
                            try {
                                mg5Var.u1.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        arrayList.clear();
                        arrayList.addAll(mg5Var.Q3);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((lh5) arrayList.get(i)).j(true);
                        }
                        mg5Var.K3 = false;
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
                ((uj1) obj).f.invalidate();
                break;
            case 4:
                super.invalidate(i, i2, i3, i4);
                ((nj5) obj).e.invalidate();
                break;
            case 5:
                super.invalidate(i, i2, i3, i4);
                ((bn6) obj).h.invalidate();
                break;
            default:
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}

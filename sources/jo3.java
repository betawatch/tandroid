// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jo3 extends z12 {
    public final /* synthetic */ byte C0 = 4;
    public final /* synthetic */ Object D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo3(zz9 zz9Var, Context context, krd krdVar) {
        super(R.drawable.send_plane_24, krdVar, context, true);
        this.D0 = zz9Var;
    }

    @Override // z12
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((ey9) this.D0).q0();
            default:
                return super.b();
        }
    }

    @Override // z12
    public final boolean f() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 2:
                if (((ey9) obj).P0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((zz9) obj).d0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // z12
    public final int getFillColor() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 1:
                int i = ord.ig;
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return ord.u0(ord.M5, ((bxa) obj).K0);
            default:
                return super.getFillColor();
        }
    }

    @Override // z12
    public final boolean j() {
        switch (this.C0) {
            case 0:
            case 1:
            case 4:
                return true;
            case 2:
            case 3:
            default:
                return super.j();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.C0) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(qo6.G(((zp3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo3(ey9 ey9Var, Context context, int i, krd krdVar) {
        super(i, krdVar, context, true);
        this.D0 = ey9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo3(bxa bxaVar, Context context, krd krdVar) {
        super(R.drawable.send_plane_24, krdVar, context, false);
        this.D0 = bxaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo3(zp3 zp3Var, Context context, krd krdVar) {
        super(R.drawable.send_plane_24, krdVar, context, false);
        this.D0 = zp3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo3(PhotoViewer photoViewer, Context context, krd krdVar) {
        super(R.drawable.send_plane_24, krdVar, context, false);
        this.D0 = photoViewer;
    }
}

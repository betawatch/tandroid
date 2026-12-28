// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ll3 extends e02 {
    public final /* synthetic */ byte C0 = 1;
    public final /* synthetic */ Object D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll3(rq9 rq9Var, Context context, wie wieVar) {
        super(R.drawable.send_plane_24, wieVar, context, true);
        this.D0 = rq9Var;
    }

    @Override // e02
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((xo9) this.D0).q0();
            default:
                return super.b();
        }
    }

    @Override // e02
    public final boolean f() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 2:
                if (((xo9) obj).P0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((rq9) obj).d0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // e02
    public final int getFillColor() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 1:
                int i = aje.ig;
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return aje.u0(aje.M5, ((rma) obj).K0);
            default:
                return super.getFillColor();
        }
    }

    @Override // e02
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
                accessibilityNodeInfo.setText(ki6.G(((zm3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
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
    public ll3(xo9 xo9Var, Context context, int i, wie wieVar) {
        super(i, wieVar, context, true);
        this.D0 = xo9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll3(rma rmaVar, Context context, wie wieVar) {
        super(R.drawable.send_plane_24, wieVar, context, false);
        this.D0 = rmaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll3(zm3 zm3Var, Context context, wie wieVar) {
        super(R.drawable.send_plane_24, wieVar, context, false);
        this.D0 = zm3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll3(PhotoViewer photoViewer, Context context, wie wieVar) {
        super(R.drawable.send_plane_24, wieVar, context, false);
        this.D0 = photoViewer;
    }
}

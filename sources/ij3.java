// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ij3 extends pz1 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij3(mn9 mn9Var, Context context, ysb ysbVar) {
        super(R.drawable.send_plane_24, ysbVar, context, true);
        this.A0 = mn9Var;
    }

    @Override // pz1
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((ql9) this.A0).h0();
            default:
                return super.b();
        }
    }

    @Override // pz1
    public final boolean d() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 2:
                if (((ql9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((mn9) obj).a0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // pz1
    public final int getFillColor() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 1:
                int i = ctb.qg;
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return ctb.v0(ctb.S5, ((ija) obj).H0);
            default:
                return super.getFillColor();
        }
    }

    @Override // pz1
    public final boolean j() {
        switch (this.z0) {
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
        switch (this.z0) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(ve6.G(((yk3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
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
    public ij3(ql9 ql9Var, Context context, int i, ysb ysbVar) {
        super(i, ysbVar, context, true);
        this.A0 = ql9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij3(ija ijaVar, Context context, ysb ysbVar) {
        super(R.drawable.send_plane_24, ysbVar, context, false);
        this.A0 = ijaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij3(yk3 yk3Var, Context context, ysb ysbVar) {
        super(R.drawable.send_plane_24, ysbVar, context, false);
        this.A0 = yk3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij3(PhotoViewer photoViewer, Context context, ysb ysbVar) {
        super(R.drawable.send_plane_24, ysbVar, context, false);
        this.A0 = photoViewer;
    }
}

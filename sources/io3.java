// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class io3 extends y12 {
    public final /* synthetic */ byte C0 = 4;
    public final /* synthetic */ Object D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io3(zy9 zy9Var, Context context, bqd bqdVar) {
        super(R.drawable.send_plane_24, bqdVar, context, true);
        this.D0 = zy9Var;
    }

    @Override // y12
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((fx9) this.D0).q0();
            default:
                return super.b();
        }
    }

    @Override // y12
    public final boolean f() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 2:
                if (((fx9) obj).P0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((zy9) obj).d0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // y12
    public final int getFillColor() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 1:
                int i = fqd.ig;
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return fqd.u0(fqd.M5, ((bwa) obj).K0);
            default:
                return super.getFillColor();
        }
    }

    @Override // y12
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
                accessibilityNodeInfo.setText(oo6.G(((yp3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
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
    public io3(fx9 fx9Var, Context context, int i, bqd bqdVar) {
        super(i, bqdVar, context, true);
        this.D0 = fx9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io3(bwa bwaVar, Context context, bqd bqdVar) {
        super(R.drawable.send_plane_24, bqdVar, context, false);
        this.D0 = bwaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io3(yp3 yp3Var, Context context, bqd bqdVar) {
        super(R.drawable.send_plane_24, bqdVar, context, false);
        this.D0 = yp3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io3(PhotoViewer photoViewer, Context context, bqd bqdVar) {
        super(R.drawable.send_plane_24, bqdVar, context, false);
        this.D0 = photoViewer;
    }
}

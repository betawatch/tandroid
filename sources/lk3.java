// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lk3 extends l02 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk3(oq9 oq9Var, Context context, iwb iwbVar) {
        super(R.drawable.send_plane_24, iwbVar, context, true);
        this.A0 = oq9Var;
    }

    @Override // l02
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((so9) this.A0).i0();
            default:
                return super.b();
        }
    }

    @Override // l02
    public final boolean f() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 2:
                if (((so9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((oq9) obj).a0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // l02
    public final int getFillColor() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 1:
                int i = nwb.og;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return nwb.w0(nwb.S5, ((nma) obj).H0);
            default:
                return super.getFillColor();
        }
    }

    @Override // l02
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
                accessibilityNodeInfo.setText(kh6.G(((bm3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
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
    public lk3(so9 so9Var, Context context, int i, iwb iwbVar) {
        super(i, iwbVar, context, true);
        this.A0 = so9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk3(nma nmaVar, Context context, iwb iwbVar) {
        super(R.drawable.send_plane_24, iwbVar, context, false);
        this.A0 = nmaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk3(bm3 bm3Var, Context context, iwb iwbVar) {
        super(R.drawable.send_plane_24, iwbVar, context, false);
        this.A0 = bm3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk3(PhotoViewer photoViewer, Context context, iwb iwbVar) {
        super(R.drawable.send_plane_24, iwbVar, context, false);
        this.A0 = photoViewer;
    }
}

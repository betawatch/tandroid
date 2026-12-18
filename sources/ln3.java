// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ln3 extends j12 {
    public final /* synthetic */ byte C0 = 0;
    public final /* synthetic */ Object D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln3(py9 py9Var, Context context, f6c f6cVar) {
        super(R.drawable.send_plane_24, f6cVar, context, true);
        this.D0 = py9Var;
    }

    @Override // j12
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((tw9) this.D0).p0();
            default:
                return super.b();
        }
    }

    @Override // j12
    public final boolean e() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 2:
                if (((tw9) obj).P0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((py9) obj).d0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // j12
    public final int getFillColor() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 1:
                int i = j6c.ig;
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((PhotoViewer) obj).x0(i);
            case 4:
                return j6c.u0(j6c.M5, ((tva) obj).K0);
            default:
                return super.getFillColor();
        }
    }

    @Override // j12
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
                accessibilityNodeInfo.setText(on6.G(((bp3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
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
    public ln3(tw9 tw9Var, Context context, int i, f6c f6cVar) {
        super(i, f6cVar, context, true);
        this.D0 = tw9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln3(tva tvaVar, Context context, f6c f6cVar) {
        super(R.drawable.send_plane_24, f6cVar, context, false);
        this.D0 = tvaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln3(bp3 bp3Var, Context context, f6c f6cVar) {
        super(R.drawable.send_plane_24, f6cVar, context, false);
        this.D0 = bp3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln3(PhotoViewer photoViewer, Context context, f6c f6cVar) {
        super(R.drawable.send_plane_24, f6cVar, context, false);
        this.D0 = photoViewer;
    }
}

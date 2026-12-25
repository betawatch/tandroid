// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oo3 extends e22 {
    public final /* synthetic */ byte C0 = 0;
    public final /* synthetic */ Object D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo3(fz9 fz9Var, Context context, z6c z6cVar) {
        super(R.drawable.send_plane_24, z6cVar, context, true);
        this.D0 = fz9Var;
    }

    @Override // e22
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((kx9) this.D0).p0();
            default:
                return super.b();
        }
    }

    @Override // e22
    public final boolean f() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 2:
                if (((kx9) obj).P0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((fz9) obj).d0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // e22
    public final int getFillColor() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 1:
                int i = d7c.ig;
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return d7c.u0(d7c.M5, ((jwa) obj).K0);
            default:
                return super.getFillColor();
        }
    }

    @Override // e22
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
                accessibilityNodeInfo.setText(uo6.G(((eq3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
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
    public oo3(kx9 kx9Var, Context context, int i, z6c z6cVar) {
        super(i, z6cVar, context, true);
        this.D0 = kx9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo3(jwa jwaVar, Context context, z6c z6cVar) {
        super(R.drawable.send_plane_24, z6cVar, context, false);
        this.D0 = jwaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo3(eq3 eq3Var, Context context, z6c z6cVar) {
        super(R.drawable.send_plane_24, z6cVar, context, false);
        this.D0 = eq3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo3(PhotoViewer photoViewer, Context context, z6c z6cVar) {
        super(R.drawable.send_plane_24, z6cVar, context, false);
        this.D0 = photoViewer;
    }
}

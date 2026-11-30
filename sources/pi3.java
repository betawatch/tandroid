// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pi3 extends ez1 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(jm9 jm9Var, Context context, trb trbVar) {
        super(R.drawable.send_plane_24, trbVar, context, true);
        this.A0 = jm9Var;
    }

    @Override // ez1
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((nk9) this.A0).h0();
            default:
                return super.b();
        }
    }

    @Override // ez1
    public final boolean d() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 2:
                if (((nk9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((jm9) obj).a0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ez1
    public final int getFillColor() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 1:
                int i = xrb.qg;
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return xrb.v0(xrb.S5, ((dia) obj).J0);
            default:
                return super.getFillColor();
        }
    }

    @Override // ez1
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
                accessibilityNodeInfo.setText(xd6.G(((gk3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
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
    public pi3(nk9 nk9Var, Context context, int i, trb trbVar) {
        super(i, trbVar, context, true);
        this.A0 = nk9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(dia diaVar, Context context, trb trbVar) {
        super(R.drawable.send_plane_24, trbVar, context, false);
        this.A0 = diaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(gk3 gk3Var, Context context, trb trbVar) {
        super(R.drawable.send_plane_24, trbVar, context, false);
        this.A0 = gk3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(PhotoViewer photoViewer, Context context, trb trbVar) {
        super(R.drawable.send_plane_24, trbVar, context, false);
        this.A0 = photoViewer;
    }
}

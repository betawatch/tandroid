// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ml3 extends f02 {
    public final /* synthetic */ byte C0 = 0;
    public final /* synthetic */ Object D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml3(ks9 ks9Var, Context context, ule uleVar) {
        super(R.drawable.send_plane_24, uleVar, context, true);
        this.D0 = ks9Var;
    }

    @Override // f02
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((qq9) this.D0).q0();
            default:
                return super.b();
        }
    }

    @Override // f02
    public final boolean f() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 2:
                if (((qq9) obj).P0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((ks9) obj).d0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // f02
    public final int getFillColor() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 1:
                int i = yle.ig;
                Drawable[] drawableArr = PhotoViewer.m9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return yle.u0(yle.M5, ((noa) obj).K0);
            default:
                return super.getFillColor();
        }
    }

    @Override // f02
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
                accessibilityNodeInfo.setText(fj6.G(((an3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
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
    public ml3(qq9 qq9Var, Context context, int i, ule uleVar) {
        super(i, uleVar, context, true);
        this.D0 = qq9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml3(noa noaVar, Context context, ule uleVar) {
        super(R.drawable.send_plane_24, uleVar, context, false);
        this.D0 = noaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml3(an3 an3Var, Context context, ule uleVar) {
        super(R.drawable.send_plane_24, uleVar, context, false);
        this.D0 = an3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml3(PhotoViewer photoViewer, Context context, ule uleVar) {
        super(R.drawable.send_plane_24, uleVar, context, false);
        this.D0 = photoViewer;
    }
}

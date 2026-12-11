// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kk3 extends i02 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(hq9 hq9Var, Context context, ewb ewbVar) {
        super(R.drawable.send_plane_24, ewbVar, context, true);
        this.A0 = hq9Var;
    }

    @Override // i02
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((ko9) this.A0).j0();
            default:
                return super.b();
        }
    }

    @Override // i02
    public final boolean f() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 2:
                if (((ko9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((hq9) obj).a0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // i02
    public final int getFillColor() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 1:
                int i = jwb.og;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return jwb.w0(jwb.S5, ((gma) obj).H0);
            default:
                return super.getFillColor();
        }
    }

    @Override // i02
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
                accessibilityNodeInfo.setText(jh6.G(((am3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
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
    public kk3(ko9 ko9Var, Context context, int i, ewb ewbVar) {
        super(i, ewbVar, context, true);
        this.A0 = ko9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(gma gmaVar, Context context, ewb ewbVar) {
        super(R.drawable.send_plane_24, ewbVar, context, false);
        this.A0 = gmaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(am3 am3Var, Context context, ewb ewbVar) {
        super(R.drawable.send_plane_24, ewbVar, context, false);
        this.A0 = am3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(PhotoViewer photoViewer, Context context, ewb ewbVar) {
        super(R.drawable.send_plane_24, ewbVar, context, false);
        this.A0 = photoViewer;
    }
}

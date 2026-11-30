// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mi3 extends ez1 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi3(cl9 cl9Var, Context context, kqb kqbVar) {
        super(R.drawable.send_plane_24, kqbVar, context, true);
        this.A0 = cl9Var;
    }

    @Override // ez1
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((gj9) this.A0).g0();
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
                if (((gj9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((cl9) obj).a0 || this.w > 0) {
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
                int i = pqb.qg;
                Drawable[] drawableArr = PhotoViewer.d9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return pqb.v0(pqb.S5, ((xga) obj).J0);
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
                accessibilityNodeInfo.setText(sc6.G(((dk3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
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
    public mi3(gj9 gj9Var, Context context, int i, kqb kqbVar) {
        super(i, kqbVar, context, true);
        this.A0 = gj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi3(xga xgaVar, Context context, kqb kqbVar) {
        super(R.drawable.send_plane_24, kqbVar, context, false);
        this.A0 = xgaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi3(dk3 dk3Var, Context context, kqb kqbVar) {
        super(R.drawable.send_plane_24, kqbVar, context, false);
        this.A0 = dk3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi3(PhotoViewer photoViewer, Context context, kqb kqbVar) {
        super(R.drawable.send_plane_24, kqbVar, context, false);
        this.A0 = photoViewer;
    }
}

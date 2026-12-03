// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ck3 extends d02 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck3(co9 co9Var, Context context, stb stbVar) {
        super(R.drawable.send_plane_24, stbVar, context, true);
        this.A0 = co9Var;
    }

    @Override // d02
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((hm9) this.A0).i0();
            default:
                return super.b();
        }
    }

    @Override // d02
    public final boolean d() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 2:
                if (((hm9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((co9) obj).a0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // d02
    public final int getFillColor() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 1:
                int i = wtb.qg;
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return wtb.v0(wtb.S5, ((zja) obj).H0);
            default:
                return super.getFillColor();
        }
    }

    @Override // d02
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
                accessibilityNodeInfo.setText(qf6.G(((sl3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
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
    public ck3(hm9 hm9Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context, true);
        this.A0 = hm9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck3(zja zjaVar, Context context, stb stbVar) {
        super(R.drawable.send_plane_24, stbVar, context, false);
        this.A0 = zjaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck3(sl3 sl3Var, Context context, stb stbVar) {
        super(R.drawable.send_plane_24, stbVar, context, false);
        this.A0 = sl3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck3(PhotoViewer photoViewer, Context context, stb stbVar) {
        super(R.drawable.send_plane_24, stbVar, context, false);
        this.A0 = photoViewer;
    }
}

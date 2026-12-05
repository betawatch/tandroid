// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bk3 extends c02 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk3(ip9 ip9Var, Context context, hvb hvbVar) {
        super(R.drawable.send_plane_24, hvbVar, context, true);
        this.A0 = ip9Var;
    }

    @Override // c02
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((nn9) this.A0).i0();
            default:
                return super.b();
        }
    }

    @Override // c02
    public final boolean d() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 2:
                if (((nn9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((ip9) obj).a0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // c02
    public final int getFillColor() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 1:
                int i = lvb.qg;
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return lvb.v0(lvb.S5, ((fla) obj).H0);
            default:
                return super.getFillColor();
        }
    }

    @Override // c02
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
                accessibilityNodeInfo.setText(ag6.G(((rl3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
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
    public bk3(nn9 nn9Var, Context context, int i, hvb hvbVar) {
        super(i, hvbVar, context, true);
        this.A0 = nn9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk3(fla flaVar, Context context, hvb hvbVar) {
        super(R.drawable.send_plane_24, hvbVar, context, false);
        this.A0 = flaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk3(rl3 rl3Var, Context context, hvb hvbVar) {
        super(R.drawable.send_plane_24, hvbVar, context, false);
        this.A0 = rl3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk3(PhotoViewer photoViewer, Context context, hvb hvbVar) {
        super(R.drawable.send_plane_24, hvbVar, context, false);
        this.A0 = photoViewer;
    }
}

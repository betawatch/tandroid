// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class si3 extends oy1 {
    public final /* synthetic */ byte C0 = 2;
    public final /* synthetic */ Object D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si3(si9 si9Var, Context context, ave aveVar) {
        super(R.drawable.send_plane_24, aveVar, context, true);
        this.D0 = si9Var;
    }

    @Override // oy1
    public final boolean b() {
        switch (this.C0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((ch9) this.D0).p0();
            default:
                return super.b();
        }
    }

    @Override // oy1
    public final boolean f() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 2:
                if (((ch9) obj).P0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((si9) obj).d0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // oy1
    public final int getFillColor() {
        byte b = this.C0;
        Object obj = this.D0;
        switch (b) {
            case 1:
                int i = eve.ig;
                Drawable[] drawableArr = PhotoViewer.m9;
                return ((PhotoViewer) obj).z0(i);
            case 4:
                return eve.u0(eve.M5, ((lda) obj).K0);
            default:
                return super.getFillColor();
        }
    }

    @Override // oy1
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
                accessibilityNodeInfo.setText(md6.G(((dk3) this.D0).N2.size(), "AccDescrShareInChats", new Object[0]));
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
    public si3(ch9 ch9Var, Context context, int i, ave aveVar) {
        super(i, aveVar, context, true);
        this.D0 = ch9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si3(lda ldaVar, Context context, ave aveVar) {
        super(R.drawable.send_plane_24, aveVar, context, false);
        this.D0 = ldaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si3(dk3 dk3Var, Context context, ave aveVar) {
        super(R.drawable.send_plane_24, aveVar, context, false);
        this.D0 = dk3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si3(PhotoViewer photoViewer, Context context, ave aveVar) {
        super(R.drawable.send_plane_24, aveVar, context, false);
        this.D0 = photoViewer;
    }
}

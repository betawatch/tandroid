// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u11 extends v11 {
    public static final List c = Arrays.asList(new u11(2), new u11(3), new u11(4), new u11(1), new u11(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ u11(byte b) {
        this.b = b;
    }

    public static u11 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (u11) list.get(i);
        }
        qj4.l("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // v11
    public final float a() {
        return 1.0f;
    }

    @Override // v11
    public final int d() {
        switch (this.b) {
            case 0:
                return R.drawable.photo_arrowshape;
            case 1:
                return R.drawable.msg_msgbubble;
            case 2:
                return R.drawable.photo_circle;
            case 3:
                return R.drawable.photo_rectangle;
            default:
                return R.drawable.photo_star;
        }
    }

    @Override // v11
    public final String h(int i) {
        if (i == 0 || i == 1) {
            return "shape";
        }
        if (i != 2) {
            return null;
        }
        return "brush";
    }

    public final int l() {
        switch (this.b) {
            case 0:
                return R.drawable.photo_arrowshape;
            case 1:
                return R.drawable.msg_msgbubble2;
            case 2:
                return R.drawable.photo_circle_fill;
            case 3:
                return R.drawable.photo_rectangle_fill;
            default:
                return R.drawable.photo_star_fill;
        }
    }

    public final String m() {
        switch (this.b) {
            case 0:
                return nd6.M0(2131747371, null);
            case 1:
                return nd6.M0(2131747369, null);
            case 2:
                return nd6.M0(2131747368, null);
            case 3:
                return nd6.M0(2131747357, null);
            default:
                return nd6.M0(2131747356, null);
        }
    }

    public final int n() {
        switch (this.b) {
            case 0:
                return 4;
            case 1:
                return 3;
            case 2:
                return 0;
            case 3:
                return 1;
            default:
                return 2;
        }
    }
}

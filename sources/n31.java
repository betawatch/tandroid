// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n31 extends o31 {
    public static final List c = Arrays.asList(new n31(2), new n31(3), new n31(4), new n31(1), new n31(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ n31(byte b) {
        this.b = b;
    }

    public static n31 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (n31) list.get(i);
        }
        we5.l("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // o31
    public final float a() {
        return 1.0f;
    }

    @Override // o31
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

    @Override // o31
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
                return oo6.M0(2131747241, null);
            case 1:
                return oo6.M0(2131747239, null);
            case 2:
                return oo6.M0(2131747238, null);
            case 3:
                return oo6.M0(2131747227, null);
            default:
                return oo6.M0(2131747226, null);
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

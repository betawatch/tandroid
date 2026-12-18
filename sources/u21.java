// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u21 extends v21 {
    public static final List c = Arrays.asList(new u21(2), new u21(3), new u21(4), new u21(1), new u21(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ u21(byte b) {
        this.b = b;
    }

    public static u21 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (u21) list.get(i);
        }
        wd5.k("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // v21
    public final float a() {
        return 1.0f;
    }

    @Override // v21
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

    @Override // v21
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
                return on6.M0(2131747282, null);
            case 1:
                return on6.M0(2131747280, null);
            case 2:
                return on6.M0(2131747279, null);
            case 3:
                return on6.M0(2131747268, null);
            default:
                return on6.M0(2131747267, null);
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

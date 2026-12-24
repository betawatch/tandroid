// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u31 extends v31 {
    public static final List c = Arrays.asList(new u31(2), new u31(3), new u31(4), new u31(1), new u31(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ u31(byte b) {
        this.b = b;
    }

    public static u31 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (u31) list.get(i);
        }
        ff5.k("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // v31
    public final float a() {
        return 1.0f;
    }

    @Override // v31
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

    @Override // v31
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
                return xo6.M0(2131747238, null);
            case 1:
                return xo6.M0(2131747236, null);
            case 2:
                return xo6.M0(2131747235, null);
            case 3:
                return xo6.M0(2131747224, null);
            default:
                return xo6.M0(2131747223, null);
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

// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v01 extends w01 {
    public static final List c = Arrays.asList(new v01(2), new v01(3), new v01(4), new v01(1), new v01(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ v01(byte b) {
        this.b = b;
    }

    public static v01 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (v01) list.get(i);
        }
        d85.i("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // w01
    public final float a() {
        return 1.0f;
    }

    @Override // w01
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

    @Override // w01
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
                return xd6.M0(2131747395, null);
            case 1:
                return xd6.M0(2131747393, null);
            case 2:
                return xd6.M0(2131747392, null);
            case 3:
                return xd6.M0(2131747381, null);
            default:
                return xd6.M0(2131747380, null);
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

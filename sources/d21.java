// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d21 extends e21 {
    public static final List c = Arrays.asList(new d21(2), new d21(3), new d21(4), new d21(1), new d21(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ d21(byte b) {
        this.b = b;
    }

    public static d21 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (d21) list.get(i);
        }
        j95.k("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // e21
    public final float a() {
        return 1.0f;
    }

    @Override // e21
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

    @Override // e21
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
                return ki6.M0(2131747318, null);
            case 1:
                return ki6.M0(2131747316, null);
            case 2:
                return ki6.M0(2131747315, null);
            case 3:
                return ki6.M0(2131747304, null);
            default:
                return ki6.M0(2131747303, null);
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

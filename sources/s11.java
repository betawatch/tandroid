// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class s11 extends t11 {
    public static final List c = Arrays.asList(new s11(2), new s11(3), new s11(4), new s11(1), new s11(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ s11(byte b) {
        this.b = b;
    }

    public static s11 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (s11) list.get(i);
        }
        v95.i("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // t11
    public final float a() {
        return 1.0f;
    }

    @Override // t11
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

    @Override // t11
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
                return pf6.M0(2131747390, null);
            case 1:
                return pf6.M0(2131747388, null);
            case 2:
                return pf6.M0(2131747387, null);
            case 3:
                return pf6.M0(2131747376, null);
            default:
                return pf6.M0(2131747375, null);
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

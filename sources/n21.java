// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n21 extends o21 {
    public static final List c = Arrays.asList(new n21(2), new n21(3), new n21(4), new n21(1), new n21(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ n21(byte b) {
        this.b = b;
    }

    public static n21 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (n21) list.get(i);
        }
        wa5.l("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // o21
    public final float a() {
        return 1.0f;
    }

    @Override // o21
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

    @Override // o21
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
                return fj6.M0(2131747208, null);
            case 1:
                return fj6.M0(2131747206, null);
            case 2:
                return fj6.M0(2131747205, null);
            case 3:
                return fj6.M0(2131747194, null);
            default:
                return fj6.M0(2131747193, null);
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

// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o31 extends p31 {
    public static final List c = Arrays.asList(new o31(2), new o31(3), new o31(4), new o31(1), new o31(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ o31(byte b) {
        this.b = b;
    }

    public static o31 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (o31) list.get(i);
        }
        ye5.l("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // p31
    public final float a() {
        return 1.0f;
    }

    @Override // p31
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

    @Override // p31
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
                return qo6.M0(2131747241, null);
            case 1:
                return qo6.M0(2131747239, null);
            case 2:
                return qo6.M0(2131747238, null);
            case 3:
                return qo6.M0(2131747227, null);
            default:
                return qo6.M0(2131747226, null);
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

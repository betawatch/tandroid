// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class a21 extends b21 {
    public static final List c = Arrays.asList(new a21(2), new a21(3), new a21(4), new a21(1), new a21(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ a21(byte b) {
        this.b = b;
    }

    public static a21 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (a21) list.get(i);
        }
        ad5.j("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // b21
    public final float a() {
        return 1.0f;
    }

    @Override // b21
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

    @Override // b21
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
                return wi6.M0(2131747269, null);
            case 1:
                return wi6.M0(2131747267, null);
            case 2:
                return wi6.M0(2131747266, null);
            case 3:
                return wi6.M0(2131747255, null);
            default:
                return wi6.M0(2131747254, null);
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

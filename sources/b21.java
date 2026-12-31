// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b21 extends c21 {
    public static final List c = Arrays.asList(new b21(2), new b21(3), new b21(4), new b21(1), new b21(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ b21(byte b) {
        this.b = b;
    }

    public static b21 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (b21) list.get(i);
        }
        c85.l("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // c21
    public final float a() {
        return 1.0f;
    }

    @Override // c21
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

    @Override // c21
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
                return rf6.M0(2131747208, null);
            case 1:
                return rf6.M0(2131747206, null);
            case 2:
                return rf6.M0(2131747205, null);
            case 3:
                return rf6.M0(2131747194, null);
            default:
                return rf6.M0(2131747193, null);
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

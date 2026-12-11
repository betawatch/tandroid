// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        pb5.k("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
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
                return jh6.M0(2131747334, null);
            case 1:
                return jh6.M0(2131747332, null);
            case 2:
                return jh6.M0(2131747331, null);
            case 3:
                return jh6.M0(2131747320, null);
            default:
                return jh6.M0(2131747319, null);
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

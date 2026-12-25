// default package

import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s31 extends t31 {
    public static final List c = Arrays.asList(new s31(2), new s31(3), new s31(4), new s31(1), new s31(0));
    public final /* synthetic */ byte b;

    public /* synthetic */ s31(byte b) {
        this.b = b;
    }

    public static s31 o(int i) {
        List list = c;
        if (i >= 0 && i <= list.size()) {
            return (s31) list.get(i);
        }
        bf5.k("Shape type must be in range from 0 to ", list.size() - 1, ", but got ", i);
        return null;
    }

    @Override // t31
    public final float a() {
        return 1.0f;
    }

    @Override // t31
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

    @Override // t31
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
                return uo6.M0(2131747241, null);
            case 1:
                return uo6.M0(2131747239, null);
            case 2:
                return uo6.M0(2131747238, null);
            case 3:
                return uo6.M0(2131747227, null);
            default:
                return uo6.M0(2131747226, null);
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

// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hu1 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gu1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(gu1 gu1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = gu1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = gu1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = gu1Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        byte b = this.b;
        gu1 gu1Var = this.c;
        switch (b) {
            case 0:
                ((bc7) obj).e = f;
                View view = gu1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((bc7) obj).g = f;
                View view2 = gu1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((bc7) obj).f = f;
                View view3 = gu1Var.c.R.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((bc7) obj).e);
            case 1:
                return Float.valueOf(((bc7) obj).g);
            default:
                return Float.valueOf(((bc7) obj).f);
        }
    }
}

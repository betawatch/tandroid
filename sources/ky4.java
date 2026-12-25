// default package

import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FragmentContextView b;

    public /* synthetic */ ky4(FragmentContextView fragmentContextView, byte b) {
        this.a = b;
        this.b = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        FragmentContextView fragmentContextView = this.b;
        switch (b) {
            case 0:
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.R.g = 0.0f;
                fragmentContextView.P.invalidate();
                break;
            default:
                float[] fArr2 = FragmentContextView.Z0;
                fragmentContextView.o(true);
                break;
        }
    }
}

// default package

import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class my4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FragmentContextView b;

    public /* synthetic */ my4(FragmentContextView fragmentContextView, byte b) {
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

// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class de6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Surface b;
    public final /* synthetic */ SurfaceTexture c;

    public /* synthetic */ de6(Surface surface, SurfaceTexture surfaceTexture, byte b) {
        this.a = b;
        this.b = surface;
        this.c = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        SurfaceTexture surfaceTexture = this.c;
        Surface surface = this.b;
        switch (b) {
            case 0:
                if (surface != null) {
                    surface.release();
                }
                surfaceTexture.release();
                break;
            case 1:
                if (surface != null) {
                    surface.release();
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 2:
                if (surface != null) {
                    surface.release();
                }
                surfaceTexture.release();
                break;
            case 3:
                pl.e3(new de6(surface, surfaceTexture, (byte) 4));
                break;
            default:
                if (surface != null) {
                    surface.release();
                }
                surfaceTexture.release();
                break;
        }
    }
}

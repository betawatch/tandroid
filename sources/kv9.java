// default package

import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kv9 implements iv9 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public SurfaceTextureHelper b;
    public Surface c;

    public kv9() {
        EglBase eglBase = VideoCapturerDevice.getEglBase();
        SurfaceTextureHelper create = SurfaceTextureHelper.create("RtmpStreamTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
        this.b = create;
        if (create != null) {
            this.c = new Surface(this.b.getSurfaceTexture());
            this.b.startListening(new d01(this, (byte) 1));
        }
    }

    @Override // iv9
    public final void a(int i, int i2) {
        SurfaceTextureHelper surfaceTextureHelper = this.b;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.setTextureSize(i, i2);
            this.b.setFrameRotation(0);
        }
    }

    @Override // iv9
    public final boolean b() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            VideoSink videoSink = (VideoSink) it.next();
            if (!(videoSink instanceof VoIPService.ProxyVideoSink) || !((VoIPService.ProxyVideoSink) videoSink).isUnused()) {
                return true;
            }
        }
        return false;
    }

    @Override // iv9
    public final Surface getSurface() {
        return this.c;
    }
}

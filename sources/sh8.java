// default package

import android.media.MediaExtractor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.camera.Size;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class sh8 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ PhotoViewer d;

    public sh8(PhotoViewer photoViewer, String str, long j, int i) {
        this.d = photoViewer;
        this.a = str;
        this.b = j;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.D8 == this) {
            int B = MediaController.B(this.a);
            int[] iArr = new int[11];
            AnimatedFileNative.d(this.a, iArr, this.b);
            boolean z = false;
            this.d.q8 = (iArr[0] == 0 || ((iArr[10] != 0) && iArr[9] == 0)) ? false : true;
            PhotoViewer photoViewer = this.d;
            if (B == -1) {
                B = iArr[3];
            }
            photoViewer.m8 = B;
            photoViewer.n8 = B;
            if (this.d.q8) {
                PhotoViewer photoViewer2 = this.d;
                int i = iArr[1];
                photoViewer2.i8 = i;
                photoViewer2.k8 = i;
                PhotoViewer photoViewer3 = this.d;
                int i2 = iArr[2];
                photoViewer3.j8 = i2;
                photoViewer3.l8 = i2;
                PhotoViewer photoViewer4 = this.d;
                int max = Math.max(photoViewer4.i8, this.d.j8);
                if (max > 1280) {
                    photoViewer4.f8 = 4;
                } else if (max > 854) {
                    photoViewer4.f8 = 3;
                } else if (max > 640) {
                    photoViewer4.f8 = 2;
                } else {
                    photoViewer4.f8 = 1;
                }
                PhotoViewer photoViewer5 = this.d;
                int i3 = this.c;
                if (i3 == -1) {
                    i3 = photoViewer5.E1();
                }
                photoViewer5.e8 = i3;
                PhotoViewer photoViewer6 = this.d;
                if (photoViewer6.m8 != 0 && photoViewer6.d2 != 1) {
                    Size h = photoViewer6.h();
                    if (h.getWidth() == photoViewer6.i8 && h.getHeight() == photoViewer6.j8) {
                        MediaController.r(h.getWidth(), h.getHeight(), photoViewer6.n8, false);
                    } else {
                        MediaController.r(h.getWidth(), h.getHeight(), MediaController.S(photoViewer6.j8, photoViewer6.i8, photoViewer6.n8, h.getHeight(), h.getWidth()), false);
                    }
                }
                PhotoViewer photoViewer7 = this.d;
                String str = this.a;
                MediaExtractor mediaExtractor = new MediaExtractor();
                try {
                    try {
                        mediaExtractor.setDataSource(str);
                        int s = MediaController.s(mediaExtractor, false);
                        if (s >= 0) {
                            if (mediaExtractor.getTrackFormat(s).getString("mime").equals("video/avc")) {
                                z = true;
                            }
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    mediaExtractor.release();
                    photoViewer7.r8 = z;
                } catch (Throwable th) {
                    mediaExtractor.release();
                    throw th;
                }
            }
            if (this.d.D8 != this) {
                return;
            }
            ol.d3(new bb8(this, this, iArr, (byte) 6));
        }
    }
}

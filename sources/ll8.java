// default package

import android.media.MediaExtractor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.camera.Size;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ll8 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ PhotoViewer d;

    public ll8(PhotoViewer photoViewer, String str, long j, int i) {
        this.d = photoViewer;
        this.a = str;
        this.b = j;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.E8 == this) {
            int B = MediaController.B(this.a);
            int[] iArr = new int[11];
            AnimatedFileNative.d(this.a, iArr, this.b);
            boolean z = false;
            this.d.r8 = (iArr[0] == 0 || ((iArr[10] != 0) && iArr[9] == 0)) ? false : true;
            PhotoViewer photoViewer = this.d;
            if (B == -1) {
                B = iArr[3];
            }
            photoViewer.n8 = B;
            photoViewer.o8 = B;
            if (this.d.r8) {
                PhotoViewer photoViewer2 = this.d;
                int i = iArr[1];
                photoViewer2.j8 = i;
                photoViewer2.l8 = i;
                PhotoViewer photoViewer3 = this.d;
                int i2 = iArr[2];
                photoViewer3.k8 = i2;
                photoViewer3.m8 = i2;
                PhotoViewer photoViewer4 = this.d;
                int max = Math.max(photoViewer4.j8, this.d.k8);
                if (max > 1280) {
                    photoViewer4.g8 = 4;
                } else if (max > 854) {
                    photoViewer4.g8 = 3;
                } else if (max > 640) {
                    photoViewer4.g8 = 2;
                } else {
                    photoViewer4.g8 = 1;
                }
                PhotoViewer photoViewer5 = this.d;
                int i3 = this.c;
                if (i3 == -1) {
                    i3 = photoViewer5.E1();
                }
                photoViewer5.f8 = i3;
                PhotoViewer photoViewer6 = this.d;
                if (photoViewer6.n8 != 0 && photoViewer6.d2 != 1) {
                    Size h = photoViewer6.h();
                    if (h.getWidth() == photoViewer6.j8 && h.getHeight() == photoViewer6.k8) {
                        MediaController.r(h.getWidth(), h.getHeight(), photoViewer6.o8, false);
                    } else {
                        MediaController.r(h.getWidth(), h.getHeight(), MediaController.O(photoViewer6.k8, photoViewer6.j8, photoViewer6.o8, h.getHeight(), h.getWidth()), false);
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
                        cg4.g(e, true);
                    }
                    mediaExtractor.release();
                    photoViewer7.s8 = z;
                } catch (Throwable th) {
                    mediaExtractor.release();
                    throw th;
                }
            }
            if (this.d.E8 != this) {
                return;
            }
            bm.f3(new xa8(this, this, iArr, (byte) 10));
        }
    }
}

// default package

import android.media.MediaExtractor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.camera.Size;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cf8 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ PhotoViewer d;

    public cf8(PhotoViewer photoViewer, String str, long j, int i) {
        this.d = photoViewer;
        this.a = str;
        this.b = j;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.L8 == this) {
            int B = MediaController.B(this.a);
            int[] iArr = new int[11];
            AnimatedFileNative.d(this.a, iArr, this.b);
            boolean z = false;
            this.d.y8 = (iArr[0] == 0 || ((iArr[10] != 0) && iArr[9] == 0)) ? false : true;
            PhotoViewer photoViewer = this.d;
            if (B == -1) {
                B = iArr[3];
            }
            photoViewer.u8 = B;
            photoViewer.v8 = B;
            if (this.d.y8) {
                PhotoViewer photoViewer2 = this.d;
                int i = iArr[1];
                photoViewer2.q8 = i;
                photoViewer2.s8 = i;
                PhotoViewer photoViewer3 = this.d;
                int i2 = iArr[2];
                photoViewer3.r8 = i2;
                photoViewer3.t8 = i2;
                PhotoViewer photoViewer4 = this.d;
                int max = Math.max(photoViewer4.q8, this.d.r8);
                if (max > 1280) {
                    photoViewer4.n8 = 4;
                } else if (max > 854) {
                    photoViewer4.n8 = 3;
                } else if (max > 640) {
                    photoViewer4.n8 = 2;
                } else {
                    photoViewer4.n8 = 1;
                }
                PhotoViewer photoViewer5 = this.d;
                int i3 = this.c;
                if (i3 == -1) {
                    i3 = photoViewer5.F1();
                }
                photoViewer5.m8 = i3;
                PhotoViewer photoViewer6 = this.d;
                if (photoViewer6.u8 != 0 && photoViewer6.g2 != 1) {
                    Size h = photoViewer6.h();
                    if (h.getWidth() == photoViewer6.q8 && h.getHeight() == photoViewer6.r8) {
                        MediaController.q(h.getWidth(), h.getHeight(), photoViewer6.v8, false);
                    } else {
                        MediaController.q(h.getWidth(), h.getHeight(), MediaController.O(photoViewer6.r8, photoViewer6.q8, photoViewer6.v8, h.getHeight(), h.getWidth()), false);
                    }
                }
                PhotoViewer photoViewer7 = this.d;
                String str = this.a;
                MediaExtractor mediaExtractor = new MediaExtractor();
                try {
                    try {
                        mediaExtractor.setDataSource(str);
                        int r = MediaController.r(mediaExtractor, false);
                        if (r >= 0) {
                            if (mediaExtractor.getTrackFormat(r).getString("mime").equals("video/avc")) {
                                z = true;
                            }
                        }
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                    mediaExtractor.release();
                    photoViewer7.z8 = z;
                } catch (Throwable th) {
                    mediaExtractor.release();
                    throw th;
                }
            }
            if (this.d.L8 != this) {
                return;
            }
            pm.h3(new uv7(this, this, iArr, (byte) 19));
        }
    }
}

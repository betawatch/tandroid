// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class u2c {
    public long a;
    public volatile long b;
    public int c;
    public volatile int f;
    public volatile int g;
    public final boolean h;
    public boolean i;
    public long j;
    private Path m;
    public final /* synthetic */ w2c n;
    public final ArrayList d = new ArrayList();
    public boolean k = false;
    public final Paint l = new Paint(3);
    public MediaMetadataRetriever e = new MediaMetadataRetriever();

    public u2c(w2c w2cVar, boolean z, final String str, final int i, final int i2, final Long l, final long j, final long j2, final long j3, final Runnable runnable) {
        this.n = w2cVar;
        this.h = z;
        Utilities.i.b(new Runnable() { // from class: s2c
            /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                int i3;
                int i4;
                int i5;
                u2c u2cVar = u2c.this;
                String str2 = str;
                Long l2 = l;
                long j4 = j2;
                long j5 = j3;
                int i6 = i2;
                long j6 = j;
                int i7 = i;
                Runnable runnable2 = runnable;
                long maxScrollDuration = u2cVar.n.getMaxScrollDuration();
                try {
                    u2cVar.e.setDataSource(str2);
                    String extractMetadata = u2cVar.e.extractMetadata(9);
                    if (extractMetadata != null) {
                        maxScrollDuration = Long.parseLong(extractMetadata);
                        u2cVar.a = maxScrollDuration;
                    }
                    String extractMetadata2 = u2cVar.e.extractMetadata(18);
                    i5 = extractMetadata2 != null ? Integer.parseInt(extractMetadata2) : 0;
                    try {
                        String extractMetadata3 = u2cVar.e.extractMetadata(19);
                        r16 = extractMetadata3 != null ? Integer.parseInt(extractMetadata3) : 0;
                        String extractMetadata4 = u2cVar.e.extractMetadata(24);
                        if (extractMetadata4 != null) {
                            int parseInt = Integer.parseInt(extractMetadata4);
                            if (parseInt == 90 || parseInt == 270) {
                                int i8 = r16;
                                r16 = i5;
                                i5 = i8;
                            }
                        }
                        i4 = r16;
                    } catch (Exception e) {
                        e = e;
                        int i9 = r16;
                        r16 = i5;
                        i3 = i9;
                        u2cVar.e = null;
                        cg4.g(e, true);
                        i4 = i3;
                        i5 = r16;
                        if (l2 != null) {
                        }
                        if (j4 != -1) {
                            maxScrollDuration = j5 - j4;
                        }
                        float i10 = Utilities.i((i5 != 0 || i4 == 0) ? 1.0f : i5 / i4, 1.3333334f, 0.5625f);
                        u2cVar.g = Math.max(1, i6);
                        u2cVar.f = Math.max(1, (int) Math.ceil(i6 * i10));
                        int ceil = (int) Math.ceil(((Math.max(maxScrollDuration, j6) / j6) * i7) / u2cVar.f);
                        u2cVar.c = ceil;
                        u2cVar.b = (long) (maxScrollDuration / ceil);
                        u2cVar.j = -u2cVar.b;
                        if (j4 != -1) {
                        }
                        u2cVar.b();
                        bm.f3(runnable2);
                    }
                } catch (Exception e2) {
                    e = e2;
                    i3 = 0;
                }
                if (l2 != null) {
                    maxScrollDuration = l2.longValue();
                    u2cVar.a = maxScrollDuration;
                }
                if (j4 != -1 && j5 != -1) {
                    maxScrollDuration = j5 - j4;
                }
                float i102 = Utilities.i((i5 != 0 || i4 == 0) ? 1.0f : i5 / i4, 1.3333334f, 0.5625f);
                u2cVar.g = Math.max(1, i6);
                u2cVar.f = Math.max(1, (int) Math.ceil(i6 * i102));
                int ceil2 = (int) Math.ceil(((Math.max(maxScrollDuration, j6) / j6) * i7) / u2cVar.f);
                u2cVar.c = ceil2;
                u2cVar.b = (long) (maxScrollDuration / ceil2);
                u2cVar.j = -u2cVar.b;
                if (j4 != -1) {
                    u2cVar.j = j4 - u2cVar.b;
                }
                u2cVar.b();
                bm.f3(runnable2);
            }
        });
    }

    public final void a() {
        this.i = true;
        Utilities.i.a(new wrb(this, (byte) 14));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Bitmap bitmap = ((t2c) obj).a;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.d.clear();
        MediaMetadataRetriever mediaMetadataRetriever = this.e;
        if (mediaMetadataRetriever != null) {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e) {
                this.e = null;
                cg4.g(e, true);
            }
        }
    }

    public final void b() {
        if (this.k || this.e == null || this.d.size() >= this.c) {
            return;
        }
        this.k = true;
        this.j += this.b;
        byte b = 14;
        Utilities.i.a(new wrb(this, b));
        Utilities.i.b(new wrb(this, b));
    }

    public final void c() {
        MediaMetadataRetriever mediaMetadataRetriever = this.e;
        if (mediaMetadataRetriever == null) {
            return;
        }
        Bitmap bitmap = null;
        try {
            bitmap = mediaMetadataRetriever.getFrameAtTime(this.j * 1000, 2);
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(this.f, this.g, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                float max = Math.max(this.f / bitmap.getWidth(), this.g / bitmap.getHeight());
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                Rect rect2 = new Rect((int) ((createBitmap.getWidth() - (bitmap.getWidth() * max)) / 2.0f), (int) ((createBitmap.getHeight() - (bitmap.getHeight() * max)) / 2.0f), (int) (((bitmap.getWidth() * max) + createBitmap.getWidth()) / 2.0f), (int) (((bitmap.getHeight() * max) + createBitmap.getHeight()) / 2.0f));
                if (this.h) {
                    Path path = this.m;
                    if (path == null) {
                        path = new Path();
                        this.m = path;
                    }
                    path.rewind();
                    this.m.addCircle(this.f / 2.0f, this.g / 2.0f, Math.min(this.f, this.g) / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.m);
                }
                canvas.drawBitmap(bitmap, rect, rect2, this.l);
                bitmap.recycle();
                bitmap = createBitmap;
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        bm.f3(new cpb((Object) this, (Object) bitmap, (byte) 9));
    }
}

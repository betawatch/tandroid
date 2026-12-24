// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class k5c {
    public long a;
    public volatile long b;
    public int c;
    public volatile int f;
    public volatile int g;
    public final boolean h;
    public final String i;
    public final long j;
    public a5c k;
    public boolean l;
    public long m;
    private Path p;
    public final /* synthetic */ m5c q;
    public final ArrayList d = new ArrayList();
    public boolean n = false;
    public final Paint o = new Paint(3);
    public MediaMetadataRetriever e = new MediaMetadataRetriever();

    public k5c(m5c m5cVar, boolean z, final String str, final int i, final int i2, final Long l, final long j, final long j2, final long j3, final Runnable runnable) {
        this.q = m5cVar;
        this.h = z;
        this.i = str;
        this.j = j2;
        Utilities.i.b(new Runnable() { // from class: i5c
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
                k5c k5cVar = k5c.this;
                String str2 = str;
                Long l2 = l;
                long j4 = j2;
                long j5 = j3;
                int i6 = i2;
                long j6 = j;
                int i7 = i;
                Runnable runnable2 = runnable;
                long maxScrollDuration = k5cVar.q.getMaxScrollDuration();
                try {
                    k5cVar.e.setDataSource(str2);
                    String extractMetadata = k5cVar.e.extractMetadata(9);
                    if (extractMetadata != null) {
                        maxScrollDuration = Long.parseLong(extractMetadata);
                        k5cVar.a = maxScrollDuration;
                    }
                    String extractMetadata2 = k5cVar.e.extractMetadata(18);
                    i5 = extractMetadata2 != null ? Integer.parseInt(extractMetadata2) : 0;
                    try {
                        String extractMetadata3 = k5cVar.e.extractMetadata(19);
                        r16 = extractMetadata3 != null ? Integer.parseInt(extractMetadata3) : 0;
                        String extractMetadata4 = k5cVar.e.extractMetadata(24);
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
                        k5cVar.e = null;
                        zf4.g(e, true);
                        i4 = i3;
                        i5 = r16;
                        if (l2 != null) {
                        }
                        if (j4 != -1) {
                            maxScrollDuration = j5 - j4;
                        }
                        float i10 = Utilities.i((i5 != 0 || i4 == 0) ? 1.0f : i5 / i4, 1.3333334f, 0.5625f);
                        k5cVar.g = Math.max(1, i6);
                        k5cVar.f = Math.max(1, (int) Math.ceil(i6 * i10));
                        int ceil = (int) Math.ceil(((Math.max(maxScrollDuration, j6) / j6) * i7) / k5cVar.f);
                        k5cVar.c = ceil;
                        k5cVar.b = (long) (maxScrollDuration / ceil);
                        k5cVar.m = -k5cVar.b;
                        if (j4 != -1) {
                        }
                        k5cVar.b();
                        bm.g3(runnable2);
                    }
                } catch (Exception e2) {
                    e = e2;
                    i3 = 0;
                }
                if (l2 != null) {
                    maxScrollDuration = l2.longValue();
                    k5cVar.a = maxScrollDuration;
                }
                if (j4 != -1 && j5 != -1) {
                    maxScrollDuration = j5 - j4;
                }
                float i102 = Utilities.i((i5 != 0 || i4 == 0) ? 1.0f : i5 / i4, 1.3333334f, 0.5625f);
                k5cVar.g = Math.max(1, i6);
                k5cVar.f = Math.max(1, (int) Math.ceil(i6 * i102));
                int ceil2 = (int) Math.ceil(((Math.max(maxScrollDuration, j6) / j6) * i7) / k5cVar.f);
                k5cVar.c = ceil2;
                k5cVar.b = (long) (maxScrollDuration / ceil2);
                k5cVar.m = -k5cVar.b;
                if (j4 != -1) {
                    k5cVar.m = j4 - k5cVar.b;
                }
                k5cVar.b();
                bm.g3(runnable2);
            }
        });
    }

    public final void a() {
        this.l = true;
        a5c a5cVar = this.k;
        if (a5cVar != null) {
            a5cVar.g();
            this.k = null;
        }
        Utilities.i.a(new h5c(this, (byte) 1));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Bitmap bitmap = ((j5c) obj).a;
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
                zf4.g(e, true);
            }
        }
    }

    public final void b() {
        if (this.n || this.e == null || this.d.size() >= this.c) {
            return;
        }
        this.n = true;
        this.m += this.b;
        Utilities.i.a(new h5c(this, (byte) 0));
        Utilities.i.b(new h5c(this, (byte) 0));
    }

    public final void c() {
        MediaMetadataRetriever mediaMetadataRetriever = this.e;
        if (mediaMetadataRetriever == null) {
            return;
        }
        Bitmap bitmap = null;
        try {
            bitmap = mediaMetadataRetriever.getFrameAtTime(this.m * 1000, 2);
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(this.f, this.g, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                float max = Math.max(this.f / bitmap.getWidth(), this.g / bitmap.getHeight());
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                Rect rect2 = new Rect((int) ((createBitmap.getWidth() - (bitmap.getWidth() * max)) / 2.0f), (int) ((createBitmap.getHeight() - (bitmap.getHeight() * max)) / 2.0f), (int) (((bitmap.getWidth() * max) + createBitmap.getWidth()) / 2.0f), (int) (((bitmap.getHeight() * max) + createBitmap.getHeight()) / 2.0f));
                if (this.h) {
                    Path path = this.p;
                    if (path == null) {
                        path = new Path();
                        this.p = path;
                    }
                    path.rewind();
                    this.p.addCircle(this.f / 2.0f, this.g / 2.0f, Math.min(this.f, this.g) / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.p);
                }
                canvas.drawBitmap(bitmap, rect, rect2, this.o);
                bitmap.recycle();
                bitmap = createBitmap;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        bm.g3(new ijb((Object) this, (Object) bitmap, (byte) 20));
    }
}

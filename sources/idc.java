// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class idc {
    public long a;
    public volatile long b;
    public int c;
    public volatile int f;
    public volatile int g;
    public final boolean h;
    public final String i;
    public final long j;
    public ycc k;
    public boolean l;
    public long m;
    private Path p;
    public final /* synthetic */ kdc q;
    public final ArrayList d = new ArrayList();
    public boolean n = false;
    public final Paint o = new Paint(3);
    public MediaMetadataRetriever e = new MediaMetadataRetriever();

    public idc(kdc kdcVar, boolean z, final String str, final int i, final int i2, final Long l, final long j, final long j2, final long j3, final Runnable runnable) {
        this.q = kdcVar;
        this.h = z;
        this.i = str;
        this.j = j2;
        Utilities.i.b(new Runnable() { // from class: gdc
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
                idc idcVar = idc.this;
                String str2 = str;
                Long l2 = l;
                long j4 = j2;
                long j5 = j3;
                int i6 = i2;
                long j6 = j;
                int i7 = i;
                Runnable runnable2 = runnable;
                long maxScrollDuration = idcVar.q.getMaxScrollDuration();
                try {
                    idcVar.e.setDataSource(str2);
                    String extractMetadata = idcVar.e.extractMetadata(9);
                    if (extractMetadata != null) {
                        maxScrollDuration = Long.parseLong(extractMetadata);
                        idcVar.a = maxScrollDuration;
                    }
                    String extractMetadata2 = idcVar.e.extractMetadata(18);
                    i5 = extractMetadata2 != null ? Integer.parseInt(extractMetadata2) : 0;
                    try {
                        String extractMetadata3 = idcVar.e.extractMetadata(19);
                        r16 = extractMetadata3 != null ? Integer.parseInt(extractMetadata3) : 0;
                        String extractMetadata4 = idcVar.e.extractMetadata(24);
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
                        idcVar.e = null;
                        tk4.g(e, true);
                        i4 = i3;
                        i5 = r16;
                        if (l2 != null) {
                        }
                        if (j4 != -1) {
                            maxScrollDuration = j5 - j4;
                        }
                        float i10 = Utilities.i((i5 != 0 || i4 == 0) ? 1.0f : i5 / i4, 1.3333334f, 0.5625f);
                        idcVar.g = Math.max(1, i6);
                        idcVar.f = Math.max(1, (int) Math.ceil(i6 * i10));
                        int ceil = (int) Math.ceil(((Math.max(maxScrollDuration, j6) / j6) * i7) / idcVar.f);
                        idcVar.c = ceil;
                        idcVar.b = (long) (maxScrollDuration / ceil);
                        idcVar.m = -idcVar.b;
                        if (j4 != -1) {
                        }
                        idcVar.b();
                        cn.g3(runnable2);
                    }
                } catch (Exception e2) {
                    e = e2;
                    i3 = 0;
                }
                if (l2 != null) {
                    maxScrollDuration = l2.longValue();
                    idcVar.a = maxScrollDuration;
                }
                if (j4 != -1 && j5 != -1) {
                    maxScrollDuration = j5 - j4;
                }
                float i102 = Utilities.i((i5 != 0 || i4 == 0) ? 1.0f : i5 / i4, 1.3333334f, 0.5625f);
                idcVar.g = Math.max(1, i6);
                idcVar.f = Math.max(1, (int) Math.ceil(i6 * i102));
                int ceil2 = (int) Math.ceil(((Math.max(maxScrollDuration, j6) / j6) * i7) / idcVar.f);
                idcVar.c = ceil2;
                idcVar.b = (long) (maxScrollDuration / ceil2);
                idcVar.m = -idcVar.b;
                if (j4 != -1) {
                    idcVar.m = j4 - idcVar.b;
                }
                idcVar.b();
                cn.g3(runnable2);
            }
        });
    }

    public final void a() {
        this.l = true;
        ycc yccVar = this.k;
        if (yccVar != null) {
            yccVar.g();
            this.k = null;
        }
        Utilities.i.a(new fdc(this, (byte) 1));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Bitmap bitmap = ((hdc) obj).a;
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
                tk4.g(e, true);
            }
        }
    }

    public final void b() {
        if (this.n || this.e == null || this.d.size() >= this.c) {
            return;
        }
        this.n = true;
        this.m += this.b;
        Utilities.i.a(new fdc(this, (byte) 0));
        Utilities.i.b(new fdc(this, (byte) 0));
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
            tk4.g(e, true);
        }
        cn.g3(new y9c((Object) this, (Object) bitmap, (byte) 4));
    }
}

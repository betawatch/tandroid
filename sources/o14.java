// default package

import android.hardware.DataSpace;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;
import android.media.metrics.MediaItemInfo;
import android.os.SystemClock;
import android.util.Size;
import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o14 {
    public static final SparseIntArray f;
    public static final SparseIntArray g;
    public static final SparseIntArray h;
    public static final SparseIntArray i;
    public final long a = SystemClock.elapsedRealtime();
    public final boolean b;
    public final boolean c;
    public final String d;
    public final n14 e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        g = sparseIntArray2;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        h = sparseIntArray3;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        i = sparseIntArray4;
        sparseIntArray.put(1000, 1);
        sparseIntArray.put(1001, 2);
        sparseIntArray.put(2000, 3);
        sparseIntArray.put(2001, 4);
        sparseIntArray.put(2002, 5);
        sparseIntArray.put(2003, 3);
        sparseIntArray.put(2004, 6);
        sparseIntArray.put(2005, 7);
        sparseIntArray.put(2006, 8);
        sparseIntArray.put(2007, 9);
        sparseIntArray.put(2008, 10);
        sparseIntArray.put(3001, 11);
        sparseIntArray.put(3002, 12);
        sparseIntArray.put(3003, 13);
        sparseIntArray.put(4001, 14);
        sparseIntArray.put(4002, 15);
        sparseIntArray.put(4003, 16);
        sparseIntArray.put(5001, 17);
        sparseIntArray.put(6001, 18);
        sparseIntArray.put(7001, 19);
        sparseIntArray.put(7002, 2);
        sparseIntArray2.put(-1, 0);
        sparseIntArray2.put(2, 131072);
        sparseIntArray2.put(1, 65536);
        sparseIntArray2.put(6, 393216);
        sparseIntArray3.put(-1, 0);
        sparseIntArray3.put(2, TLObject.FLAG_28);
        sparseIntArray3.put(1, TLObject.FLAG_27);
        sparseIntArray4.put(-1, 0);
        sparseIntArray4.put(1, TLObject.FLAG_22);
        sparseIntArray4.put(3, 12582912);
        sparseIntArray4.put(2, TLObject.FLAG_23);
        sparseIntArray4.put(10, 16777216);
        sparseIntArray4.put(6, 29360128);
        sparseIntArray4.put(7, 33554432);
    }

    public o14(n14 n14Var, String str, boolean z, boolean z2) {
        this.e = n14Var;
        this.d = str;
        this.b = z;
        this.c = z2;
    }

    public static long b(String str) {
        long j = ht7.i(str) ? 4L : 0L;
        if (ht7.m(str)) {
            j |= 2;
        }
        return ht7.k(str) ? j | 1 : j;
    }

    public static ArrayList c(up9 up9Var) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < up9Var.d; i2++) {
            re4 re4Var = (re4) up9Var.get(i2);
            MediaItemInfo.Builder a = m14.a();
            a.setClipDurationMillis(ufe.n0(re4Var.a));
            String str = re4Var.e;
            if (str != null) {
                a.addCodecName(str);
            }
            String str2 = re4Var.d;
            if (str2 != null) {
                a.addCodecName(str2);
            }
            bx4 bx4Var = re4Var.c;
            if (bx4Var != null) {
                String str3 = bx4Var.t;
                String str4 = bx4Var.s;
                if (str4 != null) {
                    a.setContainerMimeType(str4);
                }
                if (str3 != null) {
                    a.addSampleMimeType(str3);
                    a.addDataType(b(str3));
                }
                float f2 = bx4Var.F;
                if (f2 != -1.0f) {
                    a.setVideoFrameRate(f2);
                }
                int i3 = bx4Var.A;
                if (i3 == -1) {
                    i3 = -1;
                }
                int i4 = bx4Var.B;
                if (i4 == -1) {
                    i4 = -1;
                }
                a.setVideoSize(new Size(i3, i4));
                kq2 kq2Var = bx4Var.L;
                if (kq2Var != null) {
                    a.setVideoDataSpace(DataSpace.pack(g.get(kq2Var.a, 0), i.get(kq2Var.c, 0), h.get(kq2Var.b, 0)));
                }
            }
            bx4 bx4Var2 = re4Var.b;
            if (bx4Var2 != null) {
                String str5 = bx4Var2.t;
                if (str5 != null) {
                    a.addSampleMimeType(str5);
                    a.addDataType(b(str5));
                }
                int i5 = bx4Var2.N;
                if (i5 != -1) {
                    a.setAudioChannelCount(i5);
                }
                int i6 = bx4Var2.P;
                if (i6 != -1) {
                    a.setAudioSampleRateHz(i6);
                }
            }
            arrayList.add(a.build());
        }
        return arrayList;
    }

    public static MediaItemInfo d(se4 se4Var) {
        MediaItemInfo.Builder a = m14.a();
        long j = se4Var.a;
        String str = se4Var.n;
        String str2 = se4Var.g;
        if (j != -9223372036854775807L) {
            a.setDurationMillis(j);
        }
        if (str2 != null) {
            a.addSampleMimeType(str2);
            a.addDataType(b(str2));
        }
        if (str != null) {
            a.addSampleMimeType(str);
            a.addDataType(b(str));
        }
        int i2 = se4Var.d;
        if (i2 != -1) {
            a.setAudioChannelCount(i2);
        }
        int i3 = se4Var.e;
        if (i3 != -2147483647) {
            a.setAudioSampleRateHz(i3);
        }
        String str3 = se4Var.f;
        if (str3 != null) {
            a.addCodecName(str3);
        }
        String str4 = se4Var.m;
        if (str4 != null) {
            a.addCodecName(str4);
        }
        a.setVideoSampleCount(se4Var.l);
        int i4 = se4Var.k;
        if (i4 == -1) {
            i4 = -1;
        }
        int i5 = se4Var.j;
        a.setVideoSize(new Size(i4, i5 != -1 ? i5 : -1));
        kq2 kq2Var = se4Var.i;
        if (kq2Var != null) {
            a.setVideoDataSpace(DataSpace.pack(g.get(kq2Var.a, 0), i.get(kq2Var.c, 0), h.get(kq2Var.b, 0)));
        }
        return a.build();
    }

    public final EditingEndedEvent.Builder a(int i2) {
        EditingEndedEvent.Builder exporterName = new EditingEndedEvent.Builder(i2).setTimeSinceCreatedMillis(SystemClock.elapsedRealtime() - this.a).setExporterName("androidx.media3:media3-transformer:1.11.1");
        String str = this.d;
        if (str != null) {
            exporterName.setMuxerName(str);
        }
        return exporterName;
    }

    public final void e(int i2) {
        EditingSession editingSession;
        EditingEndedEvent.Builder a = a(2);
        if (i2 != -1) {
            a.setFinalProgressPercent(i2);
        }
        if (this.b) {
            a.addOperationType(8L);
        }
        if (this.c) {
            a.addOperationType(4L);
        }
        EditingEndedEvent build = a.build();
        n14 n14Var = this.e;
        if (!n14Var.b && (editingSession = n14Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            n14Var.b = true;
        }
        try {
            rw2.s(n14Var);
        } catch (Exception e) {
            flf.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void f(int i2, pe4 pe4Var, se4 se4Var) {
        EditingSession editingSession;
        EditingEndedEvent.Builder errorCode = a(3).setErrorCode(f.get(pe4Var.a, 1));
        if (i2 != -1) {
            errorCode.setFinalProgressPercent(i2);
        }
        h(errorCode, se4Var);
        ArrayList c = c(se4Var.q);
        for (int i3 = 0; i3 < c.size(); i3++) {
            errorCode.addInputMediaItemInfo((MediaItemInfo) c.get(i3));
        }
        errorCode.setOutputMediaItemInfo(d(se4Var));
        EditingEndedEvent build = errorCode.build();
        n14 n14Var = this.e;
        if (!n14Var.b && (editingSession = n14Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            n14Var.b = true;
        }
        try {
            rw2.s(n14Var);
        } catch (Exception e) {
            flf.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void g(se4 se4Var) {
        EditingSession editingSession;
        EditingEndedEvent.Builder finalProgressPercent = a(1).setFinalProgressPercent(100.0f);
        h(finalProgressPercent, se4Var);
        ArrayList c = c(se4Var.q);
        for (int i2 = 0; i2 < c.size(); i2++) {
            finalProgressPercent.addInputMediaItemInfo((MediaItemInfo) c.get(i2));
        }
        finalProgressPercent.setOutputMediaItemInfo(d(se4Var));
        EditingEndedEvent build = finalProgressPercent.build();
        n14 n14Var = this.e;
        if (!n14Var.b && (editingSession = n14Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            n14Var.b = true;
        }
        try {
            rw2.s(n14Var);
        } catch (Exception e) {
            flf.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void h(EditingEndedEvent.Builder builder, se4 se4Var) {
        up9 up9Var = se4Var.q;
        boolean a = hxg.a(up9Var, new r20((byte) 3));
        boolean a2 = hxg.a(up9Var, new r20((byte) 4));
        if (a) {
            if (se4Var.f != null) {
                builder.addOperationType(2L);
            } else {
                builder.addOperationType(32L);
            }
        }
        if (a2) {
            if (se4Var.m != null) {
                builder.addOperationType(1L);
            } else {
                builder.addOperationType(16L);
            }
        }
        if (this.b) {
            builder.addOperationType(8L);
        }
        if (this.c) {
            builder.addOperationType(4L);
        }
    }
}

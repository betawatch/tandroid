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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mv3 {
    public static final SparseIntArray f;
    public static final SparseIntArray g;
    public static final SparseIntArray h;
    public static final SparseIntArray i;
    public final long a = SystemClock.elapsedRealtime();
    public final boolean b;
    public final boolean c;
    public final String d;
    public final lv3 e;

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

    public mv3(lv3 lv3Var, String str, boolean z, boolean z2) {
        this.e = lv3Var;
        this.d = str;
        this.b = z;
        this.c = z2;
    }

    public static long b(String str) {
        long j = ch7.i(str) ? 4L : 0L;
        if (ch7.m(str)) {
            j |= 2;
        }
        return ch7.k(str) ? j | 1 : j;
    }

    public static ArrayList c(da9 da9Var) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < da9Var.d; i2++) {
            l74 l74Var = (l74) da9Var.get(i2);
            MediaItemInfo.Builder a = kv3.a();
            a.setClipDurationMillis(ojf.n0(l74Var.a));
            String str = l74Var.e;
            if (str != null) {
                a.addCodecName(str);
            }
            String str2 = l74Var.d;
            if (str2 != null) {
                a.addCodecName(str2);
            }
            wo4 wo4Var = l74Var.c;
            if (wo4Var != null) {
                String str3 = wo4Var.t;
                String str4 = wo4Var.s;
                if (str4 != null) {
                    a.setContainerMimeType(str4);
                }
                if (str3 != null) {
                    a.addSampleMimeType(str3);
                    a.addDataType(b(str3));
                }
                float f2 = wo4Var.F;
                if (f2 != -1.0f) {
                    a.setVideoFrameRate(f2);
                }
                int i3 = wo4Var.A;
                if (i3 == -1) {
                    i3 = -1;
                }
                int i4 = wo4Var.B;
                if (i4 == -1) {
                    i4 = -1;
                }
                a.setVideoSize(new Size(i3, i4));
                nl2 nl2Var = wo4Var.L;
                if (nl2Var != null) {
                    a.setVideoDataSpace(DataSpace.pack(g.get(nl2Var.a, 0), i.get(nl2Var.c, 0), h.get(nl2Var.b, 0)));
                }
            }
            wo4 wo4Var2 = l74Var.b;
            if (wo4Var2 != null) {
                String str5 = wo4Var2.t;
                if (str5 != null) {
                    a.addSampleMimeType(str5);
                    a.addDataType(b(str5));
                }
                int i5 = wo4Var2.N;
                if (i5 != -1) {
                    a.setAudioChannelCount(i5);
                }
                int i6 = wo4Var2.P;
                if (i6 != -1) {
                    a.setAudioSampleRateHz(i6);
                }
            }
            arrayList.add(a.build());
        }
        return arrayList;
    }

    public static MediaItemInfo d(m74 m74Var) {
        MediaItemInfo.Builder a = kv3.a();
        long j = m74Var.a;
        String str = m74Var.n;
        String str2 = m74Var.g;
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
        int i2 = m74Var.d;
        if (i2 != -1) {
            a.setAudioChannelCount(i2);
        }
        int i3 = m74Var.e;
        if (i3 != -2147483647) {
            a.setAudioSampleRateHz(i3);
        }
        String str3 = m74Var.f;
        if (str3 != null) {
            a.addCodecName(str3);
        }
        String str4 = m74Var.m;
        if (str4 != null) {
            a.addCodecName(str4);
        }
        a.setVideoSampleCount(m74Var.l);
        int i4 = m74Var.k;
        if (i4 == -1) {
            i4 = -1;
        }
        int i5 = m74Var.j;
        a.setVideoSize(new Size(i4, i5 != -1 ? i5 : -1));
        nl2 nl2Var = m74Var.i;
        if (nl2Var != null) {
            a.setVideoDataSpace(DataSpace.pack(g.get(nl2Var.a, 0), i.get(nl2Var.c, 0), h.get(nl2Var.b, 0)));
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
        lv3 lv3Var = this.e;
        if (!lv3Var.b && (editingSession = lv3Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            lv3Var.b = true;
        }
        try {
            sr2.r(lv3Var);
        } catch (Exception e) {
            dog.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void f(int i2, j74 j74Var, m74 m74Var) {
        EditingSession editingSession;
        EditingEndedEvent.Builder errorCode = a(3).setErrorCode(f.get(j74Var.a, 1));
        if (i2 != -1) {
            errorCode.setFinalProgressPercent(i2);
        }
        h(errorCode, m74Var);
        ArrayList c = c(m74Var.q);
        for (int i3 = 0; i3 < c.size(); i3++) {
            errorCode.addInputMediaItemInfo((MediaItemInfo) c.get(i3));
        }
        errorCode.setOutputMediaItemInfo(d(m74Var));
        EditingEndedEvent build = errorCode.build();
        lv3 lv3Var = this.e;
        if (!lv3Var.b && (editingSession = lv3Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            lv3Var.b = true;
        }
        try {
            sr2.r(lv3Var);
        } catch (Exception e) {
            dog.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void g(m74 m74Var) {
        EditingSession editingSession;
        EditingEndedEvent.Builder finalProgressPercent = a(1).setFinalProgressPercent(100.0f);
        h(finalProgressPercent, m74Var);
        ArrayList c = c(m74Var.q);
        for (int i2 = 0; i2 < c.size(); i2++) {
            finalProgressPercent.addInputMediaItemInfo((MediaItemInfo) c.get(i2));
        }
        finalProgressPercent.setOutputMediaItemInfo(d(m74Var));
        EditingEndedEvent build = finalProgressPercent.build();
        lv3 lv3Var = this.e;
        if (!lv3Var.b && (editingSession = lv3Var.a) != null) {
            editingSession.reportEditingEndedEvent(build);
            lv3Var.b = true;
        }
        try {
            sr2.r(lv3Var);
        } catch (Exception e) {
            dog.e("EditingMetricsCollector", "error while closing the metrics reporter", e);
        }
    }

    public final void h(EditingEndedEvent.Builder builder, m74 m74Var) {
        da9 da9Var = m74Var.q;
        boolean a = p1i.a(da9Var, new w10((byte) 3));
        boolean a2 = p1i.a(da9Var, new w10((byte) 4));
        if (a) {
            if (m74Var.f != null) {
                builder.addOperationType(2L);
            } else {
                builder.addOperationType(32L);
            }
        }
        if (a2) {
            if (m74Var.m != null) {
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

// default package

import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ pq7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 1:
                long j = ygc.h(((Integer) obj).intValue()).Z;
                long j2 = ygc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 2:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 3:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 4:
                int h1 = b68.h1((String) obj);
                int h12 = b68.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                return h1 > h12 ? 1 : 0;
            case 5:
                int h13 = b68.h1((String) obj);
                int h14 = b68.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                return h13 > h14 ? 1 : 0;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((u87) obj).f1() - ((u87) obj2).f1();
            case 7:
                float f = ((yn8) obj).a;
                float f2 = ((yn8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 8:
                return (int) ((((jr8) obj).a * 100.0f) - (((jr8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                int i = obj instanceof px8 ? ((px8) obj).g : obj instanceof ng7 ? ((ng7) obj).d : 0;
                int i2 = obj2 instanceof px8 ? ((px8) obj2).g : obj2 instanceof ng7 ? ((ng7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 11:
                int i3 = ProfileStoriesView.t0;
                return (int) (((s09) obj2).i - ((s09) obj).i);
            case 12:
                return Long.compare(((lka) obj).b, ((lka) obj2).b);
            case 13:
                return ((k69) obj).c - ((k69) obj2).c;
            case 14:
                return (int) (ha9.j((TLObject) obj) - ha9.j((TLObject) obj2));
            case 15:
                return Float.compare(((ic9) obj).a, ((ic9) obj2).a);
            case 16:
                return ((kp9) obj).d - ((kp9) obj2).d;
            case 17:
                return ((wy9) obj2).c() - ((wy9) obj).c();
            case 18:
                return ((wy9) obj).k - ((wy9) obj2).k;
            case 19:
                return ((wy9) obj2).c() - ((wy9) obj).c();
            case 20:
                int i4 = ((a1a) obj).b;
                int i5 = ((a1a) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 21:
                return pl.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i6 = ((g3a) obj).b.out_seq_no;
                int i7 = ((g3a) obj2).b.out_seq_no;
                if (i6 > i7) {
                    return 1;
                }
                return i6 < i7 ? -1 : 0;
            case 23:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 24:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair4.first).floatValue() > ((Float) pair3.first).floatValue() ? -1 : 0;
            case 25:
                return ((f90) ((a13) obj)).a.compareTo(((f90) ((a13) obj2)).a);
            case 26:
                long j3 = ygc.h(((Integer) obj).intValue()).Z;
                long j4 = ygc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 27:
                int i8 = ((oja) obj).c;
                int i9 = ((oja) obj2).c;
                if (i8 < i9) {
                    return 1;
                }
                return i8 > i9 ? -1 : 0;
            case 28:
                lka lkaVar = (lka) obj;
                lka lkaVar2 = (lka) obj2;
                lka lkaVar3 = mka.w1;
                long j5 = lkaVar3 == lkaVar ? -200000L : 0L;
                if (!lkaVar.d) {
                    j5 += 100000;
                }
                long j6 = lkaVar3 == lkaVar2 ? -200000L : 0L;
                if (!lkaVar2.d) {
                    j6 += 100000;
                }
                return Long.compare(lkaVar.b + j5, lkaVar2.b + j6);
            default:
                return ((tna) obj2).c - ((tna) obj).c;
        }
    }

    public /* synthetic */ pq7(Object obj, byte b) {
        this.a = b;
    }
}

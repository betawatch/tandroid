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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ oq7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 1:
                long j = xgc.h(((Integer) obj).intValue()).Z;
                long j2 = xgc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 2:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 3:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 4:
                int h1 = a68.h1((String) obj);
                int h12 = a68.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                return h1 > h12 ? 1 : 0;
            case 5:
                int h13 = a68.h1((String) obj);
                int h14 = a68.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                return h13 > h14 ? 1 : 0;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((s87) obj).e1() - ((s87) obj2).e1();
            case 7:
                float f = ((xn8) obj).a;
                float f2 = ((xn8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 8:
                return (int) ((((ir8) obj).a * 100.0f) - (((ir8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                int i = obj instanceof nx8 ? ((nx8) obj).g : obj instanceof lg7 ? ((lg7) obj).d : 0;
                int i2 = obj2 instanceof nx8 ? ((nx8) obj2).g : obj2 instanceof lg7 ? ((lg7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 11:
                int i3 = ProfileStoriesView.t0;
                return (int) (((r09) obj2).i - ((r09) obj).i);
            case 12:
                return Long.compare(((kka) obj).b, ((kka) obj2).b);
            case 13:
                return ((j69) obj).c - ((j69) obj2).c;
            case 14:
                return (int) (fa9.j((TLObject) obj) - fa9.j((TLObject) obj2));
            case 15:
                return Float.compare(((hc9) obj).a, ((hc9) obj2).a);
            case 16:
                return ((jp9) obj).d - ((jp9) obj2).d;
            case 17:
                return ((vy9) obj2).c() - ((vy9) obj).c();
            case 18:
                return ((vy9) obj).k - ((vy9) obj2).k;
            case 19:
                return ((vy9) obj2).c() - ((vy9) obj).c();
            case 20:
                int i4 = ((z0a) obj).b;
                int i5 = ((z0a) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 21:
                return ol.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i6 = ((f3a) obj).b.out_seq_no;
                int i7 = ((f3a) obj2).b.out_seq_no;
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
                return ((e90) ((z03) obj)).a.compareTo(((e90) ((z03) obj2)).a);
            case 26:
                long j3 = xgc.h(((Integer) obj).intValue()).Z;
                long j4 = xgc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 27:
                int i8 = ((nja) obj).c;
                int i9 = ((nja) obj2).c;
                if (i8 < i9) {
                    return 1;
                }
                return i8 > i9 ? -1 : 0;
            case 28:
                kka kkaVar = (kka) obj;
                kka kkaVar2 = (kka) obj2;
                kka kkaVar3 = lka.w1;
                long j5 = kkaVar3 == kkaVar ? -200000L : 0L;
                if (!kkaVar.d) {
                    j5 += 100000;
                }
                long j6 = kkaVar3 == kkaVar2 ? -200000L : 0L;
                if (!kkaVar2.d) {
                    j6 += 100000;
                }
                return Long.compare(kkaVar.b + j5, kkaVar2.b + j6);
            default:
                return ((sna) obj2).c - ((sna) obj).c;
        }
    }

    public /* synthetic */ oq7(Object obj, byte b) {
        this.a = b;
    }
}

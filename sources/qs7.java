// default package

import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ qs7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((db7) obj).f1(), ((db7) obj2).f1());
            case 1:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 2:
                long j = ilc.h(((Integer) obj).intValue()).Z;
                long j2 = ilc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 4:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 5:
                int i1 = u98.i1((String) obj);
                int i12 = u98.i1((String) obj2);
                if (i1 < i12) {
                    return -1;
                }
                return i1 > i12 ? 1 : 0;
            case 6:
                int i13 = u98.i1((String) obj);
                int i14 = u98.i1((String) obj2);
                if (i13 < i14) {
                    return -1;
                }
                return i13 > i14 ? 1 : 0;
            case 7:
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((db7) obj).f1() - ((db7) obj2).f1();
            case 8:
                float f = ((pr8) obj).a;
                float f2 = ((pr8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 9:
                return (int) ((((bv8) obj).a * 100.0f) - (((bv8) obj2).a * 100.0f));
            case 10:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 11:
                int i = obj instanceof l19 ? ((l19) obj).g : obj instanceof aj7 ? ((aj7) obj).d : 0;
                int i2 = obj2 instanceof l19 ? ((l19) obj2).g : obj2 instanceof aj7 ? ((aj7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 12:
                return Float.compare(((n39) obj).s, ((n39) obj2).s);
            case 13:
                int i3 = ProfileStoriesView.t0;
                return (int) (((q49) obj2).i - ((q49) obj).i);
            case 14:
                return Long.compare(((ioa) obj).b, ((ioa) obj2).b);
            case 15:
                return ((fa9) obj).c - ((fa9) obj2).c;
            case 16:
                return (int) (be9.j((TLObject) obj) - be9.j((TLObject) obj2));
            case 17:
                return Float.compare(((cg9) obj).a, ((cg9) obj2).a);
            case 18:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z = starGift.is_new;
                return z != starGift2.is_new ? !z ? 1 : -1 : Long.compare(starGift2.id, starGift.id);
            case 19:
                return ((ys9) obj).d - ((ys9) obj2).d;
            case 20:
                return ((m2a) obj2).c() - ((m2a) obj).c();
            case 21:
                return ((m2a) obj).k - ((m2a) obj2).k;
            case 22:
                return ((m2a) obj2).c() - ((m2a) obj).c();
            case 23:
                int i4 = ((q4a) obj).b;
                int i5 = ((q4a) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 24:
                return bm.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 25:
                int i6 = ((u6a) obj).b.out_seq_no;
                int i7 = ((u6a) obj2).b.out_seq_no;
                if (i6 > i7) {
                    return 1;
                }
                return i6 < i7 ? -1 : 0;
            case 26:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 27:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair4.first).floatValue() > ((Float) pair3.first).floatValue() ? -1 : 0;
            case 28:
                return ((q90) ((t13) obj)).a.compareTo(((q90) ((t13) obj2)).a);
            default:
                long j3 = ilc.h(((Integer) obj).intValue()).Z;
                long j4 = ilc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
        }
    }

    public /* synthetic */ qs7(Object obj, byte b) {
        this.a = b;
    }
}

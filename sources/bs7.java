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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bs7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ bs7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((pa7) obj).f1(), ((pa7) obj2).f1());
            case 1:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 2:
                long j = njc.h(((Integer) obj).intValue()).Z;
                long j2 = njc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 4:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 5:
                int h1 = w88.h1((String) obj);
                int h12 = w88.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                return h1 > h12 ? 1 : 0;
            case 6:
                int h13 = w88.h1((String) obj);
                int h14 = w88.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                return h13 > h14 ? 1 : 0;
            case 7:
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((pa7) obj).f1() - ((pa7) obj2).f1();
            case 8:
                float f = ((tq8) obj).a;
                float f2 = ((tq8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 9:
                return (int) ((((fu8) obj).a * 100.0f) - (((fu8) obj2).a * 100.0f));
            case 10:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 11:
                int i = obj instanceof n09 ? ((n09) obj).g : obj instanceof ki7 ? ((ki7) obj).d : 0;
                int i2 = obj2 instanceof n09 ? ((n09) obj2).g : obj2 instanceof ki7 ? ((ki7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 12:
                return Float.compare(((p29) obj).s, ((p29) obj2).s);
            case 13:
                int i3 = ProfileStoriesView.t0;
                return (int) (((t39) obj2).i - ((t39) obj).i);
            case 14:
                return Long.compare(((ana) obj).b, ((ana) obj2).b);
            case 15:
                return ((h99) obj).c - ((h99) obj2).c;
            case 16:
                return (int) (cd9.j((TLObject) obj) - cd9.j((TLObject) obj2));
            case 17:
                return Float.compare(((df9) obj).a, ((df9) obj2).a);
            case 18:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z = starGift.is_new;
                return z != starGift2.is_new ? !z ? 1 : -1 : Long.compare(starGift2.id, starGift.id);
            case 19:
                return ((ur9) obj).d - ((ur9) obj2).d;
            case 20:
                return ((j1a) obj2).c() - ((j1a) obj).c();
            case 21:
                return ((j1a) obj).k - ((j1a) obj2).k;
            case 22:
                return ((j1a) obj2).c() - ((j1a) obj).c();
            case 23:
                int i4 = ((n3a) obj).b;
                int i5 = ((n3a) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 24:
                return bm.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 25:
                int i6 = ((s5a) obj).b.out_seq_no;
                int i7 = ((s5a) obj2).b.out_seq_no;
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
                return ((p90) ((j13) obj)).a.compareTo(((p90) ((j13) obj2)).a);
            default:
                long j3 = njc.h(((Integer) obj).intValue()).Z;
                long j4 = njc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
        }
    }

    public /* synthetic */ bs7(Object obj, byte b) {
        this.a = b;
    }
}

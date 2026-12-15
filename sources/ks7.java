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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ks7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((xa7) obj).f1(), ((xa7) obj2).f1());
            case 1:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 2:
                long j = wkc.h(((Integer) obj).intValue()).Z;
                long j2 = wkc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 4:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 5:
                int i1 = o98.i1((String) obj);
                int i12 = o98.i1((String) obj2);
                if (i1 < i12) {
                    return -1;
                }
                return i1 > i12 ? 1 : 0;
            case 6:
                int i13 = o98.i1((String) obj);
                int i14 = o98.i1((String) obj2);
                if (i13 < i14) {
                    return -1;
                }
                return i13 > i14 ? 1 : 0;
            case 7:
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((xa7) obj).f1() - ((xa7) obj2).f1();
            case 8:
                float f = ((jr8) obj).a;
                float f2 = ((jr8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 9:
                return (int) ((((vu8) obj).a * 100.0f) - (((vu8) obj2).a * 100.0f));
            case 10:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 11:
                int i = obj instanceof f19 ? ((f19) obj).g : obj instanceof ui7 ? ((ui7) obj).d : 0;
                int i2 = obj2 instanceof f19 ? ((f19) obj2).g : obj2 instanceof ui7 ? ((ui7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 12:
                return Float.compare(((h39) obj).s, ((h39) obj2).s);
            case 13:
                int i3 = ProfileStoriesView.t0;
                return (int) (((k49) obj2).i - ((k49) obj).i);
            case 14:
                return Long.compare(((coa) obj).b, ((coa) obj2).b);
            case 15:
                return ((z99) obj).c - ((z99) obj2).c;
            case 16:
                return (int) (vd9.j((TLObject) obj) - vd9.j((TLObject) obj2));
            case 17:
                return Float.compare(((wf9) obj).a, ((wf9) obj2).a);
            case 18:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z = starGift.is_new;
                return z != starGift2.is_new ? !z ? 1 : -1 : Long.compare(starGift2.id, starGift.id);
            case 19:
                return ((ss9) obj).d - ((ss9) obj2).d;
            case 20:
                return ((g2a) obj2).c() - ((g2a) obj).c();
            case 21:
                return ((g2a) obj).k - ((g2a) obj2).k;
            case 22:
                return ((g2a) obj2).c() - ((g2a) obj).c();
            case 23:
                int i4 = ((k4a) obj).b;
                int i5 = ((k4a) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 24:
                return bm.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 25:
                int i6 = ((o6a) obj).b.out_seq_no;
                int i7 = ((o6a) obj2).b.out_seq_no;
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
                long j3 = wkc.h(((Integer) obj).intValue()).Z;
                long j4 = wkc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
        }
    }

    public /* synthetic */ ks7(Object obj, byte b) {
        this.a = b;
    }
}

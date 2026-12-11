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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class or7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ or7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((ca7) obj).f1(), ((ca7) obj2).f1());
            case 1:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 2:
                long j = djc.h(((Integer) obj).intValue()).Z;
                long j2 = djc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 4:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 5:
                int i1 = m88.i1((String) obj);
                int i12 = m88.i1((String) obj2);
                if (i1 < i12) {
                    return -1;
                }
                return i1 > i12 ? 1 : 0;
            case 6:
                int i13 = m88.i1((String) obj);
                int i14 = m88.i1((String) obj2);
                if (i13 < i14) {
                    return -1;
                }
                return i13 > i14 ? 1 : 0;
            case 7:
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((ca7) obj).f1() - ((ca7) obj2).f1();
            case 8:
                float f = ((jq8) obj).a;
                float f2 = ((jq8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 9:
                return (int) ((((vt8) obj).a * 100.0f) - (((vt8) obj2).a * 100.0f));
            case 10:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 11:
                int i = obj instanceof d09 ? ((d09) obj).g : obj instanceof xh7 ? ((xh7) obj).d : 0;
                int i2 = obj2 instanceof d09 ? ((d09) obj2).g : obj2 instanceof xh7 ? ((xh7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 12:
                return Float.compare(((e29) obj).s, ((e29) obj2).s);
            case 13:
                int i3 = ProfileStoriesView.t0;
                return (int) (((i39) obj2).i - ((i39) obj).i);
            case 14:
                return Long.compare(((tma) obj).b, ((tma) obj2).b);
            case 15:
                return ((y89) obj).c - ((y89) obj2).c;
            case 16:
                return (int) (tc9.j((TLObject) obj) - tc9.j((TLObject) obj2));
            case 17:
                return Float.compare(((ue9) obj).a, ((ue9) obj2).a);
            case 18:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z = starGift.is_new;
                return z != starGift2.is_new ? !z ? 1 : -1 : Long.compare(starGift2.id, starGift.id);
            case 19:
                return ((nr9) obj).d - ((nr9) obj2).d;
            case 20:
                return ((a1a) obj2).c() - ((a1a) obj).c();
            case 21:
                return ((a1a) obj).k - ((a1a) obj2).k;
            case 22:
                return ((a1a) obj2).c() - ((a1a) obj).c();
            case 23:
                int i4 = ((e3a) obj).b;
                int i5 = ((e3a) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 24:
                return am.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 25:
                int i6 = ((k5a) obj).b.out_seq_no;
                int i7 = ((k5a) obj2).b.out_seq_no;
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
                return ((p90) ((h13) obj)).a.compareTo(((p90) ((h13) obj2)).a);
            default:
                long j3 = djc.h(((Integer) obj).intValue()).Z;
                long j4 = djc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
        }
    }

    public /* synthetic */ or7(Object obj, byte b) {
        this.a = b;
    }
}

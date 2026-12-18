// default package

import android.graphics.drawable.Drawable;
import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ku7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ku7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((ikc) obj).getClass();
                ((ikc) obj2).getClass();
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                long j = ztc.h(((Integer) obj).intValue()).c0;
                long j2 = ztc.h(((Integer) obj2).intValue()).c0;
                if (j <= j2) {
                    if (j < j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                int p1 = lg8.p1((String) obj);
                int p12 = lg8.p1((String) obj2);
                if (p1 >= p12) {
                    if (p1 > p12) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 7:
                int p13 = lg8.p1((String) obj);
                int p14 = lg8.p1((String) obj2);
                if (p13 >= p14) {
                    if (p13 > p14) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 8:
                Drawable[] drawableArr = PhotoViewer.i9;
                break;
            case 9:
                float f = ((gy8) obj).a;
                float f2 = ((gy8) obj2).a;
                if (f <= f2) {
                    if (f < f2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                int i = obj instanceof d89 ? ((d89) obj).g : obj instanceof ro7 ? ((ro7) obj).d : 0;
                int i2 = obj2 instanceof d89 ? ((d89) obj2).g : obj2 instanceof ro7 ? ((ro7) obj2).d : 0;
                if (i >= i2) {
                    if (i > i2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 13:
                break;
            case 14:
                int i3 = ProfileStoriesView.w0;
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z = starGift.is_new;
                if (z == starGift2.is_new) {
                    break;
                } else if (!z) {
                    break;
                }
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
            case 26:
                int i4 = ((gca) obj).b;
                int i5 = ((gca) obj2).b;
                if (i4 >= i5) {
                    if (i4 > i5) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 27:
                break;
            case 28:
                int i6 = ((kea) obj).b.out_seq_no;
                int i7 = ((kea) obj2).b.out_seq_no;
                if (i6 <= i7) {
                    if (i6 < i7) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() <= ((Float) pair2.first).floatValue()) {
                    if (((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue()) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return -1;
    }
}

// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ev7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((d4e) obj).getClass();
                ((d4e) obj2).getClass();
                return 0;
            case 1:
                return Integer.compare(((hh7) obj).i1(), ((hh7) obj2).i1());
            case 2:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 3:
                long j = aee.h(((Integer) obj).intValue()).c0;
                long j2 = aee.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 4:
                return ((q0c) obj).start_minute - ((q0c) obj2).start_minute;
            case 5:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 6:
                int p1 = rg8.p1((String) obj);
                int p12 = rg8.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                return p1 > p12 ? 1 : 0;
            case 7:
                int p13 = rg8.p1((String) obj);
                int p14 = rg8.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                return p13 > p14 ? 1 : 0;
            case 8:
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((hh7) obj).i1() - ((hh7) obj2).i1();
            case 9:
                float f = ((oy8) obj).a;
                float f2 = ((oy8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 10:
                return (int) ((((c29) obj).a * 100.0f) - (((c29) obj2).a * 100.0f));
            case 11:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 12:
                int i = obj instanceof m89 ? ((m89) obj).g : obj instanceof jp7 ? ((jp7) obj).d : 0;
                int i2 = obj2 instanceof m89 ? ((m89) obj2).g : obj2 instanceof jp7 ? ((jp7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 13:
                n99 n99Var = (n99) obj;
                n99 n99Var2 = (n99) obj2;
                boolean z = n99Var.N;
                return z != n99Var2.N ? z ? 1 : -1 : Integer.compare(n99Var.b, n99Var2.b);
            case 14:
                return Double.compare(o99.j(((n99) obj).e), o99.j(((n99) obj2).e));
            case 15:
                return Float.compare(((qa9) obj).t, ((qa9) obj2).t);
            case 16:
                int i3 = ProfileStoriesView.w0;
                return (int) (((wb9) obj2).i - ((wb9) obj).i);
            case 17:
                return Long.compare(((owa) obj).b, ((owa) obj2).b);
            case 18:
                return ((ph9) obj).c - ((ph9) obj2).c;
            case 19:
                return (int) (ll9.j((TLObject) obj) - ll9.j((TLObject) obj2));
            case 20:
                return Float.compare(((ln9) obj).a, ((ln9) obj2).a);
            case 21:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z2 = starGift.is_new;
                return z2 != starGift2.is_new ? !z2 ? 1 : -1 : Long.compare(starGift2.id, starGift.id);
            case 22:
                return ((g0a) obj).d - ((g0a) obj2).d;
            case 23:
                return Long.compare(((b4a) obj).b, ((b4a) obj2).b);
            case 24:
                return Long.compare(((yec) obj).pts, ((yec) obj2).pts);
            case 25:
                return ((iaa) obj2).c() - ((iaa) obj).c();
            case 26:
                return ((iaa) obj).k - ((iaa) obj2).k;
            case 27:
                return ((iaa) obj2).c() - ((iaa) obj).c();
            case 28:
                int i4 = ((nca) obj).b;
                int i5 = ((nca) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            default:
                return an.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
        }
    }

    public /* synthetic */ ev7(Object obj, byte b) {
        this.a = b;
    }
}

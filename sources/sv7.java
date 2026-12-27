// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ sv7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((q5e) obj).getClass();
                ((q5e) obj2).getClass();
                return 0;
            case 1:
                return Integer.compare(((vh7) obj).i1(), ((vh7) obj2).i1());
            case 2:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 3:
                long j = mfe.h(((Integer) obj).intValue()).c0;
                long j2 = mfe.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 4:
                return ((x1c) obj).start_minute - ((x1c) obj2).start_minute;
            case 5:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 6:
                int p1 = rh8.p1((String) obj);
                int p12 = rh8.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                return p1 > p12 ? 1 : 0;
            case 7:
                int p13 = rh8.p1((String) obj);
                int p14 = rh8.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                return p13 > p14 ? 1 : 0;
            case 8:
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((vh7) obj).i1() - ((vh7) obj2).i1();
            case 9:
                float f = ((oz8) obj).a;
                float f2 = ((oz8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 10:
                return (int) ((((c39) obj).a * 100.0f) - (((c39) obj2).a * 100.0f));
            case 11:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 12:
                int i = obj instanceof l99 ? ((l99) obj).g : obj instanceof xp7 ? ((xp7) obj).d : 0;
                int i2 = obj2 instanceof l99 ? ((l99) obj2).g : obj2 instanceof xp7 ? ((xp7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 13:
                ma9 ma9Var = (ma9) obj;
                ma9 ma9Var2 = (ma9) obj2;
                boolean z = ma9Var.N;
                return z != ma9Var2.N ? z ? 1 : -1 : Integer.compare(ma9Var.b, ma9Var2.b);
            case 14:
                return Double.compare(na9.j(((ma9) obj).e), na9.j(((ma9) obj2).e));
            case 15:
                return Float.compare(((pb9) obj).t, ((pb9) obj2).t);
            case 16:
                int i3 = ProfileStoriesView.w0;
                return (int) (((vc9) obj2).i - ((vc9) obj).i);
            case 17:
                return Long.compare(((oxa) obj).b, ((oxa) obj2).b);
            case 18:
                return ((oi9) obj).c - ((oi9) obj2).c;
            case 19:
                return (int) (km9.j((TLObject) obj) - km9.j((TLObject) obj2));
            case 20:
                return Float.compare(((ko9) obj).a, ((ko9) obj2).a);
            case 21:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z2 = starGift.is_new;
                return z2 != starGift2.is_new ? !z2 ? 1 : -1 : Long.compare(starGift2.id, starGift.id);
            case 22:
                return ((f1a) obj).d - ((f1a) obj2).d;
            case 23:
                return Long.compare(((a5a) obj).b, ((a5a) obj2).b);
            case 24:
                return Long.compare(((ggc) obj).pts, ((ggc) obj2).pts);
            case 25:
                return ((hba) obj2).c() - ((hba) obj).c();
            case 26:
                return ((hba) obj).k - ((hba) obj2).k;
            case 27:
                return ((hba) obj2).c() - ((hba) obj).c();
            case 28:
                int i4 = ((mda) obj).b;
                int i5 = ((mda) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            default:
                return an.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
        }
    }

    public /* synthetic */ sv7(Object obj, byte b) {
        this.a = b;
    }
}

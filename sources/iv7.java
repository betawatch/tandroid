// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_videomessage;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ iv7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((clc) obj).getClass();
                ((clc) obj2).getClass();
                return 0;
            case 1:
                return Integer.compare(((qh7) obj).i1(), ((qh7) obj2).i1());
            case 2:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 3:
                long j = yuc.h(((Integer) obj).intValue()).c0;
                long j2 = yuc.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 4:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 5:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 6:
                int p1 = wg8.p1((String) obj);
                int p12 = wg8.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                return p1 > p12 ? 1 : 0;
            case 7:
                int p13 = wg8.p1((String) obj);
                int p14 = wg8.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                return p13 > p14 ? 1 : 0;
            case 8:
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((qh7) obj).i1() - ((qh7) obj2).i1();
            case 9:
                float f = ((ty8) obj).a;
                float f2 = ((ty8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 10:
                return (int) ((((g29) obj).a * 100.0f) - (((g29) obj2).a * 100.0f));
            case 11:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 12:
                int i = obj instanceof q89 ? ((q89) obj).g : obj instanceof pp7 ? ((pp7) obj).d : 0;
                int i2 = obj2 instanceof q89 ? ((q89) obj2).g : obj2 instanceof pp7 ? ((pp7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 13:
                r99 r99Var = (r99) obj;
                r99 r99Var2 = (r99) obj2;
                boolean z = r99Var.N;
                return z != r99Var2.N ? z ? 1 : -1 : Integer.compare(r99Var.b, r99Var2.b);
            case 14:
                return Double.compare(s99.j(((r99) obj).e), s99.j(((r99) obj2).e));
            case 15:
                return Float.compare(((ua9) obj).t, ((ua9) obj2).t);
            case 16:
                int i3 = ProfileStoriesView.w0;
                return (int) (((ac9) obj2).i - ((ac9) obj).i);
            case 17:
                return Long.compare(((wwa) obj).b, ((wwa) obj2).b);
            case 18:
                return ((uh9) obj).c - ((uh9) obj2).c;
            case 19:
                return (int) (ql9.j((TLObject) obj) - ql9.j((TLObject) obj2));
            case 20:
                return Float.compare(((qn9) obj).a, ((qn9) obj2).a);
            case 21:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z2 = starGift.is_new;
                return z2 != starGift2.is_new ? !z2 ? 1 : -1 : Long.compare(starGift2.id, starGift.id);
            case 22:
                return ((l0a) obj).d - ((l0a) obj2).d;
            case 23:
                return Long.compare(((g4a) obj).b, ((g4a) obj2).b);
            case 24:
                return Long.compare(((TL_videomessage.TL_videoMessageTrackEvent) obj).pts, ((TL_videomessage.TL_videoMessageTrackEvent) obj2).pts);
            case 25:
                return ((paa) obj2).c() - ((paa) obj).c();
            case 26:
                return ((paa) obj).k - ((paa) obj2).k;
            case 27:
                return ((paa) obj2).c() - ((paa) obj).c();
            case 28:
                int i4 = ((uca) obj).b;
                int i5 = ((uca) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            default:
                return cn.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
        }
    }
}

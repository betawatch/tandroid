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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ jo7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 1:
                long j = aec.h(((Integer) obj).intValue()).Z;
                long j2 = aec.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 2:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 3:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 4:
                int h1 = j38.h1((String) obj);
                int h12 = j38.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                return h1 > h12 ? 1 : 0;
            case 5:
                int h13 = j38.h1((String) obj);
                int h14 = j38.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                return h13 > h14 ? 1 : 0;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((s67) obj).e1() - ((s67) obj2).e1();
            case 7:
                float f = ((dl8) obj).a;
                float f2 = ((dl8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 8:
                return (int) ((((po8) obj).a * 100.0f) - (((po8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                int i = obj instanceof tu8 ? ((tu8) obj).g : obj instanceof le7 ? ((le7) obj).d : 0;
                int i2 = obj2 instanceof tu8 ? ((tu8) obj2).g : obj2 instanceof le7 ? ((le7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 11:
                int i3 = ProfileStoriesView.t0;
                return (int) (((xx8) obj2).i - ((xx8) obj).i);
            case 12:
                return Long.compare(((qha) obj).b, ((qha) obj2).b);
            case 13:
                return ((p39) obj).c - ((p39) obj2).c;
            case 14:
                return (int) (m79.j((TLObject) obj) - m79.j((TLObject) obj2));
            case 15:
                return Float.compare(((q99) obj).a, ((q99) obj2).a);
            case 16:
                return ((sm9) obj).d - ((sm9) obj2).d;
            case 17:
                return ((fw9) obj2).c() - ((fw9) obj).c();
            case 18:
                return ((fw9) obj).k - ((fw9) obj2).k;
            case 19:
                return ((fw9) obj2).c() - ((fw9) obj).c();
            case 20:
                int i4 = ((iy9) obj).b;
                int i5 = ((iy9) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 21:
                return hm.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i6 = ((o0a) obj).b.out_seq_no;
                int i7 = ((o0a) obj2).b.out_seq_no;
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
                return ((h90) ((i03) obj)).a.compareTo(((h90) ((i03) obj2)).a);
            case 26:
                long j3 = aec.h(((Integer) obj).intValue()).Z;
                long j4 = aec.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 27:
                int i8 = ((sga) obj).c;
                int i9 = ((sga) obj2).c;
                if (i8 < i9) {
                    return 1;
                }
                return i8 > i9 ? -1 : 0;
            case 28:
                qha qhaVar = (qha) obj;
                qha qhaVar2 = (qha) obj2;
                qha qhaVar3 = rha.x1;
                long j5 = qhaVar3 == qhaVar ? -200000L : 0L;
                if (!qhaVar.d) {
                    j5 += 100000;
                }
                long j6 = qhaVar3 == qhaVar2 ? -200000L : 0L;
                if (!qhaVar2.d) {
                    j6 += 100000;
                }
                return Long.compare(qhaVar.b + j5, qhaVar2.b + j6);
            default:
                return ((zka) obj2).c - ((zka) obj).c;
        }
    }

    public /* synthetic */ jo7(Object obj, byte b) {
        this.a = b;
    }
}

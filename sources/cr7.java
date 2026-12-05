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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ cr7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 1:
                long j = nic.h(((Integer) obj).intValue()).Z;
                long j2 = nic.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 2:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 3:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 4:
                int h1 = k78.h1((String) obj);
                int h12 = k78.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                return h1 > h12 ? 1 : 0;
            case 5:
                int h13 = k78.h1((String) obj);
                int h14 = k78.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                return h13 > h14 ? 1 : 0;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((e97) obj).f1() - ((e97) obj2).f1();
            case 7:
                float f = ((gp8) obj).a;
                float f2 = ((gp8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 8:
                return (int) ((((ss8) obj).a * 100.0f) - (((ss8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                int i = obj instanceof wy8 ? ((wy8) obj).g : obj instanceof xg7 ? ((xg7) obj).d : 0;
                int i2 = obj2 instanceof wy8 ? ((wy8) obj2).g : obj2 instanceof xg7 ? ((xg7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 11:
                int i3 = ProfileStoriesView.t0;
                return (int) (((z19) obj2).i - ((z19) obj).i);
            case 12:
                return Long.compare(((sla) obj).b, ((sla) obj2).b);
            case 13:
                return ((t79) obj).c - ((t79) obj2).c;
            case 14:
                return (int) (ob9.j((TLObject) obj) - ob9.j((TLObject) obj2));
            case 15:
                return Float.compare(((pd9) obj).a, ((pd9) obj2).a);
            case 16:
                return ((oq9) obj).d - ((oq9) obj2).d;
            case 17:
                return ((d0a) obj2).c() - ((d0a) obj).c();
            case 18:
                return ((d0a) obj).k - ((d0a) obj2).k;
            case 19:
                return ((d0a) obj2).c() - ((d0a) obj).c();
            case 20:
                int i4 = ((h2a) obj).b;
                int i5 = ((h2a) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 21:
                return pl.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i6 = ((o4a) obj).b.out_seq_no;
                int i7 = ((o4a) obj2).b.out_seq_no;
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
                return ((f90) ((z03) obj)).a.compareTo(((f90) ((z03) obj2)).a);
            case 26:
                long j3 = nic.h(((Integer) obj).intValue()).Z;
                long j4 = nic.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 27:
                int i8 = ((uka) obj).c;
                int i9 = ((uka) obj2).c;
                if (i8 < i9) {
                    return 1;
                }
                return i8 > i9 ? -1 : 0;
            case 28:
                sla slaVar = (sla) obj;
                sla slaVar2 = (sla) obj2;
                sla slaVar3 = tla.w1;
                long j5 = slaVar3 == slaVar ? -200000L : 0L;
                if (!slaVar.d) {
                    j5 += 100000;
                }
                long j6 = slaVar3 == slaVar2 ? -200000L : 0L;
                if (!slaVar2.d) {
                    j6 += 100000;
                }
                return Long.compare(slaVar.b + j5, slaVar2.b + j6);
            default:
                return ((bpa) obj2).c - ((bpa) obj).c;
        }
    }

    public /* synthetic */ cr7(Object obj, byte b) {
        this.a = b;
    }
}

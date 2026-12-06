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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ir7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 1:
                long j = uic.h(((Integer) obj).intValue()).Z;
                long j2 = uic.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 2:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 3:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 4:
                int h1 = r78.h1((String) obj);
                int h12 = r78.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                return h1 > h12 ? 1 : 0;
            case 5:
                int h13 = r78.h1((String) obj);
                int h14 = r78.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                return h13 > h14 ? 1 : 0;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((k97) obj).f1() - ((k97) obj2).f1();
            case 7:
                float f = ((op8) obj).a;
                float f2 = ((op8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 8:
                return (int) ((((zs8) obj).a * 100.0f) - (((zs8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                int i = obj instanceof fz8 ? ((fz8) obj).g : obj instanceof dh7 ? ((dh7) obj).d : 0;
                int i2 = obj2 instanceof fz8 ? ((fz8) obj2).g : obj2 instanceof dh7 ? ((dh7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 11:
                return Float.compare(((g19) obj).s, ((g19) obj2).s);
            case 12:
                int i3 = ProfileStoriesView.t0;
                return (int) (((i29) obj2).i - ((i29) obj).i);
            case 13:
                return Long.compare(((ema) obj).b, ((ema) obj2).b);
            case 14:
                return ((c89) obj).c - ((c89) obj2).c;
            case 15:
                return (int) (xb9.j((TLObject) obj) - xb9.j((TLObject) obj2));
            case 16:
                return Float.compare(((yd9) obj).a, ((yd9) obj2).a);
            case 17:
                return ((zq9) obj).d - ((zq9) obj2).d;
            case 18:
                return ((o0a) obj2).c() - ((o0a) obj).c();
            case 19:
                return ((o0a) obj).k - ((o0a) obj2).k;
            case 20:
                return ((o0a) obj2).c() - ((o0a) obj).c();
            case 21:
                int i4 = ((s2a) obj).b;
                int i5 = ((s2a) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 22:
                return ul.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 23:
                int i6 = ((y4a) obj).b.out_seq_no;
                int i7 = ((y4a) obj2).b.out_seq_no;
                if (i6 > i7) {
                    return 1;
                }
                return i6 < i7 ? -1 : 0;
            case 24:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 25:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair4.first).floatValue() > ((Float) pair3.first).floatValue() ? -1 : 0;
            case 26:
                return ((k90) ((e13) obj)).a.compareTo(((k90) ((e13) obj2)).a);
            case 27:
                long j3 = uic.h(((Integer) obj).intValue()).Z;
                long j4 = uic.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 28:
                int i8 = ((fla) obj).c;
                int i9 = ((fla) obj2).c;
                if (i8 < i9) {
                    return 1;
                }
                return i8 > i9 ? -1 : 0;
            default:
                ema emaVar = (ema) obj;
                ema emaVar2 = (ema) obj2;
                ema emaVar3 = fma.w1;
                long j5 = emaVar3 == emaVar ? -200000L : 0L;
                if (!emaVar.d) {
                    j5 += 100000;
                }
                long j6 = emaVar3 == emaVar2 ? -200000L : 0L;
                if (!emaVar2.d) {
                    j6 += 100000;
                }
                return Long.compare(emaVar.b + j5, emaVar2.b + j6);
        }
    }

    public /* synthetic */ ir7(Object obj, byte b) {
        this.a = b;
    }
}

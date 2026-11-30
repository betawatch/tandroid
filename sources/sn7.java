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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ sn7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 1:
                long j = pdc.h(((Integer) obj).intValue()).Z;
                long j2 = pdc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 2:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 3:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 4:
                int g1 = z28.g1((String) obj);
                int g12 = z28.g1((String) obj2);
                if (g1 < g12) {
                    return -1;
                }
                return g1 > g12 ? 1 : 0;
            case 5:
                int g13 = z28.g1((String) obj);
                int g14 = z28.g1((String) obj2);
                if (g13 < g14) {
                    return -1;
                }
                return g13 > g14 ? 1 : 0;
            case 6:
                Drawable[] drawableArr = PhotoViewer.d9;
                return ((y57) obj).e1() - ((y57) obj2).e1();
            case 7:
                float f = ((tk8) obj).a;
                float f2 = ((tk8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 8:
                return (int) ((((ho8) obj).a * 100.0f) - (((ho8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                int i = obj instanceof ku8 ? ((ku8) obj).g : obj instanceof pd7 ? ((pd7) obj).d : 0;
                int i2 = obj2 instanceof ku8 ? ((ku8) obj2).g : obj2 instanceof pd7 ? ((pd7) obj2).d : 0;
                if (i < i2) {
                    return -1;
                }
                return i > i2 ? 1 : 0;
            case 11:
                int i3 = ProfileStoriesView.t0;
                return (int) (((ox8) obj2).i - ((ox8) obj).i);
            case 12:
                return Long.compare(((jha) obj).b, ((jha) obj2).b);
            case 13:
                return ((i39) obj).c - ((i39) obj2).c;
            case 14:
                return (int) (f79.j((TLObject) obj) - f79.j((TLObject) obj2));
            case 15:
                return Float.compare(((h99) obj).a, ((h99) obj2).a);
            case 16:
                return ((im9) obj).d - ((im9) obj2).d;
            case 17:
                return ((vv9) obj2).c() - ((vv9) obj).c();
            case 18:
                return ((vv9) obj).k - ((vv9) obj2).k;
            case 19:
                return ((vv9) obj2).c() - ((vv9) obj).c();
            case 20:
                int i4 = ((ay9) obj).b;
                int i5 = ((ay9) obj2).b;
                if (i4 < i5) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 21:
                return gl.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i6 = ((g0a) obj).b.out_seq_no;
                int i7 = ((g0a) obj2).b.out_seq_no;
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
                return ((h80) ((mz2) obj)).a.compareTo(((h80) ((mz2) obj2)).a);
            case 26:
                long j3 = pdc.h(((Integer) obj).intValue()).Z;
                long j4 = pdc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 27:
                int i8 = ((mga) obj).c;
                int i9 = ((mga) obj2).c;
                if (i8 < i9) {
                    return 1;
                }
                return i8 > i9 ? -1 : 0;
            case 28:
                jha jhaVar = (jha) obj;
                jha jhaVar2 = (jha) obj2;
                jha jhaVar3 = kha.x1;
                long j5 = jhaVar3 == jhaVar ? -200000L : 0L;
                if (!jhaVar.d) {
                    j5 += 100000;
                }
                long j6 = jhaVar3 == jhaVar2 ? -200000L : 0L;
                if (!jhaVar2.d) {
                    j6 += 100000;
                }
                return Long.compare(jhaVar.b + j5, jhaVar2.b + j6);
            default:
                return ((ska) obj2).c - ((ska) obj).c;
        }
    }

    public /* synthetic */ sn7(Object obj, byte b) {
        this.a = b;
    }
}

// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ pe7(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        switch (this.a) {
            case 0:
                int i5 = ((xc7) obj).f;
                int i6 = ((xc7) obj2).f;
                if (i5 > i6) {
                    return 1;
                }
                return i5 < i6 ? -1 : 0;
            case 1:
                int i7 = ((xc7) obj).f;
                int i8 = ((xc7) obj2).f;
                if (i7 > i8) {
                    return 1;
                }
                return i7 < i8 ? -1 : 0;
            case 2:
                int i9 = ((xl3) obj).b;
                int i10 = ((xl3) obj2).b;
                if (i9 < i10) {
                    return 1;
                }
                return i9 > i10 ? -1 : 0;
            case 3:
                a9c a9cVar = (a9c) obj;
                a9c a9cVar2 = (a9c) obj2;
                if (n57.t3(a9cVar.id) || n57.t3(a9cVar2.id)) {
                    int i11 = a9cVar.date;
                    int i12 = a9cVar2.date;
                    if (i11 <= i12) {
                        if (i11 >= i12) {
                            if (!n57.t3(a9cVar.id) || n57.t3(a9cVar2.id)) {
                                if ((n57.t3(a9cVar.id) || !n57.t3(a9cVar2.id)) && (i = a9cVar.id) <= (i2 = a9cVar2.id)) {
                                    if (i >= i2) {
                                        return 0;
                                    }
                                }
                            }
                        }
                        return 1;
                    }
                    return -1;
                }
                int i13 = a9cVar.id;
                if (i13 > 0 && (i4 = a9cVar2.id) > 0) {
                    if (i13 <= i4) {
                        if (i13 >= i4) {
                            return 0;
                        }
                        return 1;
                    }
                    return -1;
                }
                if (i13 < 0 && (i3 = a9cVar2.id) < 0) {
                    if (i13 >= i3) {
                        if (i13 <= i3) {
                            return 0;
                        }
                        return 1;
                    }
                    return -1;
                }
                int i14 = a9cVar.date;
                int i15 = a9cVar2.date;
                if (i14 <= i15) {
                    if (i14 >= i15) {
                        return 0;
                    }
                    return 1;
                }
                return -1;
            case 4:
                ((g8f) obj).getClass();
                ((g8f) obj2).getClass();
                return 0;
            case 5:
                return Integer.compare(((n57) obj).j1(), ((n57) obj2).j1());
            case 6:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 7:
                long j = yhf.h(((Integer) obj).intValue()).c0;
                long j2 = yhf.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 8:
                return ((hib) obj).start_minute - ((hib) obj2).start_minute;
            case 9:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 10:
                int p1 = i48.p1((String) obj);
                int p12 = i48.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                return p1 > p12 ? 1 : 0;
            case 11:
                int p13 = i48.p1((String) obj);
                int p14 = i48.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                return p13 > p14 ? 1 : 0;
            case 12:
                Drawable[] drawableArr = PhotoViewer.m9;
                return ((n57) obj).j1() - ((n57) obj2).j1();
            case 13:
                float f = ((bl8) obj).a;
                float f2 = ((bl8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 14:
                return (int) ((((go8) obj).a * 100.0f) - (((go8) obj2).a * 100.0f));
            case 15:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 16:
                int i16 = obj instanceof zt8 ? ((zt8) obj).g : obj instanceof ed7 ? ((ed7) obj).d : 0;
                int i17 = obj2 instanceof zt8 ? ((zt8) obj2).g : obj2 instanceof ed7 ? ((ed7) obj2).d : 0;
                if (i16 < i17) {
                    return -1;
                }
                return i16 > i17 ? 1 : 0;
            case 17:
                xu8 xu8Var = (xu8) obj;
                xu8 xu8Var2 = (xu8) obj2;
                boolean z = xu8Var.N;
                return z != xu8Var2.N ? !z ? -1 : 1 : Integer.compare(xu8Var.b, xu8Var2.b);
            case 18:
                return Double.compare(yu8.j(((xu8) obj).e), yu8.j(((xu8) obj2).e));
            case 19:
                return Float.compare(((yv8) obj).t, ((yv8) obj2).t);
            case 20:
                int i18 = ProfileStoriesView.w0;
                return (int) (((cx8) obj2).i - ((cx8) obj).i);
            case 21:
                return Long.compare(((xda) obj).b, ((xda) obj2).b);
            case 22:
                return ((o29) obj).c - ((o29) obj2).c;
            case 23:
                return (int) (b69.j((TLObject) obj) - b69.j((TLObject) obj2));
            case 24:
                return Float.compare(((w79) obj).a, ((w79) obj2).a);
            case 25:
                cwc cwcVar = (cwc) obj;
                cwc cwcVar2 = (cwc) obj2;
                boolean z2 = cwcVar.is_new;
                return z2 != cwcVar2.is_new ? z2 ? -1 : 1 : Long.compare(cwcVar2.id, cwcVar.id);
            case 26:
                return ((tj9) obj).d - ((tj9) obj2).d;
            case 27:
                return Long.compare(((gn9) obj).b, ((gn9) obj2).b);
            case 28:
                return Long.compare(((abd) obj).pts, ((abd) obj2).pts);
            default:
                return ((gt9) obj2).c() - ((gt9) obj).c();
        }
    }

    public /* synthetic */ pe7(Object obj, byte b) {
        this.a = b;
    }
}

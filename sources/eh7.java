// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh7 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ eh7(byte b) {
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
                int i5 = ((mf7) obj).f;
                int i6 = ((mf7) obj2).f;
                if (i5 > i6) {
                    return 1;
                }
                return i5 < i6 ? -1 : 0;
            case 1:
                int i7 = ((mf7) obj).f;
                int i8 = ((mf7) obj2).f;
                if (i7 > i8) {
                    return 1;
                }
                return i7 < i8 ? -1 : 0;
            case 2:
                int i9 = ((en3) obj).b;
                int i10 = ((en3) obj2).b;
                if (i9 < i10) {
                    return 1;
                }
                return i9 > i10 ? -1 : 0;
            case 3:
                fac facVar = (fac) obj;
                fac facVar2 = (fac) obj2;
                if (z77.t3(facVar.id) || z77.t3(facVar2.id)) {
                    int i11 = facVar.date;
                    int i12 = facVar2.date;
                    if (i11 <= i12) {
                        if (i11 >= i12) {
                            if (!z77.t3(facVar.id) || z77.t3(facVar2.id)) {
                                if ((z77.t3(facVar.id) || !z77.t3(facVar2.id)) && (i = facVar.id) <= (i2 = facVar2.id)) {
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
                int i13 = facVar.id;
                if (i13 > 0 && (i4 = facVar2.id) > 0) {
                    if (i13 <= i4) {
                        if (i13 >= i4) {
                            return 0;
                        }
                        return 1;
                    }
                    return -1;
                }
                if (i13 < 0 && (i3 = facVar2.id) < 0) {
                    if (i13 >= i3) {
                        if (i13 <= i3) {
                            return 0;
                        }
                        return 1;
                    }
                    return -1;
                }
                int i14 = facVar.date;
                int i15 = facVar2.date;
                if (i14 <= i15) {
                    if (i14 >= i15) {
                        return 0;
                    }
                    return 1;
                }
                return -1;
            case 4:
                ((d8f) obj).getClass();
                ((d8f) obj2).getClass();
                return 0;
            case 5:
                return Integer.compare(((z77) obj).j1(), ((z77) obj2).j1());
            case 6:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 7:
                long j = zhf.h(((Integer) obj).intValue()).c0;
                long j2 = zhf.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 8:
                return ((qnb) obj).start_minute - ((qnb) obj2).start_minute;
            case 9:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 10:
                int p1 = x68.p1((String) obj);
                int p12 = x68.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                return p1 > p12 ? 1 : 0;
            case 11:
                int p13 = x68.p1((String) obj);
                int p14 = x68.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                return p13 > p14 ? 1 : 0;
            case 12:
                Drawable[] drawableArr = PhotoViewer.m9;
                return ((z77) obj).j1() - ((z77) obj2).j1();
            case 13:
                float f = ((ao8) obj).a;
                float f2 = ((ao8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                return f < f2 ? 1 : 0;
            case 14:
                return (int) ((((jr8) obj).a * 100.0f) - (((jr8) obj2).a * 100.0f));
            case 15:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 16:
                int i16 = obj instanceof fx8 ? ((fx8) obj).g : obj instanceof tf7 ? ((tf7) obj).d : 0;
                int i17 = obj2 instanceof fx8 ? ((fx8) obj2).g : obj2 instanceof tf7 ? ((tf7) obj2).d : 0;
                if (i16 < i17) {
                    return -1;
                }
                return i16 > i17 ? 1 : 0;
            case 17:
                fy8 fy8Var = (fy8) obj;
                fy8 fy8Var2 = (fy8) obj2;
                boolean z = fy8Var.N;
                return z != fy8Var2.N ? !z ? -1 : 1 : Integer.compare(fy8Var.b, fy8Var2.b);
            case 18:
                return Double.compare(gy8.j(((fy8) obj).e), gy8.j(((fy8) obj2).e));
            case 19:
                return Float.compare(((gz8) obj).t, ((gz8) obj2).t);
            case 20:
                int i18 = ProfileStoriesView.w0;
                return (int) (((l09) obj2).i - ((l09) obj).i);
            case 21:
                return Long.compare(((nia) obj).b, ((nia) obj2).b);
            case 22:
                return ((b69) obj).c - ((b69) obj2).c;
            case 23:
                return (int) (q99.j((TLObject) obj) - q99.j((TLObject) obj2));
            case 24:
                return Float.compare(((nb9) obj).a, ((nb9) obj2).a);
            case 25:
                fwc fwcVar = (fwc) obj;
                fwc fwcVar2 = (fwc) obj2;
                boolean z2 = fwcVar.is_new;
                return z2 != fwcVar2.is_new ? z2 ? -1 : 1 : Long.compare(fwcVar2.id, fwcVar.id);
            case 26:
                return ((yn9) obj).d - ((yn9) obj2).d;
            case 27:
                return Long.compare(((nr9) obj).b, ((nr9) obj2).b);
            case 28:
                return Long.compare(((wad) obj).pts, ((wad) obj2).pts);
            default:
                return ((ox9) obj2).c() - ((ox9) obj).c();
        }
    }

    public /* synthetic */ eh7(Object obj, byte b) {
        this.a = b;
    }
}

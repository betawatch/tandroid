// default package

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class px implements nf8 {
    public final xcd a;
    public final List b;
    public final /* synthetic */ l c;

    public px(l lVar, xcd xcdVar, List list) {
        this.c = lVar;
        this.a = xcdVar;
        this.b = list;
    }

    @Override // nf8
    public final boolean a(int i) {
        return i < this.b.size() && i >= 0 && gy.g(this.a, get(i));
    }

    @Override // nf8
    public final File b(int i) {
        dsb b;
        qnc y;
        if (i < this.b.size() && i >= 0) {
            oic oicVar = get(i);
            boolean z = oicVar instanceof bkc;
            xcd xcdVar = this.a;
            if (z) {
                TLRPC.Photo f = gy.f(xcdVar, ((bkc) oicVar).photo_id);
                if (f != null && (y = sc4.y(f.sizes, pm.b1(false), false, null, false)) != null) {
                    return gy.c(y);
                }
            } else if ((oicVar instanceof okc) && (b = gy.b(xcdVar, ((okc) oicVar).video_id)) != null) {
                return gy.c(b);
            }
        }
        return null;
    }

    @Override // nf8
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = sc4.y(((TLRPC.Photo) d).sizes, pm.b1(false), false, null, false);
        }
        return sc4.t(null, d);
    }

    @Override // nf8
    public final TLObject d(int i) {
        if (i < this.b.size() && i >= 0) {
            oic oicVar = get(i);
            boolean z = oicVar instanceof bkc;
            xcd xcdVar = this.a;
            if (z) {
                return gy.f(xcdVar, ((bkc) oicVar).photo_id);
            }
            if (oicVar instanceof okc) {
                return gy.b(xcdVar, ((okc) oicVar).video_id);
            }
        }
        return null;
    }

    @Override // nf8
    public final boolean e(int i) {
        if (i < this.b.size() && i >= 0 && !gy.g(this.a, get(i))) {
            hy hyVar = this.c.y0[0].c;
            oic oicVar = get(i);
            hyVar.getClass();
            if (hy.I(oicVar) == 5) {
                return true;
            }
        }
        return false;
    }

    @Override // nf8
    public final qnc f(TLObject tLObject, int[] iArr) {
        qnc y;
        if (!(tLObject instanceof TLRPC.Photo)) {
            if (!(tLObject instanceof dsb) || (y = sc4.y(((dsb) tLObject).thumbs, 90, false, null, false)) == null) {
                return null;
            }
            int i = y.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return y;
        }
        qnc y2 = sc4.y(((TLRPC.Photo) tLObject).sizes, pm.b1(false), false, null, false);
        if (y2 == null) {
            iArr[0] = -1;
            return null;
        }
        int i2 = y2.size;
        iArr[0] = i2;
        if (i2 == 0) {
            iArr[0] = -1;
        }
        return y2;
    }

    @Override // nf8
    public final Object g() {
        return this.a;
    }

    @Override // nf8
    public final oic get(int i) {
        return (oic) this.b.get(i);
    }

    @Override // nf8
    public final List getAll() {
        return this.b;
    }

    @Override // nf8
    public final void h(oic oicVar) {
        l lVar = this.c;
        int childCount = lVar.y0[0].b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = lVar.y0[0].b.getChildAt(i);
            if (childAt instanceof vw) {
                vw vwVar = (vw) childAt;
                int indexOf = vwVar.e.items.indexOf(oicVar);
                if (indexOf != -1) {
                    vwVar.b.x(indexOf, false);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    @Override // nf8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence i(int i) {
        SpannableStringBuilder spannableStringBuilder;
        oic oicVar = get(i);
        Object[] objArr = 0;
        if (oicVar instanceof bkc) {
            String str = ((bkc) oicVar).url;
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new ox(this, str, objArr == true ? 1 : 0), 0, str.length(), 34);
                if (spannableStringBuilder == null) {
                    return spannableStringBuilder;
                }
                l lVar = this.c;
                lVar.getClass();
                qrc t = l.t(2, oicVar);
                CharSequence z = l.z(lVar, this.a, null, t, t, oicVar, -pm.M(100.0f));
                if (!(z instanceof Spannable)) {
                    return z;
                }
                Spannable spannable = (Spannable) z;
                tse[] tseVarArr = (tse[]) spannable.getSpans(0, z.length(), tse.class);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z.toString());
                if (tseVarArr != null && tseVarArr.length > 0) {
                    for (int i2 = 0; i2 < tseVarArr.length; i2++) {
                        spannableStringBuilder2.setSpan(new ox(this, tseVarArr[i2].b, (byte) 1), spannable.getSpanStart(tseVarArr[i2]), spannable.getSpanEnd(tseVarArr[i2]), 33);
                    }
                }
                return spannableStringBuilder2;
            }
        }
        spannableStringBuilder = null;
        if (spannableStringBuilder == null) {
        }
    }

    @Override // nf8
    public final int j() {
        return this.b.size();
    }
}

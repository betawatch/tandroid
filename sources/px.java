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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class px implements hi8 {
    public final tcd a;
    public final List b;
    public final /* synthetic */ l c;

    public px(l lVar, tcd tcdVar, List list) {
        this.c = lVar;
        this.a = tcdVar;
        this.b = list;
    }

    @Override // hi8
    public final boolean a(int i) {
        return i < this.b.size() && i >= 0 && hy.g(this.a, get(i));
    }

    @Override // hi8
    public final File b(int i) {
        TLRPC.Document b;
        TLRPC.PhotoSize y;
        if (i < this.b.size() && i >= 0) {
            wjc wjcVar = get(i);
            boolean z = wjcVar instanceof jlc;
            tcd tcdVar = this.a;
            if (z) {
                TLRPC.Photo f = hy.f(tcdVar, ((jlc) wjcVar).photo_id);
                if (f != null && (y = le4.y(f.sizes, pm.b1(false), false, null, false)) != null) {
                    return hy.c(y);
                }
            } else if ((wjcVar instanceof wlc) && (b = hy.b(tcdVar, ((wlc) wjcVar).video_id)) != null) {
                return hy.c(b);
            }
        }
        return null;
    }

    @Override // hi8
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = le4.y(((TLRPC.Photo) d).sizes, pm.b1(false), false, null, false);
        }
        return le4.t(null, d);
    }

    @Override // hi8
    public final TLObject d(int i) {
        if (i < this.b.size() && i >= 0) {
            wjc wjcVar = get(i);
            boolean z = wjcVar instanceof jlc;
            tcd tcdVar = this.a;
            if (z) {
                return hy.f(tcdVar, ((jlc) wjcVar).photo_id);
            }
            if (wjcVar instanceof wlc) {
                return hy.b(tcdVar, ((wlc) wjcVar).video_id);
            }
        }
        return null;
    }

    @Override // hi8
    public final boolean e(int i) {
        if (i < this.b.size() && i >= 0 && !hy.g(this.a, get(i))) {
            iy iyVar = this.c.y0[0].c;
            wjc wjcVar = get(i);
            iyVar.getClass();
            if (iy.I(wjcVar) == 5) {
                return true;
            }
        }
        return false;
    }

    @Override // hi8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        TLRPC.PhotoSize y;
        if (!(tLObject instanceof TLRPC.Photo)) {
            if (!(tLObject instanceof TLRPC.Document) || (y = le4.y(((TLRPC.Document) tLObject).thumbs, 90, false, null, false)) == null) {
                return null;
            }
            int i = y.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return y;
        }
        TLRPC.PhotoSize y2 = le4.y(((TLRPC.Photo) tLObject).sizes, pm.b1(false), false, null, false);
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

    @Override // hi8
    public final Object g() {
        return this.a;
    }

    @Override // hi8
    public final wjc get(int i) {
        return (wjc) this.b.get(i);
    }

    @Override // hi8
    public final List getAll() {
        return this.b;
    }

    @Override // hi8
    public final void h(wjc wjcVar) {
        l lVar = this.c;
        int childCount = lVar.y0[0].b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = lVar.y0[0].b.getChildAt(i);
            if (childAt instanceof vw) {
                vw vwVar = (vw) childAt;
                int indexOf = vwVar.e.items.indexOf(wjcVar);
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
    @Override // hi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence i(int i) {
        SpannableStringBuilder spannableStringBuilder;
        wjc wjcVar = get(i);
        Object[] objArr = 0;
        if (wjcVar instanceof jlc) {
            String str = ((jlc) wjcVar).url;
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new ox(this, str, objArr == true ? 1 : 0), 0, str.length(), 34);
                if (spannableStringBuilder == null) {
                    return spannableStringBuilder;
                }
                l lVar = this.c;
                lVar.getClass();
                urc t = l.t(2, wjcVar);
                CharSequence z = l.z(lVar, this.a, null, t, t, wjcVar, -pm.M(100.0f));
                if (!(z instanceof Spannable)) {
                    return z;
                }
                Spannable spannable = (Spannable) z;
                ose[] oseVarArr = (ose[]) spannable.getSpans(0, z.length(), ose.class);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z.toString());
                if (oseVarArr != null && oseVarArr.length > 0) {
                    for (int i2 = 0; i2 < oseVarArr.length; i2++) {
                        spannableStringBuilder2.setSpan(new ox(this, oseVarArr[i2].b, (byte) 1), spannable.getSpanStart(oseVarArr[i2]), spannable.getSpanEnd(oseVarArr[i2]), 33);
                    }
                }
                return spannableStringBuilder2;
            }
        }
        spannableStringBuilder = null;
        if (spannableStringBuilder == null) {
        }
    }

    @Override // hi8
    public final int j() {
        return this.b.size();
    }
}

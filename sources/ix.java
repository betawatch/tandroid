// default package

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ix implements nn8 {
    public final TLRPC.WebPage a;
    public final List b;
    public final /* synthetic */ o c;

    public ix(o oVar, TLRPC.WebPage webPage, List list) {
        this.c = oVar;
        this.a = webPage;
        this.b = list;
    }

    @Override // nn8
    public final boolean a(int i) {
        return i < this.b.size() && i >= 0 && zx.g(this.a, get(i));
    }

    @Override // nn8
    public final File b(int i) {
        TLRPC.Document a;
        TLRPC.PhotoSize y;
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                TLRPC.Photo e = zx.e(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                if (e != null && (y = uf4.y(e.sizes, bm.b1(false), false, null, false)) != null) {
                    return zx.c(y);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (a = zx.a(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                return zx.c(a);
            }
        }
        return null;
    }

    @Override // nn8
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = uf4.y(((TLRPC.Photo) d).sizes, bm.b1(false), false, null, false);
        }
        return uf4.t(null, d);
    }

    @Override // nn8
    public final TLObject d(int i) {
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                return zx.e(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
            }
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                return zx.a(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
            }
        }
        return null;
    }

    @Override // nn8
    public final boolean e(int i) {
        if (i < this.b.size() && i >= 0 && !zx.g(this.a, get(i))) {
            ay ayVar = this.c.v0[0].c;
            TL_iv.PageBlock pageBlock = get(i);
            ayVar.getClass();
            if (ay.I(pageBlock) == 5) {
                return true;
            }
        }
        return false;
    }

    @Override // nn8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        TLRPC.PhotoSize y;
        if (!(tLObject instanceof TLRPC.Photo)) {
            if (!(tLObject instanceof TLRPC.Document) || (y = uf4.y(((TLRPC.Document) tLObject).thumbs, 90, false, null, false)) == null) {
                return null;
            }
            int i = y.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return y;
        }
        TLRPC.PhotoSize y2 = uf4.y(((TLRPC.Photo) tLObject).sizes, bm.b1(false), false, null, false);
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

    @Override // nn8
    public final Object g() {
        return this.a;
    }

    @Override // nn8
    public final TL_iv.PageBlock get(int i) {
        return (TL_iv.PageBlock) this.b.get(i);
    }

    @Override // nn8
    public final List getAll() {
        return this.b;
    }

    @Override // nn8
    public final void h(TL_iv.PageBlock pageBlock) {
        o oVar = this.c;
        int childCount = oVar.v0[0].b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = oVar.v0[0].b.getChildAt(i);
            if (childAt instanceof mw) {
                mw mwVar = (mw) childAt;
                int indexOf = mwVar.e.items.indexOf(pageBlock);
                if (indexOf != -1) {
                    mwVar.b.x(indexOf, false);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    @Override // nn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence i(int i) {
        SpannableStringBuilder spannableStringBuilder;
        TL_iv.PageBlock pageBlock = get(i);
        Object[] objArr = 0;
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            String str = ((TL_iv.pageBlockPhoto) pageBlock).url;
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new hx(this, str, objArr == true ? 1 : 0), 0, str.length(), 34);
                if (spannableStringBuilder == null) {
                    return spannableStringBuilder;
                }
                o oVar = this.c;
                oVar.getClass();
                TL_iv.RichText t = o.t(2, pageBlock);
                CharSequence z = o.z(oVar, this.a, null, t, t, pageBlock, -bm.M(100.0f));
                if (!(z instanceof Spannable)) {
                    return z;
                }
                Spannable spannable = (Spannable) z;
                dyb[] dybVarArr = (dyb[]) spannable.getSpans(0, z.length(), dyb.class);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z.toString());
                if (dybVarArr != null && dybVarArr.length > 0) {
                    for (int i2 = 0; i2 < dybVarArr.length; i2++) {
                        spannableStringBuilder2.setSpan(new hx(this, dybVarArr[i2].b, (byte) 1), spannable.getSpanStart(dybVarArr[i2]), spannable.getSpanEnd(dybVarArr[i2]), 33);
                    }
                }
                return spannableStringBuilder2;
            }
        }
        spannableStringBuilder = null;
        if (spannableStringBuilder == null) {
        }
    }

    @Override // nn8
    public final int j() {
        return this.b.size();
    }
}

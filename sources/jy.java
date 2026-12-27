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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jy implements vs8 {
    public final TLRPC.WebPage a;
    public final List b;
    public final /* synthetic */ o c;

    public jy(o oVar, TLRPC.WebPage webPage, List list) {
        this.c = oVar;
        this.a = webPage;
        this.b = list;
    }

    @Override // vs8
    public final boolean a(int i) {
        return i < this.b.size() && i >= 0 && az.g(this.a, get(i));
    }

    @Override // vs8
    public final File b(int i) {
        TLRPC.Document b;
        TLRPC.PhotoSize y;
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                TLRPC.Photo f = az.f(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                if (f != null && (y = gk4.y(f.sizes, an.b1(false), false, null, false)) != null) {
                    return az.c(y);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = az.b(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                return az.c(b);
            }
        }
        return null;
    }

    @Override // vs8
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = gk4.y(((TLRPC.Photo) d).sizes, an.b1(false), false, null, false);
        }
        return gk4.t(null, d);
    }

    @Override // vs8
    public final TLObject d(int i) {
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                return az.f(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
            }
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                return az.b(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
            }
        }
        return null;
    }

    @Override // vs8
    public final boolean e(int i) {
        if (i < this.b.size() && i >= 0 && !az.g(this.a, get(i))) {
            bz bzVar = this.c.y0[0].c;
            TL_iv.PageBlock pageBlock = get(i);
            bzVar.getClass();
            if (bz.I(pageBlock) == 5) {
                return true;
            }
        }
        return false;
    }

    @Override // vs8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        TLRPC.PhotoSize y;
        if (!(tLObject instanceof TLRPC.Photo)) {
            if (!(tLObject instanceof TLRPC.Document) || (y = gk4.y(((TLRPC.Document) tLObject).thumbs, 90, false, null, false)) == null) {
                return null;
            }
            int i = y.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return y;
        }
        TLRPC.PhotoSize y2 = gk4.y(((TLRPC.Photo) tLObject).sizes, an.b1(false), false, null, false);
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

    @Override // vs8
    public final Object g() {
        return this.a;
    }

    @Override // vs8
    public final TL_iv.PageBlock get(int i) {
        return (TL_iv.PageBlock) this.b.get(i);
    }

    @Override // vs8
    public final List getAll() {
        return this.b;
    }

    @Override // vs8
    public final void h(TL_iv.PageBlock pageBlock) {
        o oVar = this.c;
        int childCount = oVar.y0[0].b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = oVar.y0[0].b.getChildAt(i);
            if (childAt instanceof mx) {
                mx mxVar = (mx) childAt;
                int indexOf = mxVar.e.items.indexOf(pageBlock);
                if (indexOf != -1) {
                    mxVar.b.x(indexOf, false);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    @Override // vs8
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
                spannableStringBuilder.setSpan(new iy(this, str, objArr == true ? 1 : 0), 0, str.length(), 34);
                if (spannableStringBuilder == null) {
                    return spannableStringBuilder;
                }
                o oVar = this.c;
                oVar.getClass();
                TL_iv.RichText t = o.t(2, pageBlock);
                CharSequence z = o.z(oVar, this.a, null, t, t, pageBlock, -an.M(100.0f));
                if (!(z instanceof Spannable)) {
                    return z;
                }
                Spannable spannable = (Spannable) z;
                vnd[] vndVarArr = (vnd[]) spannable.getSpans(0, z.length(), vnd.class);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z.toString());
                if (vndVarArr != null && vndVarArr.length > 0) {
                    for (int i2 = 0; i2 < vndVarArr.length; i2++) {
                        spannableStringBuilder2.setSpan(new iy(this, vndVarArr[i2].b, (byte) 1), spannable.getSpanStart(vndVarArr[i2]), spannable.getSpanEnd(vndVarArr[i2]), 33);
                    }
                }
                return spannableStringBuilder2;
            }
        }
        spannableStringBuilder = null;
        if (spannableStringBuilder == null) {
        }
    }

    @Override // vs8
    public final int j() {
        return this.b.size();
    }
}

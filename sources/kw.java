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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kw implements nh8 {
    public final TLRPC.WebPage a;
    public final List b;
    public final /* synthetic */ o c;

    public kw(o oVar, TLRPC.WebPage webPage, List list) {
        this.c = oVar;
        this.a = webPage;
        this.b = list;
    }

    @Override // nh8
    public final boolean a(int i) {
        return i < this.b.size() && i >= 0 && bx.g(this.a, get(i));
    }

    @Override // nh8
    public final File b(int i) {
        TLRPC.Document a;
        TLRPC.PhotoSize x;
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                TLRPC.Photo e = bx.e(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                if (e != null && (x = vd4.x(e.sizes, gl.Z0(false), false, null, false)) != null) {
                    return bx.c(x);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (a = bx.a(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                return bx.c(a);
            }
        }
        return null;
    }

    @Override // nh8
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = vd4.x(((TLRPC.Photo) d).sizes, gl.Z0(false), false, null, false);
        }
        return vd4.s(null, d);
    }

    @Override // nh8
    public final TLObject d(int i) {
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                return bx.e(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
            }
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                return bx.a(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
            }
        }
        return null;
    }

    @Override // nh8
    public final boolean e(int i) {
        if (i < this.b.size() && i >= 0 && !bx.g(this.a, get(i))) {
            cx cxVar = this.c.v0[0].c;
            TL_iv.PageBlock pageBlock = get(i);
            cxVar.getClass();
            if (cx.I(pageBlock) == 5) {
                return true;
            }
        }
        return false;
    }

    @Override // nh8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        TLRPC.PhotoSize x;
        if (!(tLObject instanceof TLRPC.Photo)) {
            if (!(tLObject instanceof TLRPC.Document) || (x = vd4.x(((TLRPC.Document) tLObject).thumbs, 90, false, null, false)) == null) {
                return null;
            }
            int i = x.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return x;
        }
        TLRPC.PhotoSize x2 = vd4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false);
        if (x2 == null) {
            iArr[0] = -1;
            return null;
        }
        int i2 = x2.size;
        iArr[0] = i2;
        if (i2 == 0) {
            iArr[0] = -1;
        }
        return x2;
    }

    @Override // nh8
    public final Object g() {
        return this.a;
    }

    @Override // nh8
    public final TL_iv.PageBlock get(int i) {
        return (TL_iv.PageBlock) this.b.get(i);
    }

    @Override // nh8
    public final List getAll() {
        return this.b;
    }

    @Override // nh8
    public final void h(TL_iv.PageBlock pageBlock) {
        o oVar = this.c;
        int childCount = oVar.v0[0].b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = oVar.v0[0].b.getChildAt(i);
            if (childAt instanceof ov) {
                ov ovVar = (ov) childAt;
                int indexOf = ovVar.e.items.indexOf(pageBlock);
                if (indexOf != -1) {
                    ovVar.b.x(indexOf, false);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    @Override // nh8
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
                spannableStringBuilder.setSpan(new jw(this, str, objArr == true ? 1 : 0), 0, str.length(), 34);
                if (spannableStringBuilder == null) {
                    return spannableStringBuilder;
                }
                o oVar = this.c;
                oVar.getClass();
                TL_iv.RichText t = o.t(2, pageBlock);
                CharSequence z = o.z(oVar, this.a, null, t, t, pageBlock, -gl.M(100.0f));
                if (!(z instanceof Spannable)) {
                    return z;
                }
                Spannable spannable = (Spannable) z;
                sqb[] sqbVarArr = (sqb[]) spannable.getSpans(0, z.length(), sqb.class);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z.toString());
                if (sqbVarArr != null && sqbVarArr.length > 0) {
                    for (int i2 = 0; i2 < sqbVarArr.length; i2++) {
                        spannableStringBuilder2.setSpan(new jw(this, sqbVarArr[i2].b, (byte) 1), spannable.getSpanStart(sqbVarArr[i2]), spannable.getSpanEnd(sqbVarArr[i2]), 33);
                    }
                }
                return spannableStringBuilder2;
            }
        }
        spannableStringBuilder = null;
        if (spannableStringBuilder == null) {
        }
    }

    @Override // nh8
    public final int j() {
        return this.b.size();
    }
}

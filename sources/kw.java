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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kw implements oh8 {
    public final TLRPC.WebPage a;
    public final List b;
    public final /* synthetic */ o c;

    public kw(o oVar, TLRPC.WebPage webPage, List list) {
        this.c = oVar;
        this.a = webPage;
        this.b = list;
    }

    @Override // oh8
    public final boolean a(int i) {
        return i < this.b.size() && i >= 0 && bx.g(this.a, get(i));
    }

    @Override // oh8
    public final File b(int i) {
        TLRPC.Document a;
        TLRPC.PhotoSize x;
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                TLRPC.Photo e = bx.e(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                if (e != null && (x = ud4.x(e.sizes, gl.Z0(false), false, null, false)) != null) {
                    return bx.c(x);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (a = bx.a(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                return bx.c(a);
            }
        }
        return null;
    }

    @Override // oh8
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = ud4.x(((TLRPC.Photo) d).sizes, gl.Z0(false), false, null, false);
        }
        return ud4.s(null, d);
    }

    @Override // oh8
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

    @Override // oh8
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

    @Override // oh8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        TLRPC.PhotoSize x;
        if (!(tLObject instanceof TLRPC.Photo)) {
            if (!(tLObject instanceof TLRPC.Document) || (x = ud4.x(((TLRPC.Document) tLObject).thumbs, 90, false, null, false)) == null) {
                return null;
            }
            int i = x.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return x;
        }
        TLRPC.PhotoSize x2 = ud4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false);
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

    @Override // oh8
    public final Object g() {
        return this.a;
    }

    @Override // oh8
    public final TL_iv.PageBlock get(int i) {
        return (TL_iv.PageBlock) this.b.get(i);
    }

    @Override // oh8
    public final List getAll() {
        return this.b;
    }

    @Override // oh8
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
    @Override // oh8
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
                uqb[] uqbVarArr = (uqb[]) spannable.getSpans(0, z.length(), uqb.class);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z.toString());
                if (uqbVarArr != null && uqbVarArr.length > 0) {
                    for (int i2 = 0; i2 < uqbVarArr.length; i2++) {
                        spannableStringBuilder2.setSpan(new jw(this, uqbVarArr[i2].b, (byte) 1), spannable.getSpanStart(uqbVarArr[i2]), spannable.getSpanEnd(uqbVarArr[i2]), 33);
                    }
                }
                return spannableStringBuilder2;
            }
        }
        spannableStringBuilder = null;
        if (spannableStringBuilder == null) {
        }
    }

    @Override // oh8
    public final int j() {
        return this.b.size();
    }
}

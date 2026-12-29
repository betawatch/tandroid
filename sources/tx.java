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
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tx implements cn8 {
    public final d5d a;
    public final List b;
    public final /* synthetic */ l c;

    public tx(l lVar, d5d d5dVar, List list) {
        this.c = lVar;
        this.a = d5dVar;
        this.b = list;
    }

    @Override // cn8
    public final boolean a(int i) {
        return i < this.b.size() && i >= 0 && ly.g(this.a, get(i));
    }

    @Override // cn8
    public final File b(int i) {
        TLRPC.Document b;
        TLRPC.PhotoSize y;
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            d5d d5dVar = this.a;
            if (z) {
                TLRPC.Photo f = ly.f(d5dVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                if (f != null && (y = pg4.y(f.sizes, nm.b1(false), false, null, false)) != null) {
                    return ly.c(y);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = ly.b(d5dVar, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                return ly.c(b);
            }
        }
        return null;
    }

    @Override // cn8
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = pg4.y(((TLRPC.Photo) d).sizes, nm.b1(false), false, null, false);
        }
        return pg4.t(null, d);
    }

    @Override // cn8
    public final TLObject d(int i) {
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            d5d d5dVar = this.a;
            if (z) {
                return ly.f(d5dVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
            }
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                return ly.b(d5dVar, ((TL_iv.pageBlockVideo) pageBlock).video_id);
            }
        }
        return null;
    }

    @Override // cn8
    public final boolean e(int i) {
        if (i < this.b.size() && i >= 0 && !ly.g(this.a, get(i))) {
            my myVar = this.c.y0[0].c;
            TL_iv.PageBlock pageBlock = get(i);
            myVar.getClass();
            if (my.I(pageBlock) == 5) {
                return true;
            }
        }
        return false;
    }

    @Override // cn8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        TLRPC.PhotoSize y;
        if (!(tLObject instanceof TLRPC.Photo)) {
            if (!(tLObject instanceof TLRPC.Document) || (y = pg4.y(((TLRPC.Document) tLObject).thumbs, 90, false, null, false)) == null) {
                return null;
            }
            int i = y.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return y;
        }
        TLRPC.PhotoSize y2 = pg4.y(((TLRPC.Photo) tLObject).sizes, nm.b1(false), false, null, false);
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

    @Override // cn8
    public final Object g() {
        return this.a;
    }

    @Override // cn8
    public final TL_iv.PageBlock get(int i) {
        return (TL_iv.PageBlock) this.b.get(i);
    }

    @Override // cn8
    public final List getAll() {
        return this.b;
    }

    @Override // cn8
    public final void h(TL_iv.PageBlock pageBlock) {
        l lVar = this.c;
        int childCount = lVar.y0[0].b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = lVar.y0[0].b.getChildAt(i);
            if (childAt instanceof yw) {
                yw ywVar = (yw) childAt;
                int indexOf = ywVar.e.items.indexOf(pageBlock);
                if (indexOf != -1) {
                    ywVar.b.x(indexOf, false);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    @Override // cn8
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
                spannableStringBuilder.setSpan(new sx(this, str, objArr == true ? 1 : 0), 0, str.length(), 34);
                if (spannableStringBuilder == null) {
                    return spannableStringBuilder;
                }
                l lVar = this.c;
                lVar.getClass();
                TL_iv.RichText t = l.t(2, pageBlock);
                CharSequence z = l.z(lVar, this.a, null, t, t, pageBlock, -nm.M(100.0f));
                if (!(z instanceof Spannable)) {
                    return z;
                }
                Spannable spannable = (Spannable) z;
                mje[] mjeVarArr = (mje[]) spannable.getSpans(0, z.length(), mje.class);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z.toString());
                if (mjeVarArr != null && mjeVarArr.length > 0) {
                    for (int i2 = 0; i2 < mjeVarArr.length; i2++) {
                        spannableStringBuilder2.setSpan(new sx(this, mjeVarArr[i2].b, (byte) 1), spannable.getSpanStart(mjeVarArr[i2]), spannable.getSpanEnd(mjeVarArr[i2]), 33);
                    }
                }
                return spannableStringBuilder2;
            }
        }
        spannableStringBuilder = null;
        if (spannableStringBuilder == null) {
        }
    }

    @Override // cn8
    public final int j() {
        return this.b.size();
    }
}

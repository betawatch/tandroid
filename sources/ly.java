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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ly implements zs8 {
    public final TLRPC.WebPage a;
    public final List b;
    public final /* synthetic */ o c;

    public ly(o oVar, TLRPC.WebPage webPage, List list) {
        this.c = oVar;
        this.a = webPage;
        this.b = list;
    }

    @Override // zs8
    public final boolean a(int i) {
        return i < this.b.size() && i >= 0 && cz.g(this.a, get(i));
    }

    @Override // zs8
    public final File b(int i) {
        TLRPC.Document a;
        TLRPC.PhotoSize y;
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                TLRPC.Photo e = cz.e(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                if (e != null && (y = mk4.y(e.sizes, cn.b1(false), false, null, false)) != null) {
                    return cz.c(y);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (a = cz.a(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                return cz.c(a);
            }
        }
        return null;
    }

    @Override // zs8
    public final String c(int i) {
        TLObject d = d(i);
        if (d instanceof TLRPC.Photo) {
            d = mk4.y(((TLRPC.Photo) d).sizes, cn.b1(false), false, null, false);
        }
        return mk4.t(null, d);
    }

    @Override // zs8
    public final TLObject d(int i) {
        if (i < this.b.size() && i >= 0) {
            TL_iv.PageBlock pageBlock = get(i);
            boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
            TLRPC.WebPage webPage = this.a;
            if (z) {
                return cz.e(webPage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
            }
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                return cz.a(webPage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
            }
        }
        return null;
    }

    @Override // zs8
    public final boolean e(int i) {
        if (i < this.b.size() && i >= 0 && !cz.g(this.a, get(i))) {
            dz dzVar = this.c.y0[0].c;
            TL_iv.PageBlock pageBlock = get(i);
            dzVar.getClass();
            if (dz.I(pageBlock) == 5) {
                return true;
            }
        }
        return false;
    }

    @Override // zs8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        TLRPC.PhotoSize y;
        if (!(tLObject instanceof TLRPC.Photo)) {
            if (!(tLObject instanceof TLRPC.Document) || (y = mk4.y(((TLRPC.Document) tLObject).thumbs, 90, false, null, false)) == null) {
                return null;
            }
            int i = y.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return y;
        }
        TLRPC.PhotoSize y2 = mk4.y(((TLRPC.Photo) tLObject).sizes, cn.b1(false), false, null, false);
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

    @Override // zs8
    public final Object g() {
        return this.a;
    }

    @Override // zs8
    public final TL_iv.PageBlock get(int i) {
        return (TL_iv.PageBlock) this.b.get(i);
    }

    @Override // zs8
    public final List getAll() {
        return this.b;
    }

    @Override // zs8
    public final void h(TL_iv.PageBlock pageBlock) {
        o oVar = this.c;
        int childCount = oVar.y0[0].b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = oVar.y0[0].b.getChildAt(i);
            if (childAt instanceof ox) {
                ox oxVar = (ox) childAt;
                int indexOf = oxVar.e.items.indexOf(pageBlock);
                if (indexOf != -1) {
                    oxVar.b.x(indexOf, false);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    @Override // zs8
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
                spannableStringBuilder.setSpan(new ky(this, str, objArr == true ? 1 : 0), 0, str.length(), 34);
                if (spannableStringBuilder == null) {
                    return spannableStringBuilder;
                }
                o oVar = this.c;
                oVar.getClass();
                TL_iv.RichText t = o.t(2, pageBlock);
                CharSequence z = o.z(oVar, this.a, null, t, t, pageBlock, -cn.M(100.0f));
                if (!(z instanceof Spannable)) {
                    return z;
                }
                Spannable spannable = (Spannable) z;
                t4c[] t4cVarArr = (t4c[]) spannable.getSpans(0, z.length(), t4c.class);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z.toString());
                if (t4cVarArr != null && t4cVarArr.length > 0) {
                    for (int i2 = 0; i2 < t4cVarArr.length; i2++) {
                        spannableStringBuilder2.setSpan(new ky(this, t4cVarArr[i2].b, (byte) 1), spannable.getSpanStart(t4cVarArr[i2]), spannable.getSpanEnd(t4cVarArr[i2]), 33);
                    }
                }
                return spannableStringBuilder2;
            }
        }
        spannableStringBuilder = null;
        if (spannableStringBuilder == null) {
        }
    }

    @Override // zs8
    public final int j() {
        return this.b.size();
    }
}

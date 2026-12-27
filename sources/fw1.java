// default package

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fw1 implements vs8 {
    public final j6c a;
    public final ArrayList b;
    public final hh7 c;

    public fw1(j6c j6cVar, ArrayList arrayList, hh7 hh7Var) {
        this.a = j6cVar;
        this.b = arrayList;
        this.c = hh7Var;
    }

    @Override // vs8
    public final boolean a(int i) {
        if (i < 0) {
            return false;
        }
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            return false;
        }
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
        if (!(pageBlock instanceof TL_iv.pageBlockVideo)) {
            return false;
        }
        TLRPC.Document a = az.a(this.a, ((TL_iv.pageBlockVideo) pageBlock).video_id);
        if (a != null) {
            return hh7.W4(a);
        }
        return false;
    }

    @Override // vs8
    public final File b(int i) {
        TLRPC.Document a;
        TLRPC.PhotoSize y;
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                j6c j6cVar = this.a;
                if (z) {
                    TLRPC.Photo e = az.e(j6cVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (e != null && (y = gk4.y(e.sizes, an.b1(false), false, null, false)) != null) {
                        return az.c(y);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (a = az.a(j6cVar, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return az.c(a);
                }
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
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            return null;
        }
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
        boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
        j6c j6cVar = this.a;
        if (z) {
            return az.e(j6cVar, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            return az.a(j6cVar, ((TL_iv.pageBlockVideo) pageBlock).video_id);
        }
        return null;
    }

    @Override // vs8
    public final boolean e(int i) {
        return false;
    }

    @Override // vs8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y = gk4.y(((TLRPC.Photo) tLObject).sizes, an.b1(false), false, null, false);
            if (y == null) {
                iArr[0] = -1;
                return null;
            }
            int i = y.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return y;
        }
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            TLRPC.PhotoSize y2 = gk4.y(document.thumbs, q28.q5, false, null, true);
            if (y2 == null) {
                y2 = gk4.y(document.thumbs, 90, false, null, false);
            }
            if (y2 != null) {
                int i2 = y2.size;
                iArr[0] = i2;
                if (i2 == 0) {
                    iArr[0] = -1;
                }
                return y2;
            }
            iArr[0] = -1;
        }
        return null;
    }

    @Override // vs8
    public final Object g() {
        return this.c;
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
        n1a n1aVar = this.c.z2;
        if (n1aVar != null) {
            ArrayList arrayList = n1aVar.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    j0a j0aVar = (j0a) arrayList.get(i);
                    if (j0aVar instanceof a1a) {
                        a1a a1aVar = (a1a) j0aVar;
                        ArrayList arrayList2 = a1aVar.d0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((d0a) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = a1aVar.q0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    a1aVar.q0 = null;
                                }
                                if (a1aVar.g0 == max && a1aVar.h0 == 0.0f) {
                                    return;
                                }
                                a1aVar.g0 = max;
                                a1aVar.h0 = 0.0f;
                                a1aVar.i0 = false;
                                a1aVar.j0 = false;
                                View view = a1aVar.b0;
                                if (view != null) {
                                    view.invalidate();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // vs8
    public final CharSequence i(int i) {
        return null;
    }

    @Override // vs8
    public final int j() {
        return this.b.size();
    }
}

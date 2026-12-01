// default package

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class eu1 implements nh8 {
    public final TL_iv.RichMessage a;
    public final ArrayList b;
    public final a87 c;

    public eu1(TL_iv.RichMessage richMessage, ArrayList arrayList, a87 a87Var) {
        this.a = richMessage;
        this.b = arrayList;
        this.c = a87Var;
    }

    @Override // nh8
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
        TLRPC.Document b = bx.b(this.a, ((TL_iv.pageBlockVideo) pageBlock).video_id);
        if (b != null) {
            return a87.J4(b);
        }
        return false;
    }

    @Override // nh8
    public final File b(int i) {
        TLRPC.Document b;
        TLRPC.PhotoSize x;
        if (i >= 0) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
                boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
                TL_iv.RichMessage richMessage = this.a;
                if (z) {
                    TLRPC.Photo f = bx.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
                    if (f != null && (x = vd4.x(f.sizes, gl.Z0(false), false, null, false)) != null) {
                        return bx.c(x);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = bx.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return bx.c(b);
                }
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
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            return null;
        }
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i);
        boolean z = pageBlock instanceof TL_iv.pageBlockPhoto;
        TL_iv.RichMessage richMessage = this.a;
        if (z) {
            return bx.f(richMessage, ((TL_iv.pageBlockPhoto) pageBlock).photo_id);
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            return bx.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id);
        }
        return null;
    }

    @Override // nh8
    public final boolean e(int i) {
        return false;
    }

    @Override // nh8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = vd4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false);
            if (x == null) {
                iArr[0] = -1;
                return null;
            }
            int i = x.size;
            iArr[0] = i;
            if (i == 0) {
                iArr[0] = -1;
            }
            return x;
        }
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            TLRPC.PhotoSize x2 = vd4.x(document.thumbs, nr7.q5, false, null, true);
            if (x2 == null) {
                x2 = vd4.x(document.thumbs, 90, false, null, false);
            }
            if (x2 != null) {
                int i2 = x2.size;
                iArr[0] = i2;
                if (i2 == 0) {
                    iArr[0] = -1;
                }
                return x2;
            }
            iArr[0] = -1;
        }
        return null;
    }

    @Override // nh8
    public final Object g() {
        return this.c;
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
        zp9 zp9Var = this.c.y2;
        if (zp9Var != null) {
            ArrayList arrayList = zp9Var.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    vo9 vo9Var = (vo9) arrayList.get(i);
                    if (vo9Var instanceof mp9) {
                        mp9 mp9Var = (mp9) vo9Var;
                        ArrayList arrayList2 = mp9Var.a0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((po9) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = mp9Var.n0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    mp9Var.n0 = null;
                                }
                                if (mp9Var.d0 == max && mp9Var.e0 == 0.0f) {
                                    return;
                                }
                                mp9Var.d0 = max;
                                mp9Var.e0 = 0.0f;
                                mp9Var.f0 = false;
                                mp9Var.g0 = false;
                                View view = mp9Var.Y;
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

    @Override // nh8
    public final CharSequence i(int i) {
        return null;
    }

    @Override // nh8
    public final int j() {
        return this.b.size();
    }
}

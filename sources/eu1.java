// default package

import android.animation.ValueAnimator;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class eu1 implements oh8 {
    public final TL_iv.RichMessage a;
    public final ArrayList b;
    public final z77 c;

    public eu1(TL_iv.RichMessage richMessage, ArrayList arrayList, z77 z77Var) {
        this.a = richMessage;
        this.b = arrayList;
        this.c = z77Var;
    }

    @Override // oh8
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
            return z77.J4(b);
        }
        return false;
    }

    @Override // oh8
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
                    if (f != null && (x = ud4.x(f.sizes, gl.Z0(false), false, null, false)) != null) {
                        return bx.c(x);
                    }
                } else if ((pageBlock instanceof TL_iv.pageBlockVideo) && (b = bx.b(richMessage, ((TL_iv.pageBlockVideo) pageBlock).video_id)) != null) {
                    return bx.c(b);
                }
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

    @Override // oh8
    public final boolean e(int i) {
        return false;
    }

    @Override // oh8
    public final TLRPC.PhotoSize f(TLObject tLObject, int[] iArr) {
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize x = ud4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false);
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
            TLRPC.PhotoSize x2 = ud4.x(document.thumbs, or7.q5, false, null, true);
            if (x2 == null) {
                x2 = ud4.x(document.thumbs, 90, false, null, false);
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

    @Override // oh8
    public final Object g() {
        return this.c;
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
        bq9 bq9Var = this.c.y2;
        if (bq9Var != null) {
            ArrayList arrayList = bq9Var.g;
            if (pageBlock != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    xo9 xo9Var = (xo9) arrayList.get(i);
                    if (xo9Var instanceof op9) {
                        op9 op9Var = (op9) xo9Var;
                        ArrayList arrayList2 = op9Var.a0;
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (((ro9) arrayList2.get(i2)).b == pageBlock) {
                                int max = Math.max(0, Math.min(i2, arrayList2.size() - 1));
                                ValueAnimator valueAnimator = op9Var.n0;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    op9Var.n0 = null;
                                }
                                if (op9Var.d0 == max && op9Var.e0 == 0.0f) {
                                    return;
                                }
                                op9Var.d0 = max;
                                op9Var.e0 = 0.0f;
                                op9Var.f0 = false;
                                op9Var.g0 = false;
                                View view = op9Var.Y;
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

    @Override // oh8
    public final CharSequence i(int i) {
        return null;
    }

    @Override // oh8
    public final int j() {
        return this.b.size();
    }
}

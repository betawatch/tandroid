// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p9b extends sb9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ t9b r;

    public p9b(t9b t9bVar, Context context) {
        this.r = t9bVar;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override // bc9
    public final int b() {
        return this.h;
    }

    @Override // bc9
    public final int d(int i) {
        t9b t9bVar = this.r;
        if (t9bVar.M1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t9bVar.I1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // bc9
    public final void f() {
        int i;
        int i2;
        int i3;
        t9b t9bVar = this.r;
        if (t9bVar.M1 != null) {
            int measuredWidth = t9bVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = gl.q.x;
            }
            int M = measuredWidth / gl.M(72.0f);
            this.d = M;
            t9bVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < t9bVar.M1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) t9bVar.M1.get(i4);
                List list = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                if (list != null) {
                    list = list.subList(0, Math.min(list.size(), this.d));
                }
                if (list != null && (!list.isEmpty() || stickerSetCovered.cover != null)) {
                    this.n++;
                    sparseArray2.put(this.h, stickerSetCovered);
                    int i5 = this.h;
                    this.h = i5 + 1;
                    sparseArray.put(i5, Integer.valueOf(i4));
                    int i6 = this.h / this.d;
                    if (list.isEmpty()) {
                        sparseArray.put(this.h, stickerSetCovered.cover);
                        i = 1;
                    } else {
                        i = (int) Math.ceil(list.size() / this.d);
                        for (int i7 = 0; i7 < list.size(); i7++) {
                            sparseArray.put(this.h + i7, list.get(i7));
                        }
                    }
                    int i8 = 0;
                    while (true) {
                        i2 = this.d * i;
                        i3 = this.h;
                        if (i8 >= i2) {
                            break;
                        }
                        sparseArray2.put(i3 + i8, stickerSetCovered);
                        i8++;
                    }
                    this.h = i2 + i3;
                }
            }
        } else {
            ArrayList arrayList = t9bVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t9bVar.I1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = t9bVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = t9bVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // bc9
    public final void s(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        View view = yc9Var.a;
        t9b t9bVar = this.r;
        ArrayList arrayList = t9bVar.M1;
        if (arrayList == null) {
            if (t9bVar.N1 != null) {
                ((x7b) view).setSticker((gca) t9bVar.O1.get(i));
                return;
            }
            if (yc9Var.f != 3) {
                x7b x7bVar = (x7b) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t9bVar.I1;
                if (tL_messages_stickerSet != null) {
                    x7bVar.d(tL_messages_stickerSet.documents.get(i), null, t9bVar.I1, null, t9bVar.X1, t9bVar.H1);
                    x7bVar.K.setOnClickListener(new e29(this, x7bVar, (byte) 26));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = yc9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((x7b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((c44) view).setHeight(gl.M(82.0f));
        } else if (i2 == 2) {
            ((oa4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        t9b t9bVar = this.r;
        Context context = this.c;
        if (i == 0) {
            o9b o9bVar = new o9b(this, context, t9bVar.H0);
            o9bVar.getImageView().m0(7);
            frameLayout = o9bVar;
        } else if (i == 1) {
            frameLayout = new c44(context);
        } else if (i == 2) {
            frameLayout = new oa4(8, t9bVar.H0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            ysb ysbVar = t9bVar.H0;
            n9b n9bVar = new n9b(context);
            n9bVar.a = ysbVar;
            View view = new View(context);
            n9bVar.c = view;
            int M = gl.M(28.0f);
            int i2 = ctb.Ef;
            ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.12f, ctb.v0(i2, ysbVar)));
            n9bVar.b = b0;
            Drawable e = m00.e(context, R.drawable.filled_add_sticker);
            aub.x(n9bVar, e, i2, ysbVar, PorterDuff.Mode.MULTIPLY);
            co2 co2Var = new co2(b0, e);
            int M2 = gl.M(56.0f);
            int M3 = gl.M(56.0f);
            co2Var.h = M2;
            co2Var.n = M3;
            int M4 = gl.M(24.0f);
            int M5 = gl.M(24.0f);
            co2Var.e = M4;
            co2Var.f = M5;
            view.setBackground(co2Var);
            f4f.a(view);
            n9bVar.addView(view, uxe.e(56, 56, 17));
            frameLayout = n9bVar;
        }
        return new db9(frameLayout);
    }
}

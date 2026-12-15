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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class leb extends cg9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ peb r;

    public leb(peb pebVar, Context context) {
        this.r = pebVar;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override // ig9
    public final int b() {
        return this.h;
    }

    @Override // ig9
    public final int d(int i) {
        peb pebVar = this.r;
        if (pebVar.M1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pebVar.I1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // ig9
    public final void f() {
        int i;
        int i2;
        int i3;
        peb pebVar = this.r;
        if (pebVar.M1 != null) {
            int measuredWidth = pebVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            int M = measuredWidth / bm.M(72.0f);
            this.d = M;
            pebVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < pebVar.M1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) pebVar.M1.get(i4);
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
            ArrayList arrayList = pebVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pebVar.I1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = pebVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = pebVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // ig9
    public final void s(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        View view = eh9Var.a;
        peb pebVar = this.r;
        ArrayList arrayList = pebVar.M1;
        if (arrayList == null) {
            if (pebVar.N1 != null) {
                ((ucb) view).setSticker((jga) pebVar.O1.get(i));
                return;
            }
            if (eh9Var.f != 3) {
                ucb ucbVar = (ucb) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pebVar.I1;
                if (tL_messages_stickerSet != null) {
                    ucbVar.d(tL_messages_stickerSet.documents.get(i), null, pebVar.I1, null, pebVar.X1, pebVar.H1);
                    ucbVar.K.setOnClickListener(new ky8(this, ucbVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = eh9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((ucb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((t54) view).setHeight(bm.M(82.0f));
        } else if (i2 == 2) {
            ((ec4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        peb pebVar = this.r;
        Context context = this.c;
        if (i == 0) {
            keb kebVar = new keb(this, context, pebVar.H0);
            kebVar.getImageView().m0(7);
            frameLayout = kebVar;
        } else if (i == 1) {
            frameLayout = new t54(context);
        } else if (i == 2) {
            frameLayout = new ec4(8, pebVar.H0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            yxb yxbVar = pebVar.H0;
            jeb jebVar = new jeb(context);
            jebVar.a = yxbVar;
            View view = new View(context);
            jebVar.c = view;
            int M = bm.M(28.0f);
            int i2 = cyb.yf;
            ShapeDrawable Y = cyb.Y(M, cyb.p1(0.12f, cyb.u0(i2, yxbVar)));
            jebVar.b = Y;
            Drawable e = o40.e(context, R.drawable.filled_add_sticker);
            ezb.x(jebVar, e, i2, yxbVar, PorterDuff.Mode.MULTIPLY);
            lp2 lp2Var = new lp2(Y, e);
            int M2 = bm.M(56.0f);
            int M3 = bm.M(56.0f);
            lp2Var.h = M2;
            lp2Var.n = M3;
            int M4 = bm.M(24.0f);
            int M5 = bm.M(24.0f);
            lp2Var.e = M4;
            lp2Var.f = M5;
            view.setBackground(lp2Var);
            r9f.a(view);
            jebVar.addView(view, h3f.e(56, 56, 17));
            frameLayout = jebVar;
        }
        return new nf9(frameLayout);
    }
}

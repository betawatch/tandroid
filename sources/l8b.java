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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l8b extends qa9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ p8b r;

    public l8b(p8b p8bVar, Context context) {
        this.r = p8bVar;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override // xa9
    public final int b() {
        return this.h;
    }

    @Override // xa9
    public final int d(int i) {
        p8b p8bVar = this.r;
        if (p8bVar.Q1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p8bVar.M1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // xa9
    public final void f() {
        int i;
        int i2;
        int i3;
        p8b p8bVar = this.r;
        if (p8bVar.Q1 != null) {
            int measuredWidth = p8bVar.m1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = hl.q.x;
            }
            int M = measuredWidth / hl.M(72.0f);
            this.d = M;
            p8bVar.G1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < p8bVar.Q1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) p8bVar.Q1.get(i4);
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
            ArrayList arrayList = p8bVar.S1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p8bVar.M1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = p8bVar.M1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = p8bVar.M1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // xa9
    public final void s(int i) {
        ArrayList arrayList = this.r.S1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        View view = ub9Var.a;
        p8b p8bVar = this.r;
        ArrayList arrayList = p8bVar.Q1;
        if (arrayList == null) {
            if (p8bVar.R1 != null) {
                ((s6b) view).setSticker((dba) p8bVar.S1.get(i));
                return;
            }
            if (ub9Var.f != 3) {
                s6b s6bVar = (s6b) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p8bVar.M1;
                if (tL_messages_stickerSet != null) {
                    s6bVar.d(tL_messages_stickerSet.documents.get(i), null, p8bVar.M1, null, p8bVar.b2, p8bVar.L1);
                    s6bVar.K.setOnClickListener(new b19(this, s6bVar, (byte) 25));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = ub9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((s6b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((f34) view).setHeight(hl.M(82.0f));
        } else if (i2 == 2) {
            ((s94) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        p8b p8bVar = this.r;
        Context context = this.c;
        if (i == 0) {
            k8b k8bVar = new k8b(this, context, p8bVar.J0);
            k8bVar.getImageView().m0(7);
            frameLayout = k8bVar;
        } else if (i == 1) {
            frameLayout = new f34(context);
        } else if (i == 2) {
            frameLayout = new s94(8, p8bVar.J0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            trb trbVar = p8bVar.J0;
            j8b j8bVar = new j8b(context);
            j8bVar.a = trbVar;
            View view = new View(context);
            j8bVar.c = view;
            int M = hl.M(28.0f);
            int i2 = xrb.Ef;
            ShapeDrawable b0 = xrb.b0(M, xrb.p1(0.12f, xrb.v0(i2, trbVar)));
            j8bVar.b = b0;
            Drawable e = b00.e(context, R.drawable.filled_add_sticker);
            vsb.x(j8bVar, e, i2, trbVar, PorterDuff.Mode.MULTIPLY);
            jn2 jn2Var = new jn2(b0, e);
            int M2 = hl.M(56.0f);
            int M3 = hl.M(56.0f);
            jn2Var.h = M2;
            jn2Var.n = M3;
            int M4 = hl.M(24.0f);
            int M5 = hl.M(24.0f);
            jn2Var.e = M4;
            jn2Var.f = M5;
            view.setBackground(jn2Var);
            c3f.a(view);
            j8bVar.addView(view, rwe.e(56, 56, 17));
            frameLayout = j8bVar;
        }
        return new ba9(frameLayout);
    }
}

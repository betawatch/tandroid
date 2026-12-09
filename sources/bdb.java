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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bdb extends gf9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ fdb r;

    public bdb(fdb fdbVar, Context context) {
        this.r = fdbVar;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override // mf9
    public final int b() {
        return this.h;
    }

    @Override // mf9
    public final int d(int i) {
        fdb fdbVar = this.r;
        if (fdbVar.M1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = fdbVar.I1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // mf9
    public final void f() {
        int i;
        int i2;
        int i3;
        fdb fdbVar = this.r;
        if (fdbVar.M1 != null) {
            int measuredWidth = fdbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            int M = measuredWidth / bm.M(72.0f);
            this.d = M;
            fdbVar.C1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < fdbVar.M1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) fdbVar.M1.get(i4);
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
            ArrayList arrayList = fdbVar.O1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = fdbVar.I1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = fdbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = fdbVar.I1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // mf9
    public final void s(int i) {
        ArrayList arrayList = this.r.O1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        View view = ig9Var.a;
        fdb fdbVar = this.r;
        ArrayList arrayList = fdbVar.M1;
        if (arrayList == null) {
            if (fdbVar.N1 != null) {
                ((ibb) view).setSticker((jfa) fdbVar.O1.get(i));
                return;
            }
            if (ig9Var.f != 3) {
                ibb ibbVar = (ibb) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = fdbVar.I1;
                if (tL_messages_stickerSet != null) {
                    ibbVar.d(tL_messages_stickerSet.documents.get(i), null, fdbVar.I1, null, fdbVar.X1, fdbVar.H1);
                    ibbVar.K.setOnClickListener(new px8(this, ibbVar, (byte) 29));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = ig9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((ibb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((f54) view).setHeight(bm.M(82.0f));
        } else if (i2 == 2) {
            ((pb4) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        fdb fdbVar = this.r;
        Context context = this.c;
        if (i == 0) {
            adb adbVar = new adb(this, context, fdbVar.H0);
            adbVar.getImageView().m0(7);
            frameLayout = adbVar;
        } else if (i == 1) {
            frameLayout = new f54(context);
        } else if (i == 2) {
            frameLayout = new pb4(8, fdbVar.H0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            iwb iwbVar = fdbVar.H0;
            zcb zcbVar = new zcb(context);
            zcbVar.a = iwbVar;
            View view = new View(context);
            zcbVar.c = view;
            int M = bm.M(28.0f);
            int i2 = nwb.Ef;
            ShapeDrawable b0 = nwb.b0(M, nwb.r1(0.12f, nwb.w0(i2, iwbVar)));
            zcbVar.b = b0;
            Drawable e = k10.e(context, R.drawable.filled_add_sticker);
            lxb.x(zcbVar, e, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
            zo2 zo2Var = new zo2(b0, e);
            int M2 = bm.M(56.0f);
            int M3 = bm.M(56.0f);
            zo2Var.h = M2;
            zo2Var.n = M3;
            int M4 = bm.M(24.0f);
            int M5 = bm.M(24.0f);
            zo2Var.e = M4;
            zo2Var.f = M5;
            view.setBackground(zo2Var);
            w7f.a(view);
            zcbVar.addView(view, k1f.e(56, 56, 17));
            frameLayout = zcbVar;
        }
        return new re9(frameLayout);
    }
}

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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e7b extends k99 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ i7b r;

    public e7b(i7b i7bVar, Context context) {
        this.r = i7bVar;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // r99
    public final int b() {
        return this.h;
    }

    @Override // r99
    public final int d(int i) {
        i7b i7bVar = this.r;
        if (i7bVar.Q1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i7bVar.M1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // r99
    public final void f() {
        int i;
        int i2;
        int i3;
        i7b i7bVar = this.r;
        if (i7bVar.Q1 != null) {
            int measuredWidth = i7bVar.m1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = gl.q.x;
            }
            int M = measuredWidth / gl.M(72.0f);
            this.d = M;
            i7bVar.G1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < i7bVar.Q1.size(); i4++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) i7bVar.Q1.get(i4);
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
            ArrayList arrayList = i7bVar.S1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i7bVar.M1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = i7bVar.M1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = i7bVar.M1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // r99
    public final void s(int i) {
        ArrayList arrayList = this.r.S1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        View view = na9Var.a;
        i7b i7bVar = this.r;
        ArrayList arrayList = i7bVar.Q1;
        if (arrayList == null) {
            if (i7bVar.R1 != null) {
                ((m5b) view).setSticker((w9a) i7bVar.S1.get(i));
                return;
            }
            if (na9Var.f != 3) {
                m5b m5bVar = (m5b) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i7bVar.M1;
                if (tL_messages_stickerSet != null) {
                    m5bVar.d(tL_messages_stickerSet.documents.get(i), null, i7bVar.M1, null, i7bVar.b2, i7bVar.L1);
                    m5bVar.K.setOnClickListener(new sz8(this, m5bVar, (byte) 25));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = na9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((m5b) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((c34) view).setHeight(gl.M(82.0f));
        } else if (i2 == 2) {
            ((q94) view).c((TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        i7b i7bVar = this.r;
        Context context = this.c;
        if (i == 0) {
            d7b d7bVar = new d7b(this, context, i7bVar.J0);
            d7bVar.getImageView().m0(7);
            frameLayout = d7bVar;
        } else if (i == 1) {
            frameLayout = new c34(context);
        } else if (i == 2) {
            frameLayout = new q94(8, i7bVar.J0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            kqb kqbVar = i7bVar.J0;
            c7b c7bVar = new c7b(context);
            c7bVar.a = kqbVar;
            View view = new View(context);
            c7bVar.c = view;
            int M = gl.M(28.0f);
            int i2 = pqb.Ef;
            ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.12f, pqb.v0(i2, kqbVar)));
            c7bVar.b = b0;
            Drawable e = b00.e(context, R.drawable.filled_add_sticker);
            nrb.x(c7bVar, e, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
            in2 in2Var = new in2(b0, e);
            int M2 = gl.M(56.0f);
            int M3 = gl.M(56.0f);
            in2Var.h = M2;
            in2Var.n = M3;
            int M4 = gl.M(24.0f);
            int M5 = gl.M(24.0f);
            in2Var.e = M4;
            in2Var.f = M5;
            view.setBackground(in2Var);
            g1f.a(view);
            c7bVar.addView(view, que.e(56, 56, 17));
            frameLayout = c7bVar;
        }
        return new v89(frameLayout);
    }
}

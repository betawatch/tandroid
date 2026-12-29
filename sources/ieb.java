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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ieb extends bh9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final SparseArray f = new SparseArray();
    public int h;
    public int n;
    public final /* synthetic */ meb r;

    public ieb(meb mebVar, Context context) {
        this.r = mebVar;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override // gh9
    public final int b() {
        return this.h;
    }

    @Override // gh9
    public final int d(int i) {
        meb mebVar = this.r;
        if (mebVar.P1 == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.L1;
            return (tL_messages_stickerSet == null || tL_messages_stickerSet.documents.size() != i) ? 0 : 3;
        }
        Object obj = this.e.get(i);
        if (obj != null) {
            return !(obj instanceof TLRPC.Document) ? 2 : 0;
        }
        return 1;
    }

    @Override // gh9
    public final void f() {
        int i;
        int i2;
        int i3;
        meb mebVar = this.r;
        if (mebVar.P1 != null) {
            int measuredWidth = mebVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = nm.q.x;
            }
            int M = measuredWidth / nm.M(72.0f);
            this.d = M;
            mebVar.F1.x1(M);
            SparseArray sparseArray = this.e;
            sparseArray.clear();
            SparseArray sparseArray2 = this.f;
            sparseArray2.clear();
            this.h = 0;
            this.n = 0;
            for (int i4 = 0; i4 < mebVar.P1.size(); i4++) {
                juc jucVar = (juc) mebVar.P1.get(i4);
                List list = jucVar instanceof luc ? ((luc) jucVar).documents : jucVar.covers;
                if (list != null) {
                    list = list.subList(0, Math.min(list.size(), this.d));
                }
                if (list != null && (!list.isEmpty() || jucVar.cover != null)) {
                    this.n++;
                    sparseArray2.put(this.h, jucVar);
                    int i5 = this.h;
                    this.h = i5 + 1;
                    sparseArray.put(i5, Integer.valueOf(i4));
                    int i6 = this.h / this.d;
                    if (list.isEmpty()) {
                        sparseArray.put(this.h, jucVar.cover);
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
                        sparseArray2.put(i3 + i8, jucVar);
                        i8++;
                    }
                    this.h = i2 + i3;
                }
            }
        } else {
            ArrayList arrayList = mebVar.R1;
            if (arrayList != null) {
                this.h = arrayList.size();
            } else {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.L1;
                this.h = tL_messages_stickerSet != null ? tL_messages_stickerSet.documents.size() : 0;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mebVar.L1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.set.creator && tL_messages_stickerSet2.documents.size() < 120) {
                    TLRPC.StickerSet stickerSet = mebVar.L1.set;
                    if (!stickerSet.masks && !stickerSet.emojis) {
                        this.h++;
                    }
                }
            }
        }
        super.f();
    }

    @Override // gh9
    public final void s(int i) {
        ArrayList arrayList = this.r.R1;
        if (arrayList != null) {
            this.h = arrayList.size();
        }
        super.s(i);
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        View view = ci9Var.a;
        meb mebVar = this.r;
        ArrayList arrayList = mebVar.P1;
        if (arrayList == null) {
            if (mebVar.Q1 != null) {
                ((qcb) view).setSticker((hha) mebVar.R1.get(i));
                return;
            }
            if (ci9Var.f != 3) {
                qcb qcbVar = (qcb) view;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.L1;
                if (tL_messages_stickerSet != null) {
                    qcbVar.d(tL_messages_stickerSet.documents.get(i), null, mebVar.L1, null, mebVar.a2, mebVar.K1);
                    qcbVar.N.setOnClickListener(new rz8(this, qcbVar, (byte) 27));
                    return;
                }
                return;
            }
            return;
        }
        int i2 = ci9Var.f;
        SparseArray sparseArray = this.e;
        if (i2 == 0) {
            ((qcb) view).d((TLRPC.Document) sparseArray.get(i), null, this.f.get(i), null, false, false);
        } else if (i2 == 1) {
            ((z54) view).setHeight(nm.M(82.0f));
        } else if (i2 == 2) {
            ((yc4) view).c((juc) arrayList.get(((Integer) sparseArray.get(i)).intValue()), false, false, 0, 0, false);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        meb mebVar = this.r;
        Context context = this.c;
        if (i == 0) {
            heb hebVar = new heb(this, context, mebVar.K0);
            hebVar.getImageView().k0(7);
            frameLayout = hebVar;
        } else if (i == 1) {
            frameLayout = new z54(context);
        } else if (i == 2) {
            frameLayout = new yc4(8, mebVar.K0, this.c, true, false);
        } else if (i != 3) {
            frameLayout = null;
        } else {
            ule uleVar = mebVar.K0;
            geb gebVar = new geb(context);
            gebVar.a = uleVar;
            View view = new View(context);
            gebVar.c = view;
            int M = nm.M(28.0f);
            int i2 = yle.yf;
            ShapeDrawable Z = yle.Z(M, yle.q1(0.12f, yle.u0(i2, uleVar)));
            gebVar.b = Z;
            Drawable e = h50.e(context, R.drawable.filled_add_sticker);
            ane.x(gebVar, e, i2, uleVar, PorterDuff.Mode.MULTIPLY);
            wo2 wo2Var = new wo2(Z, e);
            int M2 = nm.M(56.0f);
            int M3 = nm.M(56.0f);
            wo2Var.h = M2;
            wo2Var.n = M3;
            int M4 = nm.M(24.0f);
            int M5 = nm.M(24.0f);
            wo2Var.e = M4;
            wo2Var.f = M5;
            view.setBackground(wo2Var);
            u0i.a(view);
            gebVar.addView(view, euh.e(56, 56, 17));
            frameLayout = gebVar;
        }
        return new mg9(frameLayout);
    }
}

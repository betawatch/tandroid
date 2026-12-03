// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class b14 extends m0a {
    public static final int[] e0 = {R.drawable.msg_emoji_smiles, R.drawable.msg_emoji_cat, R.drawable.msg_emoji_food, R.drawable.msg_emoji_activities, R.drawable.msg_emoji_travel, R.drawable.msg_emoji_objects, R.drawable.msg_emoji_other, R.drawable.msg_emoji_flags};
    public static final int[] f0 = {R.raw.msg_emoji_smiles, R.raw.msg_emoji_cat, R.raw.msg_emoji_food, R.raw.msg_emoji_activities, R.raw.msg_emoji_travel, R.raw.msg_emoji_objects, R.raw.msg_emoji_other, R.raw.msg_emoji_flags};
    public final y04 E;
    public final y04 F;
    public final a14 G;
    public final HashMap H;
    public final int I;
    public ValueAnimator J;
    public float K;
    public float L;
    public int M;
    public int N;
    public boolean O;
    public final boolean P;
    public final int Q;
    public final Runnable R;
    public int S;
    public final int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public float d0;
    public final boolean h;
    public boolean n;
    public um r;
    public final stb s;
    public final boolean w;
    public final y04 x;
    public final y04 y;

    public b14(Context context, stb stbVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        this.h = !ygc.h(ygc.t0).p();
        this.n = true;
        this.H = new HashMap();
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = 0;
        this.N = 0;
        this.O = true;
        this.S = 6;
        this.U = true;
        this.V = true;
        this.W = true;
        this.a0 = true;
        this.b0 = false;
        this.c0 = true;
        this.d0 = 11.0f;
        this.w = z4;
        this.s = stbVar;
        this.R = runnable;
        this.T = i;
        this.Q = i2;
        this.P = z5;
        u04 u04Var = new u04(this, context, z4, z5);
        this.b = u04Var;
        u04Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            y04 y04Var = new y04(this, context, R.drawable.msg_emoji_stickers, false);
            this.x = y04Var;
            linearLayout.addView(y04Var);
            y04Var.setContentDescription(qf6.M0(2131754751, null));
        }
        int i3 = i == 6 ? R.drawable.emoji_love : i == 3 ? R.drawable.msg_emoji_smiles : R.drawable.msg_emoji_recent;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            y04 y04Var2 = new y04(this, context, i3, false);
            this.y = y04Var2;
            linearLayout2.addView(y04Var2);
            y04Var2.setContentDescription(qf6.M0(2131746075, null));
            y04Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            y04 y04Var3 = new y04(this, context, R.drawable.msg_emoji_gem, false);
            this.E = y04Var3;
            linearLayout3.addView(y04Var3);
            y04Var3.setContentDescription(qf6.M0(2131751132, null));
            y04Var3.setAlpha(0.0f);
            y04Var3.a = 98352451L;
        }
        if (!z4) {
            int i4 = 0;
            while (i4 < 8) {
                y04 y04Var4 = new y04(this, context, e0[i4], i4 == 0);
                y04Var4.setContentDescription(f(i4));
                this.b.addView(y04Var4);
                i4++;
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            a14 a14Var = new a14(this, context);
            this.G = a14Var;
            linearLayout4.addView(a14Var);
            a14Var.h = 3552126;
        }
        this.I = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            y04 y04Var5 = new y04(this, context, R.drawable.smiles_tab_settings, true);
            this.F = y04Var5;
            linearLayout5.addView(y04Var5);
            y04Var5.setContentDescription(qf6.M0(2131745208, null));
            y04Var5.a = 1434631203L;
            y04Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return qf6.M0(2131751152, null);
            case 1:
                return qf6.M0(2131751151, null);
            case 2:
                return qf6.M0(2131751150, null);
            case 3:
                return qf6.M0(2131751149, null);
            case 4:
                return qf6.M0(2131751148, null);
            case 5:
                return qf6.M0(2131751147, null);
            case 6:
                return qf6.M0(2131751146, null);
            case 7:
                return qf6.M0(2131751145, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(g34 g34Var) {
        return g34Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return wtb.n0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        int i2;
        boolean z2 = z && !this.c0;
        y04 y04Var = this.x;
        if (y04Var != null) {
            i++;
        }
        if (!this.W || y04Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.M;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof a14) {
                a14 a14Var = (a14) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < a14Var.b.getChildCount()) {
                    View childAt2 = a14Var.b.getChildAt(i6);
                    if (childAt2 instanceof y04) {
                        ((y04) childAt2).g(i == i7, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof y04) {
                    ((y04) childAt).g(i == i5, z2);
                }
                i2 = i5;
            }
            if (i >= i5 && i <= i2) {
                this.M = i4;
            }
            i4++;
            i5 = i2 + 1;
        }
        int i8 = this.M;
        a14 a14Var2 = this.G;
        if (i3 != i8) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = this.K;
            float f2 = this.M;
            byte b = 2;
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.J = ofFloat;
                ofFloat.addUpdateListener(new jz1(this, f, f2, b));
                this.J.setDuration(350L);
                this.J.setInterpolator(k63.h);
                this.J.start();
            } else {
                this.L = 1.0f;
                this.K = pl.T1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (a14Var2 != null) {
                boolean z3 = this.M == 1 || this.h;
                if (z3 != a14Var2.n) {
                    a14Var2.n = z3;
                    if (!z3) {
                        a14Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = a14Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(a14Var2.r, z3 ? 1.0f : 0.0f);
                        a14Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new ht1(a14Var2, (byte) 26));
                        a14Var2.c.setDuration(475L);
                        a14Var2.c.setInterpolator(k63.h);
                        a14Var2.c.start();
                    } else {
                        a14Var2.r = z3 ? 1.0f : 0.0f;
                        a14Var2.invalidate();
                        a14Var2.requestLayout();
                        a14Var2.c();
                        a14Var2.s.b.invalidate();
                    }
                }
            }
            View childAt3 = this.b.getChildAt(this.M);
            if (this.M >= 2) {
                b(childAt3.getLeft(), childAt3.getRight());
            } else {
                a(0);
            }
        }
        if (this.N != i) {
            if (a14Var2 != null && this.M == 1 && i >= 1 && i <= a14Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                a14Var2.b(pl.M(i9 - 6), pl.M(i9 + 24));
            }
            this.N = i;
        }
    }

    public final int k() {
        boolean z = this.P;
        stb stbVar = this.s;
        if (z) {
            return mo2.o(wtb.v0(wtb.Nl, stbVar), 12);
        }
        int i = this.T;
        return (i == 5 || i == 7) ? wtb.p1(0.09f, this.Q) : wtb.p1(0.18f, wtb.v0(wtb.Ef, stbVar));
    }

    public final void l(boolean z) {
        y04 y04Var = this.E;
        if (y04Var != null) {
            boolean z2 = this.a0;
            if (z2 || this.b0 != z) {
                this.b0 = z;
                if (z2) {
                    y04Var.setVisibility(z ? 0 : 8);
                    y04Var.setAlpha(z ? 1.0f : 0.0f);
                } else {
                    y04Var.setVisibility(0);
                    y04Var.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).setInterpolator(k63.h).withEndAction(new xgc((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.a0 = false;
            }
        }
    }

    public final void m(boolean z) {
        y04 y04Var = this.y;
        if (y04Var == null) {
            return;
        }
        if (z) {
            y04Var.setBackground(new il3(k()));
        } else {
            y04Var.setBackground(null);
        }
    }

    public final void n(boolean z) {
        this.n = z;
        this.b.invalidate();
    }

    public final void o() {
        final byte b = 0;
        int i = 0;
        final int i2 = 0;
        while (i < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i);
            final byte b2 = 1;
            if (childAt instanceof a14) {
                a14 a14Var = (a14) childAt;
                int i3 = 0;
                while (i3 < a14Var.b.getChildCount()) {
                    a14Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) { // from class: t04
                        public final /* synthetic */ b14 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            int i4 = i2;
                            b14 b14Var = this.b;
                            switch (b3) {
                                case 0:
                                    b14Var.h(i4);
                                    break;
                                default:
                                    b14Var.h(i4);
                                    break;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) { // from class: t04
                    public final /* synthetic */ b14 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        int i4 = i2;
                        b14 b14Var = this.b;
                        switch (b3) {
                            case 0:
                                b14Var.h(i4);
                                break;
                            default:
                                b14Var.h(i4);
                                break;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        y04 y04Var = this.F;
        if (y04Var != null) {
            y04Var.setOnClickListener(new lj3(this, (byte) 6));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(pl.M(this.d0), 0, pl.M(11.0f), 0);
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(ArrayList arrayList) {
        int i;
        int i2;
        y04 y04Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        if (this.w) {
            if (!this.c0 || iw6.d0(ygc.t0).X[5]) {
                this.c0 = false;
                if (arrayList == null) {
                    return;
                }
                int childCount = this.b.getChildCount();
                int i3 = this.I;
                int i4 = childCount - i3;
                y04 y04Var2 = this.F;
                int i5 = i4 - (y04Var2 != null ? 1 : 0);
                if (i5 == 0 && arrayList.size() > 0) {
                    arrayList.size();
                }
                arrayList.size();
                e();
                boolean z3 = ygc.h(ygc.t0).p() || d();
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (i6 < Math.max(arrayList.size(), i5)) {
                    y04 y04Var3 = i6 < i5 ? (y04) this.b.getChildAt(i6 + i3) : null;
                    g34 g34Var = i6 < arrayList.size() ? (g34) arrayList.get(i6) : null;
                    if (g34Var == null) {
                        if (y04Var3 != null) {
                            this.b.removeView(y04Var3);
                        }
                    } else if (g34Var.j == 0) {
                        boolean z4 = g34Var.e;
                        Long l = g34Var.a;
                        if (l != null) {
                            if (y04Var3 == null) {
                                i = i5;
                                y04Var3 = new y04(this, getContext(), g34Var.a.longValue());
                                i(y04Var3);
                                this.b.addView(y04Var3, i3 + i6);
                            } else {
                                i = i5;
                                y04Var3.setAnimatedEmojiDocumentId(l.longValue());
                            }
                            i2 = i3;
                            y04Var = y04Var2;
                            z = z3;
                            z2 = true;
                        } else {
                            i = i5;
                            TLRPC.StickerSet stickerSet = g34Var.b;
                            ArrayList arrayList3 = g34Var.c;
                            if (stickerSet == null) {
                                i2 = i3;
                                y04Var = y04Var2;
                                z = z3;
                            } else {
                                if (arrayList3 != null) {
                                    int i7 = 0;
                                    while (i7 < arrayList3.size()) {
                                        document = (TLRPC.Document) arrayList3.get(i7);
                                        z = z3;
                                        i2 = i3;
                                        y04Var = y04Var2;
                                        if (document.id == stickerSet.thumb_document_id) {
                                            z2 = true;
                                            break;
                                        }
                                        i7++;
                                        z3 = z;
                                        i3 = i2;
                                        y04Var2 = y04Var;
                                    }
                                }
                                i2 = i3;
                                y04Var = y04Var2;
                                z = z3;
                                if (arrayList3 != null) {
                                    z2 = true;
                                    if (arrayList3.size() >= 1) {
                                        document = (TLRPC.Document) arrayList3.get(0);
                                        if (y04Var3 == null) {
                                            y04 y04Var4 = new y04(this, getContext(), document);
                                            i(y04Var4);
                                            this.b.addView(y04Var4, i2 + i6);
                                            y04Var3 = y04Var4;
                                        } else {
                                            y04Var3.setAnimatedEmojiDocument(document);
                                        }
                                        if (document == null) {
                                            y04Var3.setStickerThumb(g34Var);
                                        }
                                    }
                                    document = null;
                                    if (y04Var3 == null) {
                                    }
                                    if (document == null) {
                                    }
                                }
                            }
                            z2 = true;
                            document = null;
                            if (y04Var3 == null) {
                            }
                            if (document == null) {
                            }
                        }
                        y04Var3.a = g34Var.i ? 439488310L : null;
                        y04Var3.g(this.M == i6 ? z2 : false, false);
                        int i8 = this.T;
                        if (i8 == 4) {
                            y04Var3.a((z || z4) ? null : Boolean.TRUE);
                        } else if (i8 == 6 || i8 == 5 || i8 == 7) {
                            y04Var3.a(null);
                        } else if (!z && !z4) {
                            y04Var3.a(Boolean.TRUE);
                        } else if (g(g34Var)) {
                            y04Var3.a(null);
                        } else {
                            y04Var3.a(Boolean.FALSE);
                        }
                        i6++;
                        i5 = i;
                        z3 = z;
                        i3 = i2;
                        y04Var2 = y04Var;
                    } else if (y04Var3 == null) {
                        y04 y04Var5 = new y04(this, getContext(), g34Var.j, false);
                        i(y04Var5);
                        this.b.addView(y04Var5, i3 + i6);
                    } else {
                        y04Var3.setDrawable(getResources().getDrawable(g34Var.j).mutate());
                        y04Var3.d();
                        y04Var3.a(null);
                    }
                    i = i5;
                    i2 = i3;
                    y04Var = y04Var2;
                    z = z3;
                    i6++;
                    i5 = i;
                    z3 = z;
                    i3 = i2;
                    y04Var2 = y04Var;
                }
                y04 y04Var6 = y04Var2;
                if (y04Var6 != null) {
                    y04Var6.bringToFront();
                    if (y04Var6.getAlpha() < 1.0f) {
                        y04Var6.animate().alpha(1.0f).setDuration(nm5.d() ? 0L : 200L).setInterpolator(k63.f).start();
                    }
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    ((y04) arrayList2.get(i9)).getClass();
                    ((y04) arrayList2.get(i9)).c();
                }
                o();
            }
        }
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.S = i;
    }

    public void setPaddingLeft(float f) {
        this.d0 = f;
    }

    public void e() {
    }

    public void i(y04 y04Var) {
    }
}

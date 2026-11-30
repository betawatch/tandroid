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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class jz3 extends ty9 {
    public static final int[] e0 = {R.drawable.msg_emoji_smiles, R.drawable.msg_emoji_cat, R.drawable.msg_emoji_food, R.drawable.msg_emoji_activities, R.drawable.msg_emoji_travel, R.drawable.msg_emoji_objects, R.drawable.msg_emoji_other, R.drawable.msg_emoji_flags};
    public static final int[] f0 = {R.raw.msg_emoji_smiles, R.raw.msg_emoji_cat, R.raw.msg_emoji_food, R.raw.msg_emoji_activities, R.raw.msg_emoji_travel, R.raw.msg_emoji_objects, R.raw.msg_emoji_other, R.raw.msg_emoji_flags};
    public final gz3 E;
    public final gz3 F;
    public final iz3 G;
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
    public mm r;
    public final trb s;
    public final boolean w;
    public final gz3 x;
    public final gz3 y;

    public jz3(Context context, trb trbVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        this.h = !wec.h(wec.t0).p();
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
        this.s = trbVar;
        this.R = runnable;
        this.T = i;
        this.Q = i2;
        this.P = z5;
        cz3 cz3Var = new cz3(this, context, z4, z5);
        this.b = cz3Var;
        cz3Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            gz3 gz3Var = new gz3(this, context, R.drawable.msg_emoji_stickers, false);
            this.x = gz3Var;
            linearLayout.addView(gz3Var);
            gz3Var.setContentDescription(xd6.M0(2131754751, null));
        }
        int i3 = i == 6 ? R.drawable.emoji_love : i == 3 ? R.drawable.msg_emoji_smiles : R.drawable.msg_emoji_recent;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            gz3 gz3Var2 = new gz3(this, context, i3, false);
            this.y = gz3Var2;
            linearLayout2.addView(gz3Var2);
            gz3Var2.setContentDescription(xd6.M0(2131746080, null));
            gz3Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            gz3 gz3Var3 = new gz3(this, context, R.drawable.msg_emoji_gem, false);
            this.E = gz3Var3;
            linearLayout3.addView(gz3Var3);
            gz3Var3.setContentDescription(xd6.M0(2131751132, null));
            gz3Var3.setAlpha(0.0f);
            gz3Var3.a = 98352451L;
        }
        if (!z4) {
            int i4 = 0;
            while (i4 < 8) {
                gz3 gz3Var4 = new gz3(this, context, e0[i4], i4 == 0);
                gz3Var4.setContentDescription(f(i4));
                this.b.addView(gz3Var4);
                i4++;
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            iz3 iz3Var = new iz3(this, context);
            this.G = iz3Var;
            linearLayout4.addView(iz3Var);
            iz3Var.h = 3552126;
        }
        this.I = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            gz3 gz3Var5 = new gz3(this, context, R.drawable.smiles_tab_settings, true);
            this.F = gz3Var5;
            linearLayout5.addView(gz3Var5);
            gz3Var5.setContentDescription(xd6.M0(2131745215, null));
            gz3Var5.a = 1434631203L;
            gz3Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return xd6.M0(2131751152, null);
            case 1:
                return xd6.M0(2131751151, null);
            case 2:
                return xd6.M0(2131751150, null);
            case 3:
                return xd6.M0(2131751149, null);
            case 4:
                return xd6.M0(2131751148, null);
            case 5:
                return xd6.M0(2131751147, null);
            case 6:
                return xd6.M0(2131751146, null);
            case 7:
                return xd6.M0(2131751145, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(o14 o14Var) {
        return o14Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return xrb.n0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        int i2;
        boolean z2 = z && !this.c0;
        gz3 gz3Var = this.x;
        if (gz3Var != null) {
            i++;
        }
        if (!this.W || gz3Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.M;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof iz3) {
                iz3 iz3Var = (iz3) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < iz3Var.b.getChildCount()) {
                    View childAt2 = iz3Var.b.getChildAt(i6);
                    if (childAt2 instanceof gz3) {
                        ((gz3) childAt2).g(i == i7, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof gz3) {
                    ((gz3) childAt).g(i == i5, z2);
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
        iz3 iz3Var2 = this.G;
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
                ofFloat.addUpdateListener(new jy1(this, f, f2, b));
                this.J.setDuration(350L);
                this.J.setInterpolator(v43.h);
                this.J.start();
            } else {
                this.L = 1.0f;
                this.K = hl.S1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (iz3Var2 != null) {
                boolean z3 = this.M == 1 || this.h;
                if (z3 != iz3Var2.n) {
                    iz3Var2.n = z3;
                    if (!z3) {
                        iz3Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = iz3Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(iz3Var2.r, z3 ? 1.0f : 0.0f);
                        iz3Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new dz1(iz3Var2, (byte) 23));
                        iz3Var2.c.setDuration(475L);
                        iz3Var2.c.setInterpolator(v43.h);
                        iz3Var2.c.start();
                    } else {
                        iz3Var2.r = z3 ? 1.0f : 0.0f;
                        iz3Var2.invalidate();
                        iz3Var2.requestLayout();
                        iz3Var2.c();
                        iz3Var2.s.b.invalidate();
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
            if (iz3Var2 != null && this.M == 1 && i >= 1 && i <= iz3Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                iz3Var2.b(hl.M(i9 - 6), hl.M(i9 + 24));
            }
            this.N = i;
        }
    }

    public final int k() {
        boolean z = this.P;
        trb trbVar = this.s;
        if (z) {
            return fn2.o(xrb.v0(xrb.Nl, trbVar), 12);
        }
        int i = this.T;
        return (i == 5 || i == 7) ? xrb.p1(0.09f, this.Q) : xrb.p1(0.18f, xrb.v0(xrb.Ef, trbVar));
    }

    public final void l(boolean z) {
        gz3 gz3Var = this.E;
        if (gz3Var != null) {
            boolean z2 = this.a0;
            if (z2 || this.b0 != z) {
                this.b0 = z;
                if (z2) {
                    gz3Var.setVisibility(z ? 0 : 8);
                    gz3Var.setAlpha(z ? 1.0f : 0.0f);
                } else {
                    gz3Var.setVisibility(0);
                    gz3Var.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).setInterpolator(v43.h).withEndAction(new vec((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.a0 = false;
            }
        }
    }

    public final void m(boolean z) {
        gz3 gz3Var = this.y;
        if (gz3Var == null) {
            return;
        }
        if (z) {
            gz3Var.setBackground(new vj3(k()));
        } else {
            gz3Var.setBackground(null);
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
            if (childAt instanceof iz3) {
                iz3 iz3Var = (iz3) childAt;
                int i3 = 0;
                while (i3 < iz3Var.b.getChildCount()) {
                    iz3Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) { // from class: bz3
                        public final /* synthetic */ jz3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            int i4 = i2;
                            jz3 jz3Var = this.b;
                            switch (b3) {
                                case 0:
                                    jz3Var.h(i4);
                                    break;
                                default:
                                    jz3Var.h(i4);
                                    break;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) { // from class: bz3
                    public final /* synthetic */ jz3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        int i4 = i2;
                        jz3 jz3Var = this.b;
                        switch (b3) {
                            case 0:
                                jz3Var.h(i4);
                                break;
                            default:
                                jz3Var.h(i4);
                                break;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        gz3 gz3Var = this.F;
        if (gz3Var != null) {
            gz3Var.setOnClickListener(new yh3(this, (byte) 6));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(hl.M(this.d0), 0, hl.M(11.0f), 0);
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
        gz3 gz3Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        if (this.w) {
            if (!this.c0 || qu6.d0(wec.t0).X[5]) {
                this.c0 = false;
                if (arrayList == null) {
                    return;
                }
                int childCount = this.b.getChildCount();
                int i3 = this.I;
                int i4 = childCount - i3;
                gz3 gz3Var2 = this.F;
                int i5 = i4 - (gz3Var2 != null ? 1 : 0);
                if (i5 == 0 && arrayList.size() > 0) {
                    arrayList.size();
                }
                arrayList.size();
                e();
                boolean z3 = wec.h(wec.t0).p() || d();
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (i6 < Math.max(arrayList.size(), i5)) {
                    gz3 gz3Var3 = i6 < i5 ? (gz3) this.b.getChildAt(i6 + i3) : null;
                    o14 o14Var = i6 < arrayList.size() ? (o14) arrayList.get(i6) : null;
                    if (o14Var == null) {
                        if (gz3Var3 != null) {
                            this.b.removeView(gz3Var3);
                        }
                    } else if (o14Var.j == 0) {
                        boolean z4 = o14Var.e;
                        Long l = o14Var.a;
                        if (l != null) {
                            if (gz3Var3 == null) {
                                i = i5;
                                gz3Var3 = new gz3(this, getContext(), o14Var.a.longValue());
                                i(gz3Var3);
                                this.b.addView(gz3Var3, i3 + i6);
                            } else {
                                i = i5;
                                gz3Var3.setAnimatedEmojiDocumentId(l.longValue());
                            }
                            i2 = i3;
                            gz3Var = gz3Var2;
                            z = z3;
                            z2 = true;
                        } else {
                            i = i5;
                            TLRPC.StickerSet stickerSet = o14Var.b;
                            ArrayList arrayList3 = o14Var.c;
                            if (stickerSet == null) {
                                i2 = i3;
                                gz3Var = gz3Var2;
                                z = z3;
                            } else {
                                if (arrayList3 != null) {
                                    int i7 = 0;
                                    while (i7 < arrayList3.size()) {
                                        document = (TLRPC.Document) arrayList3.get(i7);
                                        z = z3;
                                        i2 = i3;
                                        gz3Var = gz3Var2;
                                        if (document.id == stickerSet.thumb_document_id) {
                                            z2 = true;
                                            break;
                                        }
                                        i7++;
                                        z3 = z;
                                        i3 = i2;
                                        gz3Var2 = gz3Var;
                                    }
                                }
                                i2 = i3;
                                gz3Var = gz3Var2;
                                z = z3;
                                if (arrayList3 != null) {
                                    z2 = true;
                                    if (arrayList3.size() >= 1) {
                                        document = (TLRPC.Document) arrayList3.get(0);
                                        if (gz3Var3 == null) {
                                            gz3 gz3Var4 = new gz3(this, getContext(), document);
                                            i(gz3Var4);
                                            this.b.addView(gz3Var4, i2 + i6);
                                            gz3Var3 = gz3Var4;
                                        } else {
                                            gz3Var3.setAnimatedEmojiDocument(document);
                                        }
                                        if (document == null) {
                                            gz3Var3.setStickerThumb(o14Var);
                                        }
                                    }
                                    document = null;
                                    if (gz3Var3 == null) {
                                    }
                                    if (document == null) {
                                    }
                                }
                            }
                            z2 = true;
                            document = null;
                            if (gz3Var3 == null) {
                            }
                            if (document == null) {
                            }
                        }
                        gz3Var3.a = o14Var.i ? 439488310L : null;
                        gz3Var3.g(this.M == i6 ? z2 : false, false);
                        int i8 = this.T;
                        if (i8 == 4) {
                            gz3Var3.a((z || z4) ? null : Boolean.TRUE);
                        } else if (i8 == 6 || i8 == 5 || i8 == 7) {
                            gz3Var3.a(null);
                        } else if (!z && !z4) {
                            gz3Var3.a(Boolean.TRUE);
                        } else if (g(o14Var)) {
                            gz3Var3.a(null);
                        } else {
                            gz3Var3.a(Boolean.FALSE);
                        }
                        i6++;
                        i5 = i;
                        z3 = z;
                        i3 = i2;
                        gz3Var2 = gz3Var;
                    } else if (gz3Var3 == null) {
                        gz3 gz3Var5 = new gz3(this, getContext(), o14Var.j, false);
                        i(gz3Var5);
                        this.b.addView(gz3Var5, i3 + i6);
                    } else {
                        gz3Var3.setDrawable(getResources().getDrawable(o14Var.j).mutate());
                        gz3Var3.d();
                        gz3Var3.a(null);
                    }
                    i = i5;
                    i2 = i3;
                    gz3Var = gz3Var2;
                    z = z3;
                    i6++;
                    i5 = i;
                    z3 = z;
                    i3 = i2;
                    gz3Var2 = gz3Var;
                }
                gz3 gz3Var6 = gz3Var2;
                if (gz3Var6 != null) {
                    gz3Var6.bringToFront();
                    if (gz3Var6.getAlpha() < 1.0f) {
                        gz3Var6.animate().alpha(1.0f).setDuration(uk5.d() ? 0L : 200L).setInterpolator(v43.f).start();
                    }
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    ((gz3) arrayList2.get(i9)).getClass();
                    ((gz3) arrayList2.get(i9)).c();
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

    public void i(gz3 gz3Var) {
    }
}

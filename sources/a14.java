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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class a14 extends m0a {
    public static final int[] e0 = {R.drawable.msg_emoji_smiles, R.drawable.msg_emoji_cat, R.drawable.msg_emoji_food, R.drawable.msg_emoji_activities, R.drawable.msg_emoji_travel, R.drawable.msg_emoji_objects, R.drawable.msg_emoji_other, R.drawable.msg_emoji_flags};
    public static final int[] f0 = {R.raw.msg_emoji_smiles, R.raw.msg_emoji_cat, R.raw.msg_emoji_food, R.raw.msg_emoji_activities, R.raw.msg_emoji_travel, R.raw.msg_emoji_objects, R.raw.msg_emoji_other, R.raw.msg_emoji_flags};
    public final x04 E;
    public final x04 F;
    public final z04 G;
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
    public tm r;
    public final stb s;
    public final boolean w;
    public final x04 x;
    public final x04 y;

    public a14(Context context, stb stbVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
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
        t04 t04Var = new t04(this, context, z4, z5);
        this.b = t04Var;
        t04Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            x04 x04Var = new x04(this, context, R.drawable.msg_emoji_stickers, false);
            this.x = x04Var;
            linearLayout.addView(x04Var);
            x04Var.setContentDescription(pf6.M0(2131754751, null));
        }
        int i3 = i == 6 ? R.drawable.emoji_love : i == 3 ? R.drawable.msg_emoji_smiles : R.drawable.msg_emoji_recent;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            x04 x04Var2 = new x04(this, context, i3, false);
            this.y = x04Var2;
            linearLayout2.addView(x04Var2);
            x04Var2.setContentDescription(pf6.M0(2131746075, null));
            x04Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            x04 x04Var3 = new x04(this, context, R.drawable.msg_emoji_gem, false);
            this.E = x04Var3;
            linearLayout3.addView(x04Var3);
            x04Var3.setContentDescription(pf6.M0(2131751132, null));
            x04Var3.setAlpha(0.0f);
            x04Var3.a = 98352451L;
        }
        if (!z4) {
            int i4 = 0;
            while (i4 < 8) {
                x04 x04Var4 = new x04(this, context, e0[i4], i4 == 0);
                x04Var4.setContentDescription(f(i4));
                this.b.addView(x04Var4);
                i4++;
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            z04 z04Var = new z04(this, context);
            this.G = z04Var;
            linearLayout4.addView(z04Var);
            z04Var.h = 3552126;
        }
        this.I = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            x04 x04Var5 = new x04(this, context, R.drawable.smiles_tab_settings, true);
            this.F = x04Var5;
            linearLayout5.addView(x04Var5);
            x04Var5.setContentDescription(pf6.M0(2131745210, null));
            x04Var5.a = 1434631203L;
            x04Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return pf6.M0(2131751152, null);
            case 1:
                return pf6.M0(2131751151, null);
            case 2:
                return pf6.M0(2131751150, null);
            case 3:
                return pf6.M0(2131751149, null);
            case 4:
                return pf6.M0(2131751148, null);
            case 5:
                return pf6.M0(2131751147, null);
            case 6:
                return pf6.M0(2131751146, null);
            case 7:
                return pf6.M0(2131751145, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(f34 f34Var) {
        return f34Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return xtb.n0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        int i2;
        boolean z2 = z && !this.c0;
        x04 x04Var = this.x;
        if (x04Var != null) {
            i++;
        }
        if (!this.W || x04Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.M;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof z04) {
                z04 z04Var = (z04) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < z04Var.b.getChildCount()) {
                    View childAt2 = z04Var.b.getChildAt(i6);
                    if (childAt2 instanceof x04) {
                        ((x04) childAt2).g(i == i7, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof x04) {
                    ((x04) childAt).g(i == i5, z2);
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
        z04 z04Var2 = this.G;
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
                ofFloat.addUpdateListener(new iz1(this, f, f2, b));
                this.J.setDuration(350L);
                this.J.setInterpolator(j63.h);
                this.J.start();
            } else {
                this.L = 1.0f;
                this.K = ol.S1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (z04Var2 != null) {
                boolean z3 = this.M == 1 || this.h;
                if (z3 != z04Var2.n) {
                    z04Var2.n = z3;
                    if (!z3) {
                        z04Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = z04Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(z04Var2.r, z3 ? 1.0f : 0.0f);
                        z04Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new gt1(z04Var2, (byte) 26));
                        z04Var2.c.setDuration(475L);
                        z04Var2.c.setInterpolator(j63.h);
                        z04Var2.c.start();
                    } else {
                        z04Var2.r = z3 ? 1.0f : 0.0f;
                        z04Var2.invalidate();
                        z04Var2.requestLayout();
                        z04Var2.c();
                        z04Var2.s.b.invalidate();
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
            if (z04Var2 != null && this.M == 1 && i >= 1 && i <= z04Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                z04Var2.b(ol.M(i9 - 6), ol.M(i9 + 24));
            }
            this.N = i;
        }
    }

    public final int k() {
        boolean z = this.P;
        stb stbVar = this.s;
        if (z) {
            return lo2.o(xtb.v0(xtb.Nl, stbVar), 12);
        }
        int i = this.T;
        return (i == 5 || i == 7) ? xtb.p1(0.09f, this.Q) : xtb.p1(0.18f, xtb.v0(xtb.Ef, stbVar));
    }

    public final void l(boolean z) {
        x04 x04Var = this.E;
        if (x04Var != null) {
            boolean z2 = this.a0;
            if (z2 || this.b0 != z) {
                this.b0 = z;
                if (z2) {
                    x04Var.setVisibility(z ? 0 : 8);
                    x04Var.setAlpha(z ? 1.0f : 0.0f);
                } else {
                    x04Var.setVisibility(0);
                    x04Var.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).setInterpolator(j63.h).withEndAction(new xgc((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.a0 = false;
            }
        }
    }

    public final void m(boolean z) {
        x04 x04Var = this.y;
        if (x04Var == null) {
            return;
        }
        if (z) {
            x04Var.setBackground(new hl3(k()));
        } else {
            x04Var.setBackground(null);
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
            if (childAt instanceof z04) {
                z04 z04Var = (z04) childAt;
                int i3 = 0;
                while (i3 < z04Var.b.getChildCount()) {
                    z04Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) { // from class: s04
                        public final /* synthetic */ a14 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            int i4 = i2;
                            a14 a14Var = this.b;
                            switch (b3) {
                                case 0:
                                    a14Var.h(i4);
                                    break;
                                default:
                                    a14Var.h(i4);
                                    break;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) { // from class: s04
                    public final /* synthetic */ a14 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        int i4 = i2;
                        a14 a14Var = this.b;
                        switch (b3) {
                            case 0:
                                a14Var.h(i4);
                                break;
                            default:
                                a14Var.h(i4);
                                break;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        x04 x04Var = this.F;
        if (x04Var != null) {
            x04Var.setOnClickListener(new kj3(this, (byte) 6));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(ol.M(this.d0), 0, ol.M(11.0f), 0);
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
        x04 x04Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        if (this.w) {
            if (!this.c0 || hw6.d0(ygc.t0).X[5]) {
                this.c0 = false;
                if (arrayList == null) {
                    return;
                }
                int childCount = this.b.getChildCount();
                int i3 = this.I;
                int i4 = childCount - i3;
                x04 x04Var2 = this.F;
                int i5 = i4 - (x04Var2 != null ? 1 : 0);
                if (i5 == 0 && arrayList.size() > 0) {
                    arrayList.size();
                }
                arrayList.size();
                e();
                boolean z3 = ygc.h(ygc.t0).p() || d();
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (i6 < Math.max(arrayList.size(), i5)) {
                    x04 x04Var3 = i6 < i5 ? (x04) this.b.getChildAt(i6 + i3) : null;
                    f34 f34Var = i6 < arrayList.size() ? (f34) arrayList.get(i6) : null;
                    if (f34Var == null) {
                        if (x04Var3 != null) {
                            this.b.removeView(x04Var3);
                        }
                    } else if (f34Var.j == 0) {
                        boolean z4 = f34Var.e;
                        Long l = f34Var.a;
                        if (l != null) {
                            if (x04Var3 == null) {
                                i = i5;
                                x04Var3 = new x04(this, getContext(), f34Var.a.longValue());
                                i(x04Var3);
                                this.b.addView(x04Var3, i3 + i6);
                            } else {
                                i = i5;
                                x04Var3.setAnimatedEmojiDocumentId(l.longValue());
                            }
                            i2 = i3;
                            x04Var = x04Var2;
                            z = z3;
                            z2 = true;
                        } else {
                            i = i5;
                            TLRPC.StickerSet stickerSet = f34Var.b;
                            ArrayList arrayList3 = f34Var.c;
                            if (stickerSet == null) {
                                i2 = i3;
                                x04Var = x04Var2;
                                z = z3;
                            } else {
                                if (arrayList3 != null) {
                                    int i7 = 0;
                                    while (i7 < arrayList3.size()) {
                                        document = (TLRPC.Document) arrayList3.get(i7);
                                        z = z3;
                                        i2 = i3;
                                        x04Var = x04Var2;
                                        if (document.id == stickerSet.thumb_document_id) {
                                            z2 = true;
                                            break;
                                        }
                                        i7++;
                                        z3 = z;
                                        i3 = i2;
                                        x04Var2 = x04Var;
                                    }
                                }
                                i2 = i3;
                                x04Var = x04Var2;
                                z = z3;
                                if (arrayList3 != null) {
                                    z2 = true;
                                    if (arrayList3.size() >= 1) {
                                        document = (TLRPC.Document) arrayList3.get(0);
                                        if (x04Var3 == null) {
                                            x04 x04Var4 = new x04(this, getContext(), document);
                                            i(x04Var4);
                                            this.b.addView(x04Var4, i2 + i6);
                                            x04Var3 = x04Var4;
                                        } else {
                                            x04Var3.setAnimatedEmojiDocument(document);
                                        }
                                        if (document == null) {
                                            x04Var3.setStickerThumb(f34Var);
                                        }
                                    }
                                    document = null;
                                    if (x04Var3 == null) {
                                    }
                                    if (document == null) {
                                    }
                                }
                            }
                            z2 = true;
                            document = null;
                            if (x04Var3 == null) {
                            }
                            if (document == null) {
                            }
                        }
                        x04Var3.a = f34Var.i ? 439488310L : null;
                        x04Var3.g(this.M == i6 ? z2 : false, false);
                        int i8 = this.T;
                        if (i8 == 4) {
                            x04Var3.a((z || z4) ? null : Boolean.TRUE);
                        } else if (i8 == 6 || i8 == 5 || i8 == 7) {
                            x04Var3.a(null);
                        } else if (!z && !z4) {
                            x04Var3.a(Boolean.TRUE);
                        } else if (g(f34Var)) {
                            x04Var3.a(null);
                        } else {
                            x04Var3.a(Boolean.FALSE);
                        }
                        i6++;
                        i5 = i;
                        z3 = z;
                        i3 = i2;
                        x04Var2 = x04Var;
                    } else if (x04Var3 == null) {
                        x04 x04Var5 = new x04(this, getContext(), f34Var.j, false);
                        i(x04Var5);
                        this.b.addView(x04Var5, i3 + i6);
                    } else {
                        x04Var3.setDrawable(getResources().getDrawable(f34Var.j).mutate());
                        x04Var3.d();
                        x04Var3.a(null);
                    }
                    i = i5;
                    i2 = i3;
                    x04Var = x04Var2;
                    z = z3;
                    i6++;
                    i5 = i;
                    z3 = z;
                    i3 = i2;
                    x04Var2 = x04Var;
                }
                x04 x04Var6 = x04Var2;
                if (x04Var6 != null) {
                    x04Var6.bringToFront();
                    if (x04Var6.getAlpha() < 1.0f) {
                        x04Var6.animate().alpha(1.0f).setDuration(mm5.d() ? 0L : 200L).setInterpolator(j63.f).start();
                    }
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    ((x04) arrayList2.get(i9)).getClass();
                    ((x04) arrayList2.get(i9)).c();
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

    public void i(x04 x04Var) {
    }
}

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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class a64 extends gda {
    public static final int[] h0 = {R.drawable.msg_emoji_smiles, R.drawable.msg_emoji_cat, R.drawable.msg_emoji_food, R.drawable.msg_emoji_activities, R.drawable.msg_emoji_travel, R.drawable.msg_emoji_objects, R.drawable.msg_emoji_other, R.drawable.msg_emoji_flags};
    public static final int[] i0 = {R.raw.msg_emoji_smiles, R.raw.msg_emoji_cat, R.raw.msg_emoji_food, R.raw.msg_emoji_activities, R.raw.msg_emoji_travel, R.raw.msg_emoji_objects, R.raw.msg_emoji_other, R.raw.msg_emoji_flags};
    public final x54 H;
    public final x54 I;
    public final z54 J;
    public final HashMap K;
    public final int L;
    public ValueAnimator M;
    public float N;
    public float O;
    public int P;
    public int Q;
    public boolean R;
    public final boolean S;
    public final int T;
    public final Runnable U;
    public int V;
    public final int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public float g0;
    public final boolean h;
    public boolean n;
    public io r;
    public final h8c s;
    public final boolean w;
    public final x54 x;
    public final x54 y;

    public a64(Context context, h8c h8cVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        this.h = !hwc.h(hwc.w0).p();
        this.n = true;
        this.K = new HashMap();
        this.N = 0.0f;
        this.O = 0.0f;
        this.P = 0;
        this.Q = 0;
        this.R = true;
        this.V = 6;
        this.a0 = true;
        this.b0 = true;
        this.c0 = true;
        this.d0 = true;
        this.e0 = false;
        this.f0 = true;
        this.g0 = 11.0f;
        this.w = z4;
        this.s = h8cVar;
        this.U = runnable;
        this.W = i;
        this.T = i2;
        this.S = z5;
        t54 t54Var = new t54(this, context, z4, z5);
        this.b = t54Var;
        t54Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            x54 x54Var = new x54(this, context, R.drawable.msg_emoji_stickers, false);
            this.x = x54Var;
            linearLayout.addView(x54Var);
            x54Var.setContentDescription(xo6.M0(2131754751, null));
        }
        int i3 = i == 6 ? R.drawable.emoji_love : i == 3 ? R.drawable.msg_emoji_smiles : R.drawable.msg_emoji_recent;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            x54 x54Var2 = new x54(this, context, i3, false);
            this.y = x54Var2;
            linearLayout2.addView(x54Var2);
            x54Var2.setContentDescription(xo6.M0(2131745922, null));
            x54Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            x54 x54Var3 = new x54(this, context, R.drawable.msg_emoji_gem, false);
            this.H = x54Var3;
            linearLayout3.addView(x54Var3);
            x54Var3.setContentDescription(xo6.M0(2131751098, null));
            x54Var3.setAlpha(0.0f);
            x54Var3.a = 98352451L;
        }
        if (!z4) {
            int i4 = 0;
            while (i4 < 8) {
                x54 x54Var4 = new x54(this, context, h0[i4], i4 == 0);
                x54Var4.setContentDescription(f(i4));
                this.b.addView(x54Var4);
                i4++;
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            z54 z54Var = new z54(this, context);
            this.J = z54Var;
            linearLayout4.addView(z54Var);
            z54Var.h = 3552126;
        }
        this.L = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            x54 x54Var5 = new x54(this, context, R.drawable.smiles_tab_settings, true);
            this.I = x54Var5;
            linearLayout5.addView(x54Var5);
            x54Var5.setContentDescription(xo6.M0(2131745048, null));
            x54Var5.a = 1434631203L;
            x54Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return xo6.M0(2131751118, null);
            case 1:
                return xo6.M0(2131751117, null);
            case 2:
                return xo6.M0(2131751116, null);
            case 3:
                return xo6.M0(2131751115, null);
            case 4:
                return xo6.M0(2131751114, null);
            case 5:
                return xo6.M0(2131751113, null);
            case 6:
                return xo6.M0(2131751112, null);
            case 7:
                return xo6.M0(2131751111, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(d84 d84Var) {
        return d84Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return l8c.m0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        int i2;
        boolean z2 = z && !this.f0;
        x54 x54Var = this.x;
        if (x54Var != null) {
            i++;
        }
        if (!this.c0 || x54Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.P;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof z54) {
                z54 z54Var = (z54) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < z54Var.b.getChildCount()) {
                    View childAt2 = z54Var.b.getChildAt(i6);
                    if (childAt2 instanceof x54) {
                        ((x54) childAt2).g(i == i7, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof x54) {
                    ((x54) childAt).g(i == i5, z2);
                }
                i2 = i5;
            }
            if (i >= i5 && i <= i2) {
                this.P = i4;
            }
            i4++;
            i5 = i2 + 1;
        }
        int i8 = this.P;
        z54 z54Var2 = this.J;
        if (i3 != i8) {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = this.N;
            float f2 = this.P;
            byte b = 2;
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new k12(this, f, f2, b));
                this.M.setDuration(350L);
                this.M.setInterpolator(m93.h);
                this.M.start();
            } else {
                this.O = 1.0f;
                this.N = cn.V1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (z54Var2 != null) {
                boolean z3 = this.P == 1 || this.h;
                if (z3 != z54Var2.n) {
                    z54Var2.n = z3;
                    if (!z3) {
                        z54Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = z54Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(z54Var2.r, z3 ? 1.0f : 0.0f);
                        z54Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new cv1(z54Var2, (byte) 27));
                        z54Var2.c.setDuration(475L);
                        z54Var2.c.setInterpolator(m93.h);
                        z54Var2.c.start();
                    } else {
                        z54Var2.r = z3 ? 1.0f : 0.0f;
                        z54Var2.invalidate();
                        z54Var2.requestLayout();
                        z54Var2.c();
                        z54Var2.s.b.invalidate();
                    }
                }
            }
            View childAt3 = this.b.getChildAt(this.P);
            if (this.P >= 2) {
                b(childAt3.getLeft(), childAt3.getRight());
            } else {
                a(0);
            }
        }
        if (this.Q != i) {
            if (z54Var2 != null && this.P == 1 && i >= 1 && i <= z54Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                z54Var2.b(cn.M(i9 - 6), cn.M(i9 + 24));
            }
            this.Q = i;
        }
    }

    public final int k() {
        boolean z = this.S;
        h8c h8cVar = this.s;
        if (z) {
            return or2.p(l8c.u0(l8c.Fl, h8cVar), 12);
        }
        int i = this.W;
        return (i == 5 || i == 7) ? l8c.q1(0.09f, this.T) : l8c.q1(0.18f, l8c.u0(l8c.yf, h8cVar));
    }

    public final void l(boolean z) {
        x54 x54Var = this.H;
        if (x54Var != null) {
            boolean z2 = this.d0;
            if (z2 || this.e0 != z) {
                this.e0 = z;
                if (z2) {
                    x54Var.setVisibility(z ? 0 : 8);
                    x54Var.setAlpha(z ? 1.0f : 0.0f);
                } else {
                    x54Var.setVisibility(0);
                    x54Var.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).setInterpolator(m93.h).withEndAction(new gwc((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.d0 = false;
            }
        }
    }

    public final void m(boolean z) {
        x54 x54Var = this.y;
        if (x54Var == null) {
            return;
        }
        if (z) {
            x54Var.setBackground(new wp3(k()));
        } else {
            x54Var.setBackground(null);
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
            if (childAt instanceof z54) {
                z54 z54Var = (z54) childAt;
                int i3 = 0;
                while (i3 < z54Var.b.getChildCount()) {
                    z54Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) { // from class: s54
                        public final /* synthetic */ a64 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            int i4 = i2;
                            a64 a64Var = this.b;
                            switch (b3) {
                                case 0:
                                    a64Var.h(i4);
                                    break;
                                default:
                                    a64Var.h(i4);
                                    break;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) { // from class: s54
                    public final /* synthetic */ a64 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        int i4 = i2;
                        a64 a64Var = this.b;
                        switch (b3) {
                            case 0:
                                a64Var.h(i4);
                                break;
                            default:
                                a64Var.h(i4);
                                break;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        x54 x54Var = this.I;
        if (x54Var != null) {
            x54Var.setOnClickListener(new xk3(this, (byte) 8));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(cn.M(this.g0), 0, cn.M(11.0f), 0);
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
        x54 x54Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        if (this.w) {
            if (!this.f0 || x57.e0(hwc.w0).a0[5]) {
                this.f0 = false;
                if (arrayList == null) {
                    return;
                }
                int childCount = this.b.getChildCount();
                int i3 = this.L;
                int i4 = childCount - i3;
                x54 x54Var2 = this.I;
                int i5 = i4 - (x54Var2 != null ? 1 : 0);
                if (i5 == 0 && arrayList.size() > 0) {
                    arrayList.size();
                }
                arrayList.size();
                e();
                boolean z3 = hwc.h(hwc.w0).p() || d();
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (i6 < Math.max(arrayList.size(), i5)) {
                    x54 x54Var3 = i6 < i5 ? (x54) this.b.getChildAt(i6 + i3) : null;
                    d84 d84Var = i6 < arrayList.size() ? (d84) arrayList.get(i6) : null;
                    if (d84Var == null) {
                        if (x54Var3 != null) {
                            this.b.removeView(x54Var3);
                        }
                    } else if (d84Var.j == 0) {
                        boolean z4 = d84Var.e;
                        Long l = d84Var.a;
                        if (l != null) {
                            if (x54Var3 == null) {
                                i = i5;
                                x54Var3 = new x54(this, getContext(), d84Var.a.longValue());
                                i(x54Var3);
                                this.b.addView(x54Var3, i3 + i6);
                            } else {
                                i = i5;
                                x54Var3.setAnimatedEmojiDocumentId(l.longValue());
                            }
                            i2 = i3;
                            x54Var = x54Var2;
                            z = z3;
                            z2 = true;
                        } else {
                            i = i5;
                            TLRPC.StickerSet stickerSet = d84Var.b;
                            ArrayList arrayList3 = d84Var.c;
                            if (stickerSet == null) {
                                i2 = i3;
                                x54Var = x54Var2;
                                z = z3;
                            } else {
                                if (arrayList3 != null) {
                                    int i7 = 0;
                                    while (i7 < arrayList3.size()) {
                                        document = (TLRPC.Document) arrayList3.get(i7);
                                        z = z3;
                                        i2 = i3;
                                        x54Var = x54Var2;
                                        if (document.id == stickerSet.thumb_document_id) {
                                            z2 = true;
                                            break;
                                        }
                                        i7++;
                                        z3 = z;
                                        i3 = i2;
                                        x54Var2 = x54Var;
                                    }
                                }
                                i2 = i3;
                                x54Var = x54Var2;
                                z = z3;
                                if (arrayList3 != null) {
                                    z2 = true;
                                    if (arrayList3.size() >= 1) {
                                        document = (TLRPC.Document) arrayList3.get(0);
                                        if (x54Var3 == null) {
                                            x54 x54Var4 = new x54(this, getContext(), document);
                                            i(x54Var4);
                                            this.b.addView(x54Var4, i2 + i6);
                                            x54Var3 = x54Var4;
                                        } else {
                                            x54Var3.setAnimatedEmojiDocument(document);
                                        }
                                        if (document == null) {
                                            x54Var3.setStickerThumb(d84Var);
                                        }
                                    }
                                    document = null;
                                    if (x54Var3 == null) {
                                    }
                                    if (document == null) {
                                    }
                                }
                            }
                            z2 = true;
                            document = null;
                            if (x54Var3 == null) {
                            }
                            if (document == null) {
                            }
                        }
                        x54Var3.a = d84Var.i ? 439488310L : null;
                        x54Var3.g(this.P == i6 ? z2 : false, false);
                        int i8 = this.W;
                        if (i8 == 4) {
                            x54Var3.a((z || z4) ? null : Boolean.TRUE);
                        } else if (i8 == 6 || i8 == 5 || i8 == 7) {
                            x54Var3.a(null);
                        } else if (!z && !z4) {
                            x54Var3.a(Boolean.TRUE);
                        } else if (g(d84Var)) {
                            x54Var3.a(null);
                        } else {
                            x54Var3.a(Boolean.FALSE);
                        }
                        i6++;
                        i5 = i;
                        z3 = z;
                        i3 = i2;
                        x54Var2 = x54Var;
                    } else if (x54Var3 == null) {
                        x54 x54Var5 = new x54(this, getContext(), d84Var.j, false);
                        i(x54Var5);
                        this.b.addView(x54Var5, i3 + i6);
                    } else {
                        x54Var3.setDrawable(getResources().getDrawable(d84Var.j).mutate());
                        x54Var3.d();
                        x54Var3.a(null);
                    }
                    i = i5;
                    i2 = i3;
                    x54Var = x54Var2;
                    z = z3;
                    i6++;
                    i5 = i;
                    z3 = z;
                    i3 = i2;
                    x54Var2 = x54Var;
                }
                x54 x54Var6 = x54Var2;
                if (x54Var6 != null) {
                    x54Var6.bringToFront();
                    if (x54Var6.getAlpha() < 1.0f) {
                        x54Var6.animate().alpha(1.0f).setDuration(cv5.d() ? 0L : 200L).setInterpolator(m93.f).start();
                    }
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    ((x54) arrayList2.get(i9)).getClass();
                    ((x54) arrayList2.get(i9)).c();
                }
                o();
            }
        }
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.V = i;
    }

    public void setPaddingLeft(float f) {
        this.g0 = f;
    }

    public void e() {
    }

    public void i(x54 x54Var) {
    }
}

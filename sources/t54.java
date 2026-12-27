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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class t54 extends zba {
    public static final int[] h0 = {R.drawable.msg_emoji_smiles, R.drawable.msg_emoji_cat, R.drawable.msg_emoji_food, R.drawable.msg_emoji_activities, R.drawable.msg_emoji_travel, R.drawable.msg_emoji_objects, R.drawable.msg_emoji_other, R.drawable.msg_emoji_flags};
    public static final int[] i0 = {R.raw.msg_emoji_smiles, R.raw.msg_emoji_cat, R.raw.msg_emoji_food, R.raw.msg_emoji_activities, R.raw.msg_emoji_travel, R.raw.msg_emoji_objects, R.raw.msg_emoji_other, R.raw.msg_emoji_flags};
    public final q54 H;
    public final q54 I;
    public final s54 J;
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
    public go r;
    public final bqd s;
    public final boolean w;
    public final q54 x;
    public final q54 y;

    public t54(Context context, bqd bqdVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        this.h = !aee.h(aee.w0).p();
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
        this.s = bqdVar;
        this.U = runnable;
        this.W = i;
        this.T = i2;
        this.S = z5;
        m54 m54Var = new m54(this, context, z4, z5);
        this.b = m54Var;
        m54Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            q54 q54Var = new q54(this, context, R.drawable.msg_emoji_stickers, false);
            this.x = q54Var;
            linearLayout.addView(q54Var);
            q54Var.setContentDescription(oo6.M0(2131754751, null));
        }
        int i3 = i == 6 ? R.drawable.emoji_love : i == 3 ? R.drawable.msg_emoji_smiles : R.drawable.msg_emoji_recent;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            q54 q54Var2 = new q54(this, context, i3, false);
            this.y = q54Var2;
            linearLayout2.addView(q54Var2);
            q54Var2.setContentDescription(oo6.M0(2131745925, null));
            q54Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            q54 q54Var3 = new q54(this, context, R.drawable.msg_emoji_gem, false);
            this.H = q54Var3;
            linearLayout3.addView(q54Var3);
            q54Var3.setContentDescription(oo6.M0(2131751098, null));
            q54Var3.setAlpha(0.0f);
            q54Var3.a = 98352451L;
        }
        if (!z4) {
            int i4 = 0;
            while (i4 < 8) {
                q54 q54Var4 = new q54(this, context, h0[i4], i4 == 0);
                q54Var4.setContentDescription(f(i4));
                this.b.addView(q54Var4);
                i4++;
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            s54 s54Var = new s54(this, context);
            this.J = s54Var;
            linearLayout4.addView(s54Var);
            s54Var.h = 3552126;
        }
        this.L = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            q54 q54Var5 = new q54(this, context, R.drawable.smiles_tab_settings, true);
            this.I = q54Var5;
            linearLayout5.addView(q54Var5);
            q54Var5.setContentDescription(oo6.M0(2131745051, null));
            q54Var5.a = 1434631203L;
            q54Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return oo6.M0(2131751118, null);
            case 1:
                return oo6.M0(2131751117, null);
            case 2:
                return oo6.M0(2131751116, null);
            case 3:
                return oo6.M0(2131751115, null);
            case 4:
                return oo6.M0(2131751114, null);
            case 5:
                return oo6.M0(2131751113, null);
            case 6:
                return oo6.M0(2131751112, null);
            case 7:
                return oo6.M0(2131751111, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(w74 w74Var) {
        return w74Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return fqd.m0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        int i2;
        boolean z2 = z && !this.f0;
        q54 q54Var = this.x;
        if (q54Var != null) {
            i++;
        }
        if (!this.c0 || q54Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.P;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof s54) {
                s54 s54Var = (s54) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < s54Var.b.getChildCount()) {
                    View childAt2 = s54Var.b.getChildAt(i6);
                    if (childAt2 instanceof q54) {
                        ((q54) childAt2).g(i == i7, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof q54) {
                    ((q54) childAt).g(i == i5, z2);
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
        s54 s54Var2 = this.J;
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
                ofFloat.addUpdateListener(new c12(this, f, f2, b));
                this.M.setDuration(350L);
                this.M.setInterpolator(c93.h);
                this.M.start();
            } else {
                this.O = 1.0f;
                this.N = an.V1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (s54Var2 != null) {
                boolean z3 = this.P == 1 || this.h;
                if (z3 != s54Var2.n) {
                    s54Var2.n = z3;
                    if (!z3) {
                        s54Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = s54Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(s54Var2.r, z3 ? 1.0f : 0.0f);
                        s54Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new uu1(s54Var2, (byte) 27));
                        s54Var2.c.setDuration(475L);
                        s54Var2.c.setInterpolator(c93.h);
                        s54Var2.c.start();
                    } else {
                        s54Var2.r = z3 ? 1.0f : 0.0f;
                        s54Var2.invalidate();
                        s54Var2.requestLayout();
                        s54Var2.c();
                        s54Var2.s.b.invalidate();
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
            if (s54Var2 != null && this.P == 1 && i >= 1 && i <= s54Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                s54Var2.b(an.M(i9 - 6), an.M(i9 + 24));
            }
            this.Q = i;
        }
    }

    public final int k() {
        boolean z = this.S;
        bqd bqdVar = this.s;
        if (z) {
            return fr2.p(fqd.u0(fqd.Fl, bqdVar), 12);
        }
        int i = this.W;
        return (i == 5 || i == 7) ? fqd.q1(0.09f, this.T) : fqd.q1(0.18f, fqd.u0(fqd.yf, bqdVar));
    }

    public final void l(boolean z) {
        q54 q54Var = this.H;
        if (q54Var != null) {
            boolean z2 = this.d0;
            if (z2 || this.e0 != z) {
                this.e0 = z;
                if (z2) {
                    q54Var.setVisibility(z ? 0 : 8);
                    q54Var.setAlpha(z ? 1.0f : 0.0f);
                } else {
                    q54Var.setVisibility(0);
                    q54Var.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).setInterpolator(c93.h).withEndAction(new zde((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.d0 = false;
            }
        }
    }

    public final void m(boolean z) {
        q54 q54Var = this.y;
        if (q54Var == null) {
            return;
        }
        if (z) {
            q54Var.setBackground(new op3(k()));
        } else {
            q54Var.setBackground(null);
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
            if (childAt instanceof s54) {
                s54 s54Var = (s54) childAt;
                int i3 = 0;
                while (i3 < s54Var.b.getChildCount()) {
                    s54Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) { // from class: l54
                        public final /* synthetic */ t54 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            int i4 = i2;
                            t54 t54Var = this.b;
                            switch (b3) {
                                case 0:
                                    t54Var.h(i4);
                                    break;
                                default:
                                    t54Var.h(i4);
                                    break;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) { // from class: l54
                    public final /* synthetic */ t54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        int i4 = i2;
                        t54 t54Var = this.b;
                        switch (b3) {
                            case 0:
                                t54Var.h(i4);
                                break;
                            default:
                                t54Var.h(i4);
                                break;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        q54 q54Var = this.I;
        if (q54Var != null) {
            q54Var.setOnClickListener(new ok3(this, (byte) 8));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(an.M(this.g0), 0, an.M(11.0f), 0);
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
        q54 q54Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        if (this.w) {
            if (!this.f0 || c57.e0(aee.w0).a0[5]) {
                this.f0 = false;
                if (arrayList == null) {
                    return;
                }
                int childCount = this.b.getChildCount();
                int i3 = this.L;
                int i4 = childCount - i3;
                q54 q54Var2 = this.I;
                int i5 = i4 - (q54Var2 != null ? 1 : 0);
                if (i5 == 0 && arrayList.size() > 0) {
                    arrayList.size();
                }
                arrayList.size();
                e();
                boolean z3 = aee.h(aee.w0).p() || d();
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (i6 < Math.max(arrayList.size(), i5)) {
                    q54 q54Var3 = i6 < i5 ? (q54) this.b.getChildAt(i6 + i3) : null;
                    w74 w74Var = i6 < arrayList.size() ? (w74) arrayList.get(i6) : null;
                    if (w74Var == null) {
                        if (q54Var3 != null) {
                            this.b.removeView(q54Var3);
                        }
                    } else if (w74Var.j == 0) {
                        boolean z4 = w74Var.e;
                        Long l = w74Var.a;
                        if (l != null) {
                            if (q54Var3 == null) {
                                i = i5;
                                q54Var3 = new q54(this, getContext(), w74Var.a.longValue());
                                i(q54Var3);
                                this.b.addView(q54Var3, i3 + i6);
                            } else {
                                i = i5;
                                q54Var3.setAnimatedEmojiDocumentId(l.longValue());
                            }
                            i2 = i3;
                            q54Var = q54Var2;
                            z = z3;
                            z2 = true;
                        } else {
                            i = i5;
                            TLRPC.StickerSet stickerSet = w74Var.b;
                            ArrayList arrayList3 = w74Var.c;
                            if (stickerSet == null) {
                                i2 = i3;
                                q54Var = q54Var2;
                                z = z3;
                            } else {
                                if (arrayList3 != null) {
                                    int i7 = 0;
                                    while (i7 < arrayList3.size()) {
                                        document = (TLRPC.Document) arrayList3.get(i7);
                                        z = z3;
                                        i2 = i3;
                                        q54Var = q54Var2;
                                        if (document.id == stickerSet.thumb_document_id) {
                                            z2 = true;
                                            break;
                                        }
                                        i7++;
                                        z3 = z;
                                        i3 = i2;
                                        q54Var2 = q54Var;
                                    }
                                }
                                i2 = i3;
                                q54Var = q54Var2;
                                z = z3;
                                if (arrayList3 != null) {
                                    z2 = true;
                                    if (arrayList3.size() >= 1) {
                                        document = (TLRPC.Document) arrayList3.get(0);
                                        if (q54Var3 == null) {
                                            q54 q54Var4 = new q54(this, getContext(), document);
                                            i(q54Var4);
                                            this.b.addView(q54Var4, i2 + i6);
                                            q54Var3 = q54Var4;
                                        } else {
                                            q54Var3.setAnimatedEmojiDocument(document);
                                        }
                                        if (document == null) {
                                            q54Var3.setStickerThumb(w74Var);
                                        }
                                    }
                                    document = null;
                                    if (q54Var3 == null) {
                                    }
                                    if (document == null) {
                                    }
                                }
                            }
                            z2 = true;
                            document = null;
                            if (q54Var3 == null) {
                            }
                            if (document == null) {
                            }
                        }
                        q54Var3.a = w74Var.i ? 439488310L : null;
                        q54Var3.g(this.P == i6 ? z2 : false, false);
                        int i8 = this.W;
                        if (i8 == 4) {
                            q54Var3.a((z || z4) ? null : Boolean.TRUE);
                        } else if (i8 == 6 || i8 == 5 || i8 == 7) {
                            q54Var3.a(null);
                        } else if (!z && !z4) {
                            q54Var3.a(Boolean.TRUE);
                        } else if (g(w74Var)) {
                            q54Var3.a(null);
                        } else {
                            q54Var3.a(Boolean.FALSE);
                        }
                        i6++;
                        i5 = i;
                        z3 = z;
                        i3 = i2;
                        q54Var2 = q54Var;
                    } else if (q54Var3 == null) {
                        q54 q54Var5 = new q54(this, getContext(), w74Var.j, false);
                        i(q54Var5);
                        this.b.addView(q54Var5, i3 + i6);
                    } else {
                        q54Var3.setDrawable(getResources().getDrawable(w74Var.j).mutate());
                        q54Var3.d();
                        q54Var3.a(null);
                    }
                    i = i5;
                    i2 = i3;
                    q54Var = q54Var2;
                    z = z3;
                    i6++;
                    i5 = i;
                    z3 = z;
                    i3 = i2;
                    q54Var2 = q54Var;
                }
                q54 q54Var6 = q54Var2;
                if (q54Var6 != null) {
                    q54Var6.bringToFront();
                    if (q54Var6.getAlpha() < 1.0f) {
                        q54Var6.animate().alpha(1.0f).setDuration(ru5.d() ? 0L : 200L).setInterpolator(c93.f).start();
                    }
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    ((q54) arrayList2.get(i9)).getClass();
                    ((q54) arrayList2.get(i9)).c();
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

    public void i(q54 q54Var) {
    }
}

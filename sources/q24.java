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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class q24 extends g3a {
    public static final int[] h0 = {R.drawable.msg_emoji_smiles, R.drawable.msg_emoji_cat, R.drawable.msg_emoji_food, R.drawable.msg_emoji_activities, R.drawable.msg_emoji_travel, R.drawable.msg_emoji_objects, R.drawable.msg_emoji_other, R.drawable.msg_emoji_flags};
    public static final int[] i0 = {R.raw.msg_emoji_smiles, R.raw.msg_emoji_cat, R.raw.msg_emoji_food, R.raw.msg_emoji_activities, R.raw.msg_emoji_travel, R.raw.msg_emoji_objects, R.raw.msg_emoji_other, R.raw.msg_emoji_flags};
    public final n24 H;
    public final n24 I;
    public final p24 J;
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
    public sn r;
    public final wie s;
    public final boolean w;
    public final n24 x;
    public final n24 y;

    public q24(Context context, wie wieVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        this.h = !b6f.h(b6f.w0).p();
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
        this.s = wieVar;
        this.U = runnable;
        this.W = i;
        this.T = i2;
        this.S = z5;
        j24 j24Var = new j24(this, context, z4, z5);
        this.b = j24Var;
        j24Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            n24 n24Var = new n24(this, context, R.drawable.msg_emoji_stickers, false);
            this.x = n24Var;
            linearLayout.addView(n24Var);
            n24Var.setContentDescription(ki6.M0(2131754751, null));
        }
        int i3 = i == 6 ? R.drawable.emoji_love : i == 3 ? R.drawable.msg_emoji_smiles : R.drawable.msg_emoji_recent;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            n24 n24Var2 = new n24(this, context, i3, false);
            this.y = n24Var2;
            linearLayout2.addView(n24Var2);
            n24Var2.setContentDescription(ki6.M0(2131745925, null));
            n24Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            n24 n24Var3 = new n24(this, context, R.drawable.msg_emoji_gem, false);
            this.H = n24Var3;
            linearLayout3.addView(n24Var3);
            n24Var3.setContentDescription(ki6.M0(2131751098, null));
            n24Var3.setAlpha(0.0f);
            n24Var3.a = 98352451L;
        }
        if (!z4) {
            int i4 = 0;
            while (i4 < 8) {
                n24 n24Var4 = new n24(this, context, h0[i4], i4 == 0);
                n24Var4.setContentDescription(f(i4));
                this.b.addView(n24Var4);
                i4++;
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            p24 p24Var = new p24(this, context);
            this.J = p24Var;
            linearLayout4.addView(p24Var);
            p24Var.h = 3552126;
        }
        this.L = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            n24 n24Var5 = new n24(this, context, R.drawable.smiles_tab_settings, true);
            this.I = n24Var5;
            linearLayout5.addView(n24Var5);
            n24Var5.setContentDescription(ki6.M0(2131745051, null));
            n24Var5.a = 1434631203L;
            n24Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return ki6.M0(2131751118, null);
            case 1:
                return ki6.M0(2131751117, null);
            case 2:
                return ki6.M0(2131751116, null);
            case 3:
                return ki6.M0(2131751115, null);
            case 4:
                return ki6.M0(2131751114, null);
            case 5:
                return ki6.M0(2131751113, null);
            case 6:
                return ki6.M0(2131751112, null);
            case 7:
                return ki6.M0(2131751111, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(i44 i44Var) {
        return i44Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return aje.m0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        int i2;
        boolean z2 = z && !this.f0;
        n24 n24Var = this.x;
        if (n24Var != null) {
            i++;
        }
        if (!this.c0 || n24Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.P;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof p24) {
                p24 p24Var = (p24) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < p24Var.b.getChildCount()) {
                    View childAt2 = p24Var.b.getChildAt(i6);
                    if (childAt2 instanceof n24) {
                        ((n24) childAt2).g(i == i7, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof n24) {
                    ((n24) childAt).g(i == i5, z2);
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
        p24 p24Var2 = this.J;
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
                ofFloat.addUpdateListener(new iz1(this, f, f2, b));
                this.M.setDuration(350L);
                this.M.setInterpolator(h63.h);
                this.M.start();
            } else {
                this.O = 1.0f;
                this.N = nm.V1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (p24Var2 != null) {
                boolean z3 = this.P == 1 || this.h;
                if (z3 != p24Var2.n) {
                    p24Var2.n = z3;
                    if (!z3) {
                        p24Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = p24Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(p24Var2.r, z3 ? 1.0f : 0.0f);
                        p24Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new ht1(p24Var2, (byte) 27));
                        p24Var2.c.setDuration(475L);
                        p24Var2.c.setInterpolator(h63.h);
                        p24Var2.c.start();
                    } else {
                        p24Var2.r = z3 ? 1.0f : 0.0f;
                        p24Var2.invalidate();
                        p24Var2.requestLayout();
                        p24Var2.c();
                        p24Var2.s.b.invalidate();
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
            if (p24Var2 != null && this.P == 1 && i >= 1 && i <= p24Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                p24Var2.b(nm.M(i9 - 6), nm.M(i9 + 24));
            }
            this.Q = i;
        }
    }

    public final int k() {
        boolean z = this.S;
        wie wieVar = this.s;
        if (z) {
            return ro2.p(aje.u0(aje.Fl, wieVar), 12);
        }
        int i = this.W;
        return (i == 5 || i == 7) ? aje.q1(0.09f, this.T) : aje.q1(0.18f, aje.u0(aje.yf, wieVar));
    }

    public final void l(boolean z) {
        n24 n24Var = this.H;
        if (n24Var != null) {
            boolean z2 = this.d0;
            if (z2 || this.e0 != z) {
                this.e0 = z;
                if (z2) {
                    n24Var.setVisibility(z ? 0 : 8);
                    n24Var.setAlpha(z ? 1.0f : 0.0f);
                } else {
                    n24Var.setVisibility(0);
                    n24Var.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).setInterpolator(h63.h).withEndAction(new a6f(this, z, (byte) 16)).start();
                }
                this.b.requestLayout();
                this.d0 = false;
            }
        }
    }

    public final void m(boolean z) {
        n24 n24Var = this.y;
        if (n24Var == null) {
            return;
        }
        if (z) {
            n24Var.setBackground(new pm3(k()));
        } else {
            n24Var.setBackground(null);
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
            if (childAt instanceof p24) {
                p24 p24Var = (p24) childAt;
                int i3 = 0;
                while (i3 < p24Var.b.getChildCount()) {
                    p24Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) { // from class: i24
                        public final /* synthetic */ q24 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            int i4 = i2;
                            q24 q24Var = this.b;
                            switch (b3) {
                                case 0:
                                    q24Var.h(i4);
                                    break;
                                default:
                                    q24Var.h(i4);
                                    break;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) { // from class: i24
                    public final /* synthetic */ q24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        int i4 = i2;
                        q24 q24Var = this.b;
                        switch (b3) {
                            case 0:
                                q24Var.h(i4);
                                break;
                            default:
                                q24Var.h(i4);
                                break;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        n24 n24Var = this.I;
        if (n24Var != null) {
            n24Var.setOnClickListener(new th3(this, (byte) 8));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(nm.M(this.g0), 0, nm.M(11.0f), 0);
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
        n24 n24Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        if (this.w) {
            if (!this.f0 || sy6.e0(b6f.w0).a0[5]) {
                this.f0 = false;
                if (arrayList == null) {
                    return;
                }
                int childCount = this.b.getChildCount();
                int i3 = this.L;
                int i4 = childCount - i3;
                n24 n24Var2 = this.I;
                int i5 = i4 - (n24Var2 != null ? 1 : 0);
                if (i5 == 0 && arrayList.size() > 0) {
                    arrayList.size();
                }
                arrayList.size();
                e();
                boolean z3 = b6f.h(b6f.w0).p() || d();
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (i6 < Math.max(arrayList.size(), i5)) {
                    n24 n24Var3 = i6 < i5 ? (n24) this.b.getChildAt(i6 + i3) : null;
                    i44 i44Var = i6 < arrayList.size() ? (i44) arrayList.get(i6) : null;
                    if (i44Var == null) {
                        if (n24Var3 != null) {
                            this.b.removeView(n24Var3);
                        }
                    } else if (i44Var.j == 0) {
                        boolean z4 = i44Var.e;
                        Long l = i44Var.a;
                        if (l != null) {
                            if (n24Var3 == null) {
                                i = i5;
                                n24Var3 = new n24(this, getContext(), i44Var.a.longValue());
                                i(n24Var3);
                                this.b.addView(n24Var3, i3 + i6);
                            } else {
                                i = i5;
                                n24Var3.setAnimatedEmojiDocumentId(l.longValue());
                            }
                            i2 = i3;
                            n24Var = n24Var2;
                            z = z3;
                            z2 = true;
                        } else {
                            i = i5;
                            TLRPC.StickerSet stickerSet = i44Var.b;
                            ArrayList arrayList3 = i44Var.c;
                            if (stickerSet == null) {
                                i2 = i3;
                                n24Var = n24Var2;
                                z = z3;
                            } else {
                                if (arrayList3 != null) {
                                    int i7 = 0;
                                    while (i7 < arrayList3.size()) {
                                        document = (TLRPC.Document) arrayList3.get(i7);
                                        z = z3;
                                        i2 = i3;
                                        n24Var = n24Var2;
                                        if (document.id == stickerSet.thumb_document_id) {
                                            z2 = true;
                                            break;
                                        }
                                        i7++;
                                        z3 = z;
                                        i3 = i2;
                                        n24Var2 = n24Var;
                                    }
                                }
                                i2 = i3;
                                n24Var = n24Var2;
                                z = z3;
                                if (arrayList3 != null) {
                                    z2 = true;
                                    if (arrayList3.size() >= 1) {
                                        document = (TLRPC.Document) arrayList3.get(0);
                                        if (n24Var3 == null) {
                                            n24 n24Var4 = new n24(this, getContext(), document);
                                            i(n24Var4);
                                            this.b.addView(n24Var4, i2 + i6);
                                            n24Var3 = n24Var4;
                                        } else {
                                            n24Var3.setAnimatedEmojiDocument(document);
                                        }
                                        if (document == null) {
                                            n24Var3.setStickerThumb(i44Var);
                                        }
                                    }
                                    document = null;
                                    if (n24Var3 == null) {
                                    }
                                    if (document == null) {
                                    }
                                }
                            }
                            z2 = true;
                            document = null;
                            if (n24Var3 == null) {
                            }
                            if (document == null) {
                            }
                        }
                        n24Var3.a = i44Var.i ? 439488310L : null;
                        n24Var3.g(this.P == i6 ? z2 : false, false);
                        int i8 = this.W;
                        if (i8 == 4) {
                            n24Var3.a((z || z4) ? null : Boolean.TRUE);
                        } else if (i8 == 6 || i8 == 5 || i8 == 7) {
                            n24Var3.a(null);
                        } else if (!z && !z4) {
                            n24Var3.a(Boolean.TRUE);
                        } else if (g(i44Var)) {
                            n24Var3.a(null);
                        } else {
                            n24Var3.a(Boolean.FALSE);
                        }
                        i6++;
                        i5 = i;
                        z3 = z;
                        i3 = i2;
                        n24Var2 = n24Var;
                    } else if (n24Var3 == null) {
                        n24 n24Var5 = new n24(this, getContext(), i44Var.j, false);
                        i(n24Var5);
                        this.b.addView(n24Var5, i3 + i6);
                    } else {
                        n24Var3.setDrawable(getResources().getDrawable(i44Var.j).mutate());
                        n24Var3.d();
                        n24Var3.a(null);
                    }
                    i = i5;
                    i2 = i3;
                    n24Var = n24Var2;
                    z = z3;
                    i6++;
                    i5 = i;
                    z3 = z;
                    i3 = i2;
                    n24Var2 = n24Var;
                }
                n24 n24Var6 = n24Var2;
                if (n24Var6 != null) {
                    n24Var6.bringToFront();
                    if (n24Var6.getAlpha() < 1.0f) {
                        n24Var6.animate().alpha(1.0f).setDuration(ep5.d() ? 0L : 200L).setInterpolator(h63.f).start();
                    }
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    ((n24) arrayList2.get(i9)).getClass();
                    ((n24) arrayList2.get(i9)).c();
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

    public void i(n24 n24Var) {
    }
}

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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class t44 extends sba {
    public static final int[] h0 = {R.drawable.msg_emoji_smiles, R.drawable.msg_emoji_cat, R.drawable.msg_emoji_food, R.drawable.msg_emoji_activities, R.drawable.msg_emoji_travel, R.drawable.msg_emoji_objects, R.drawable.msg_emoji_other, R.drawable.msg_emoji_flags};
    public static final int[] i0 = {R.raw.msg_emoji_smiles, R.raw.msg_emoji_cat, R.raw.msg_emoji_food, R.raw.msg_emoji_activities, R.raw.msg_emoji_travel, R.raw.msg_emoji_objects, R.raw.msg_emoji_other, R.raw.msg_emoji_flags};
    public final q44 H;
    public final q44 I;
    public final s44 J;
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
    public hn r;
    public final f6c s;
    public final boolean w;
    public final q44 x;
    public final q44 y;

    public t44(Context context, f6c f6cVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        this.h = !ztc.h(ztc.w0).p();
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
        this.s = f6cVar;
        this.U = runnable;
        this.W = i;
        this.T = i2;
        this.S = z5;
        m44 m44Var = new m44(this, context, z4, z5);
        this.b = m44Var;
        m44Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            q44 q44Var = new q44(this, context, R.drawable.msg_emoji_stickers, false);
            this.x = q44Var;
            linearLayout.addView(q44Var);
            q44Var.setContentDescription(on6.M0(2131754751, null));
        }
        int i3 = i == 6 ? R.drawable.emoji_love : i == 3 ? R.drawable.msg_emoji_smiles : R.drawable.msg_emoji_recent;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            q44 q44Var2 = new q44(this, context, i3, false);
            this.y = q44Var2;
            linearLayout2.addView(q44Var2);
            q44Var2.setContentDescription(on6.M0(2131745967, null));
            q44Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            q44 q44Var3 = new q44(this, context, R.drawable.msg_emoji_gem, false);
            this.H = q44Var3;
            linearLayout3.addView(q44Var3);
            q44Var3.setContentDescription(on6.M0(2131751134, null));
            q44Var3.setAlpha(0.0f);
            q44Var3.a = 98352451L;
        }
        if (!z4) {
            int i4 = 0;
            while (i4 < 8) {
                q44 q44Var4 = new q44(this, context, h0[i4], i4 == 0);
                q44Var4.setContentDescription(f(i4));
                this.b.addView(q44Var4);
                i4++;
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            s44 s44Var = new s44(this, context);
            this.J = s44Var;
            linearLayout4.addView(s44Var);
            s44Var.h = 3552126;
        }
        this.L = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            q44 q44Var5 = new q44(this, context, R.drawable.smiles_tab_settings, true);
            this.I = q44Var5;
            linearLayout5.addView(q44Var5);
            q44Var5.setContentDescription(on6.M0(2131745093, null));
            q44Var5.a = 1434631203L;
            q44Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return on6.M0(2131751154, null);
            case 1:
                return on6.M0(2131751153, null);
            case 2:
                return on6.M0(2131751152, null);
            case 3:
                return on6.M0(2131751151, null);
            case 4:
                return on6.M0(2131751150, null);
            case 5:
                return on6.M0(2131751149, null);
            case 6:
                return on6.M0(2131751148, null);
            case 7:
                return on6.M0(2131751147, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(w64 w64Var) {
        return w64Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return j6c.l0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        int i2;
        boolean z2 = z && !this.f0;
        q44 q44Var = this.x;
        if (q44Var != null) {
            i++;
        }
        if (!this.c0 || q44Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.P;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof s44) {
                s44 s44Var = (s44) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < s44Var.b.getChildCount()) {
                    View childAt2 = s44Var.b.getChildAt(i6);
                    if (childAt2 instanceof q44) {
                        ((q44) childAt2).g(i == i7, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof q44) {
                    ((q44) childAt).g(i == i5, z2);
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
        s44 s44Var2 = this.J;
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
                ofFloat.addUpdateListener(new m02(this, f, f2, b));
                this.M.setDuration(350L);
                this.M.setInterpolator(i83.h);
                this.M.start();
            } else {
                this.O = 1.0f;
                this.N = cm.U1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (s44Var2 != null) {
                boolean z3 = this.P == 1 || this.h;
                if (z3 != s44Var2.n) {
                    s44Var2.n = z3;
                    if (!z3) {
                        s44Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = s44Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(s44Var2.r, z3 ? 1.0f : 0.0f);
                        s44Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new h12(s44Var2, (byte) 26));
                        s44Var2.c.setDuration(475L);
                        s44Var2.c.setInterpolator(i83.h);
                        s44Var2.c.start();
                    } else {
                        s44Var2.r = z3 ? 1.0f : 0.0f;
                        s44Var2.invalidate();
                        s44Var2.requestLayout();
                        s44Var2.c();
                        s44Var2.s.b.invalidate();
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
            if (s44Var2 != null && this.P == 1 && i >= 1 && i <= s44Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                s44Var2.b(cm.M(i9 - 6), cm.M(i9 + 24));
            }
            this.Q = i;
        }
    }

    public final int k() {
        boolean z = this.S;
        f6c f6cVar = this.s;
        if (z) {
            return lq2.o(j6c.u0(j6c.Fl, f6cVar), 12);
        }
        int i = this.W;
        return (i == 5 || i == 7) ? j6c.p1(0.09f, this.T) : j6c.p1(0.18f, j6c.u0(j6c.yf, f6cVar));
    }

    public final void l(boolean z) {
        q44 q44Var = this.H;
        if (q44Var != null) {
            boolean z2 = this.d0;
            if (z2 || this.e0 != z) {
                this.e0 = z;
                if (z2) {
                    q44Var.setVisibility(z ? 0 : 8);
                    q44Var.setAlpha(z ? 1.0f : 0.0f);
                } else {
                    q44Var.setVisibility(0);
                    q44Var.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).setInterpolator(i83.h).withEndAction(new ytc((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.d0 = false;
            }
        }
    }

    public final void m(boolean z) {
        q44 q44Var = this.y;
        if (q44Var == null) {
            return;
        }
        if (z) {
            q44Var.setBackground(new ro3(k()));
        } else {
            q44Var.setBackground(null);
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
            if (childAt instanceof s44) {
                s44 s44Var = (s44) childAt;
                int i3 = 0;
                while (i3 < s44Var.b.getChildCount()) {
                    s44Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) { // from class: l44
                        public final /* synthetic */ t44 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            int i4 = i2;
                            t44 t44Var = this.b;
                            switch (b3) {
                                case 0:
                                    t44Var.h(i4);
                                    break;
                                default:
                                    t44Var.h(i4);
                                    break;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) { // from class: l44
                    public final /* synthetic */ t44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        int i4 = i2;
                        t44 t44Var = this.b;
                        switch (b3) {
                            case 0:
                                t44Var.h(i4);
                                break;
                            default:
                                t44Var.h(i4);
                                break;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        q44 q44Var = this.I;
        if (q44Var != null) {
            q44Var.setOnClickListener(new kk3(this, (byte) 7));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(cm.M(this.g0), 0, cm.M(11.0f), 0);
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
        q44 q44Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        if (this.w) {
            if (!this.f0 || l47.d0(ztc.w0).a0[5]) {
                this.f0 = false;
                if (arrayList == null) {
                    return;
                }
                int childCount = this.b.getChildCount();
                int i3 = this.L;
                int i4 = childCount - i3;
                q44 q44Var2 = this.I;
                int i5 = i4 - (q44Var2 != null ? 1 : 0);
                if (i5 == 0 && arrayList.size() > 0) {
                    arrayList.size();
                }
                arrayList.size();
                e();
                boolean z3 = ztc.h(ztc.w0).p() || d();
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (i6 < Math.max(arrayList.size(), i5)) {
                    q44 q44Var3 = i6 < i5 ? (q44) this.b.getChildAt(i6 + i3) : null;
                    w64 w64Var = i6 < arrayList.size() ? (w64) arrayList.get(i6) : null;
                    if (w64Var == null) {
                        if (q44Var3 != null) {
                            this.b.removeView(q44Var3);
                        }
                    } else if (w64Var.j == 0) {
                        boolean z4 = w64Var.e;
                        Long l = w64Var.a;
                        if (l != null) {
                            if (q44Var3 == null) {
                                i = i5;
                                q44Var3 = new q44(this, getContext(), w64Var.a.longValue());
                                i(q44Var3);
                                this.b.addView(q44Var3, i3 + i6);
                            } else {
                                i = i5;
                                q44Var3.setAnimatedEmojiDocumentId(l.longValue());
                            }
                            i2 = i3;
                            q44Var = q44Var2;
                            z = z3;
                            z2 = true;
                        } else {
                            i = i5;
                            TLRPC.StickerSet stickerSet = w64Var.b;
                            ArrayList arrayList3 = w64Var.c;
                            if (stickerSet == null) {
                                i2 = i3;
                                q44Var = q44Var2;
                                z = z3;
                            } else {
                                if (arrayList3 != null) {
                                    int i7 = 0;
                                    while (i7 < arrayList3.size()) {
                                        document = (TLRPC.Document) arrayList3.get(i7);
                                        z = z3;
                                        i2 = i3;
                                        q44Var = q44Var2;
                                        if (document.id == stickerSet.thumb_document_id) {
                                            z2 = true;
                                            break;
                                        }
                                        i7++;
                                        z3 = z;
                                        i3 = i2;
                                        q44Var2 = q44Var;
                                    }
                                }
                                i2 = i3;
                                q44Var = q44Var2;
                                z = z3;
                                if (arrayList3 != null) {
                                    z2 = true;
                                    if (arrayList3.size() >= 1) {
                                        document = (TLRPC.Document) arrayList3.get(0);
                                        if (q44Var3 == null) {
                                            q44 q44Var4 = new q44(this, getContext(), document);
                                            i(q44Var4);
                                            this.b.addView(q44Var4, i2 + i6);
                                            q44Var3 = q44Var4;
                                        } else {
                                            q44Var3.setAnimatedEmojiDocument(document);
                                        }
                                        if (document == null) {
                                            q44Var3.setStickerThumb(w64Var);
                                        }
                                    }
                                    document = null;
                                    if (q44Var3 == null) {
                                    }
                                    if (document == null) {
                                    }
                                }
                            }
                            z2 = true;
                            document = null;
                            if (q44Var3 == null) {
                            }
                            if (document == null) {
                            }
                        }
                        q44Var3.a = w64Var.i ? 439488310L : null;
                        q44Var3.g(this.P == i6 ? z2 : false, false);
                        int i8 = this.W;
                        if (i8 == 4) {
                            q44Var3.a((z || z4) ? null : Boolean.TRUE);
                        } else if (i8 == 6 || i8 == 5 || i8 == 7) {
                            q44Var3.a(null);
                        } else if (!z && !z4) {
                            q44Var3.a(Boolean.TRUE);
                        } else if (g(w64Var)) {
                            q44Var3.a(null);
                        } else {
                            q44Var3.a(Boolean.FALSE);
                        }
                        i6++;
                        i5 = i;
                        z3 = z;
                        i3 = i2;
                        q44Var2 = q44Var;
                    } else if (q44Var3 == null) {
                        q44 q44Var5 = new q44(this, getContext(), w64Var.j, false);
                        i(q44Var5);
                        this.b.addView(q44Var5, i3 + i6);
                    } else {
                        q44Var3.setDrawable(getResources().getDrawable(w64Var.j).mutate());
                        q44Var3.d();
                        q44Var3.a(null);
                    }
                    i = i5;
                    i2 = i3;
                    q44Var = q44Var2;
                    z = z3;
                    i6++;
                    i5 = i;
                    z3 = z;
                    i3 = i2;
                    q44Var2 = q44Var;
                }
                q44 q44Var6 = q44Var2;
                if (q44Var6 != null) {
                    q44Var6.bringToFront();
                    if (q44Var6.getAlpha() < 1.0f) {
                        q44Var6.animate().alpha(1.0f).setDuration(vt5.d() ? 0L : 200L).setInterpolator(i83.f).start();
                    }
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    ((q44) arrayList2.get(i9)).getClass();
                    ((q44) arrayList2.get(i9)).c();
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

    public void i(q44 q44Var) {
    }
}

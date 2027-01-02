// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hz3 extends vu9 {
    public static final int[] h0 = {R.drawable.msg_emoji_smiles, R.drawable.msg_emoji_cat, R.drawable.msg_emoji_food, R.drawable.msg_emoji_activities, R.drawable.msg_emoji_travel, R.drawable.msg_emoji_objects, R.drawable.msg_emoji_other, R.drawable.msg_emoji_flags};
    public static final int[] i0 = {R.raw.msg_emoji_smiles, R.raw.msg_emoji_cat, R.raw.msg_emoji_food, R.raw.msg_emoji_activities, R.raw.msg_emoji_travel, R.raw.msg_emoji_objects, R.raw.msg_emoji_other, R.raw.msg_emoji_flags};
    public final ez3 H;
    public final ez3 I;
    public final gz3 J;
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
    public un r;
    public final ave s;
    public final boolean w;
    public final ez3 x;
    public final ez3 y;

    public hz3(Context context, ave aveVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        this.h = !yhf.h(yhf.w0).p();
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
        this.s = aveVar;
        this.U = runnable;
        this.W = i;
        this.T = i2;
        this.S = z5;
        bz3 bz3Var = new bz3(this, context, z4, z5);
        this.b = bz3Var;
        bz3Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            ez3 ez3Var = new ez3(this, context, R.drawable.msg_emoji_stickers, false);
            this.x = ez3Var;
            linearLayout.addView(ez3Var);
            ez3Var.setContentDescription(md6.M0(2131754751, null));
        }
        int i3 = i == 6 ? R.drawable.emoji_love : i == 3 ? R.drawable.msg_emoji_smiles : R.drawable.msg_emoji_recent;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            ez3 ez3Var2 = new ez3(this, context, i3, false);
            this.y = ez3Var2;
            linearLayout2.addView(ez3Var2);
            ez3Var2.setContentDescription(md6.M0(2131745892, null));
            ez3Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            ez3 ez3Var3 = new ez3(this, context, R.drawable.msg_emoji_gem, false);
            this.H = ez3Var3;
            linearLayout3.addView(ez3Var3);
            ez3Var3.setContentDescription(md6.M0(2131751098, null));
            ez3Var3.setAlpha(0.0f);
            ez3Var3.a = 98352451L;
        }
        if (!z4) {
            int i4 = 0;
            while (i4 < 8) {
                ez3 ez3Var4 = new ez3(this, context, h0[i4], i4 == 0);
                ez3Var4.setContentDescription(f(i4));
                this.b.addView(ez3Var4);
                i4++;
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            gz3 gz3Var = new gz3(this, context);
            this.J = gz3Var;
            linearLayout4.addView(gz3Var);
            gz3Var.h = 3552126;
        }
        this.L = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            ez3 ez3Var5 = new ez3(this, context, R.drawable.smiles_tab_settings, true);
            this.I = ez3Var5;
            linearLayout5.addView(ez3Var5);
            ez3Var5.setContentDescription(md6.M0(2131745018, null));
            ez3Var5.a = 1434631203L;
            ez3Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return md6.M0(2131751118, null);
            case 1:
                return md6.M0(2131751117, null);
            case 2:
                return md6.M0(2131751116, null);
            case 3:
                return md6.M0(2131751115, null);
            case 4:
                return md6.M0(2131751114, null);
            case 5:
                return md6.M0(2131751113, null);
            case 6:
                return md6.M0(2131751112, null);
            case 7:
                return md6.M0(2131751111, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(x04 x04Var) {
        return x04Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return eve.m0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        int i2;
        boolean z2 = z && !this.f0;
        ez3 ez3Var = this.x;
        if (ez3Var != null) {
            i++;
        }
        if (!this.c0 || ez3Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.P;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof gz3) {
                gz3 gz3Var = (gz3) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < gz3Var.b.getChildCount()) {
                    View childAt2 = gz3Var.b.getChildAt(i6);
                    if (childAt2 instanceof ez3) {
                        ((ez3) childAt2).g(i == i7, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof ez3) {
                    ((ez3) childAt).g(i == i5, z2);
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
        gz3 gz3Var2 = this.J;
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
                ofFloat.addUpdateListener(new ux1(this, f, f2, b));
                this.M.setDuration(350L);
                this.M.setInterpolator(q33.h);
                this.M.start();
            } else {
                this.O = 1.0f;
                this.N = pm.V1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (gz3Var2 != null) {
                boolean z3 = this.P == 1 || this.h;
                if (z3 != gz3Var2.n) {
                    gz3Var2.n = z3;
                    if (!z3) {
                        gz3Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = gz3Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(gz3Var2.r, z3 ? 1.0f : 0.0f);
                        gz3Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new ds1(gz3Var2, (byte) 27));
                        gz3Var2.c.setDuration(475L);
                        gz3Var2.c.setInterpolator(q33.h);
                        gz3Var2.c.start();
                    } else {
                        gz3Var2.r = z3 ? 1.0f : 0.0f;
                        gz3Var2.invalidate();
                        gz3Var2.requestLayout();
                        gz3Var2.c();
                        gz3Var2.s.b.invalidate();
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
            if (gz3Var2 != null && this.P == 1 && i >= 1 && i <= gz3Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                gz3Var2.b(pm.M(i9 - 6), pm.M(i9 + 24));
            }
            this.Q = i;
        }
    }

    public final int k() {
        boolean z = this.S;
        ave aveVar = this.s;
        if (z) {
            return im2.p(eve.u0(eve.Fl, aveVar), 12);
        }
        int i = this.W;
        return (i == 5 || i == 7) ? eve.q1(0.09f, this.T) : eve.q1(0.18f, eve.u0(eve.yf, aveVar));
    }

    public final void l(boolean z) {
        ez3 ez3Var = this.H;
        if (ez3Var != null) {
            boolean z2 = this.d0;
            if (z2 || this.e0 != z) {
                this.e0 = z;
                if (z2) {
                    ez3Var.setVisibility(z ? 0 : 8);
                    ez3Var.setAlpha(z ? 1.0f : 0.0f);
                } else {
                    ez3Var.setVisibility(0);
                    ez3Var.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).setInterpolator(q33.h).withEndAction(new xhf(this, z, (byte) 16)).start();
                }
                this.b.requestLayout();
                this.d0 = false;
            }
        }
    }

    public final void m(boolean z) {
        ez3 ez3Var = this.y;
        if (ez3Var == null) {
            return;
        }
        if (z) {
            ez3Var.setBackground(new uj3(k()));
        } else {
            ez3Var.setBackground(null);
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
            if (childAt instanceof gz3) {
                gz3 gz3Var = (gz3) childAt;
                int i3 = 0;
                while (i3 < gz3Var.b.getChildCount()) {
                    gz3Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) { // from class: az3
                        public final /* synthetic */ hz3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            int i4 = i2;
                            hz3 hz3Var = this.b;
                            switch (b3) {
                                case 0:
                                    hz3Var.h(i4);
                                    break;
                                default:
                                    hz3Var.h(i4);
                                    break;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) { // from class: az3
                    public final /* synthetic */ hz3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        int i4 = i2;
                        hz3 hz3Var = this.b;
                        switch (b3) {
                            case 0:
                                hz3Var.h(i4);
                                break;
                            default:
                                hz3Var.h(i4);
                                break;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        ez3 ez3Var = this.I;
        if (ez3Var != null) {
            ez3Var.setOnClickListener(new af3(this, (byte) 8));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(pm.M(this.g0), 0, pm.M(11.0f), 0);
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
        ez3 ez3Var;
        boolean z;
        boolean z2;
        dsb dsbVar;
        if (this.w) {
            if (!this.f0 || ut6.e0(yhf.w0).a0[5]) {
                this.f0 = false;
                if (arrayList == null) {
                    return;
                }
                int childCount = this.b.getChildCount();
                int i3 = this.L;
                int i4 = childCount - i3;
                ez3 ez3Var2 = this.I;
                int i5 = i4 - (ez3Var2 != null ? 1 : 0);
                if (i5 == 0 && arrayList.size() > 0) {
                    arrayList.size();
                }
                arrayList.size();
                e();
                boolean z3 = yhf.h(yhf.w0).p() || d();
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (i6 < Math.max(arrayList.size(), i5)) {
                    ez3 ez3Var3 = i6 < i5 ? (ez3) this.b.getChildAt(i6 + i3) : null;
                    x04 x04Var = i6 < arrayList.size() ? (x04) arrayList.get(i6) : null;
                    if (x04Var == null) {
                        if (ez3Var3 != null) {
                            this.b.removeView(ez3Var3);
                        }
                    } else if (x04Var.j == 0) {
                        boolean z4 = x04Var.e;
                        Long l = x04Var.a;
                        if (l != null) {
                            if (ez3Var3 == null) {
                                i = i5;
                                ez3Var3 = new ez3(this, getContext(), x04Var.a.longValue());
                                i(ez3Var3);
                                this.b.addView(ez3Var3, i3 + i6);
                            } else {
                                i = i5;
                                ez3Var3.setAnimatedEmojiDocumentId(l.longValue());
                            }
                            i2 = i3;
                            ez3Var = ez3Var2;
                            z = z3;
                            z2 = true;
                        } else {
                            i = i5;
                            uzc uzcVar = x04Var.b;
                            ArrayList arrayList3 = x04Var.c;
                            if (uzcVar == null) {
                                i2 = i3;
                                ez3Var = ez3Var2;
                                z = z3;
                            } else {
                                if (arrayList3 != null) {
                                    int i7 = 0;
                                    while (i7 < arrayList3.size()) {
                                        dsbVar = (dsb) arrayList3.get(i7);
                                        z = z3;
                                        i2 = i3;
                                        ez3Var = ez3Var2;
                                        if (dsbVar.id == uzcVar.thumb_document_id) {
                                            z2 = true;
                                            break;
                                        }
                                        i7++;
                                        z3 = z;
                                        i3 = i2;
                                        ez3Var2 = ez3Var;
                                    }
                                }
                                i2 = i3;
                                ez3Var = ez3Var2;
                                z = z3;
                                if (arrayList3 != null) {
                                    z2 = true;
                                    if (arrayList3.size() >= 1) {
                                        dsbVar = (dsb) arrayList3.get(0);
                                        if (ez3Var3 == null) {
                                            ez3 ez3Var4 = new ez3(this, getContext(), dsbVar);
                                            i(ez3Var4);
                                            this.b.addView(ez3Var4, i2 + i6);
                                            ez3Var3 = ez3Var4;
                                        } else {
                                            ez3Var3.setAnimatedEmojiDocument(dsbVar);
                                        }
                                        if (dsbVar == null) {
                                            ez3Var3.setStickerThumb(x04Var);
                                        }
                                    }
                                    dsbVar = null;
                                    if (ez3Var3 == null) {
                                    }
                                    if (dsbVar == null) {
                                    }
                                }
                            }
                            z2 = true;
                            dsbVar = null;
                            if (ez3Var3 == null) {
                            }
                            if (dsbVar == null) {
                            }
                        }
                        ez3Var3.a = x04Var.i ? 439488310L : null;
                        ez3Var3.g(this.P == i6 ? z2 : false, false);
                        int i8 = this.W;
                        if (i8 == 4) {
                            ez3Var3.a((z || z4) ? null : Boolean.TRUE);
                        } else if (i8 == 6 || i8 == 5 || i8 == 7) {
                            ez3Var3.a(null);
                        } else if (!z && !z4) {
                            ez3Var3.a(Boolean.TRUE);
                        } else if (g(x04Var)) {
                            ez3Var3.a(null);
                        } else {
                            ez3Var3.a(Boolean.FALSE);
                        }
                        i6++;
                        i5 = i;
                        z3 = z;
                        i3 = i2;
                        ez3Var2 = ez3Var;
                    } else if (ez3Var3 == null) {
                        ez3 ez3Var5 = new ez3(this, getContext(), x04Var.j, false);
                        i(ez3Var5);
                        this.b.addView(ez3Var5, i3 + i6);
                    } else {
                        ez3Var3.setDrawable(getResources().getDrawable(x04Var.j).mutate());
                        ez3Var3.d();
                        ez3Var3.a(null);
                    }
                    i = i5;
                    i2 = i3;
                    ez3Var = ez3Var2;
                    z = z3;
                    i6++;
                    i5 = i;
                    z3 = z;
                    i3 = i2;
                    ez3Var2 = ez3Var;
                }
                ez3 ez3Var6 = ez3Var2;
                if (ez3Var6 != null) {
                    ez3Var6.bringToFront();
                    if (ez3Var6.getAlpha() < 1.0f) {
                        ez3Var6.animate().alpha(1.0f).setDuration(ek5.d() ? 0L : 200L).setInterpolator(q33.f).start();
                    }
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    ((ez3) arrayList2.get(i9)).getClass();
                    ((ez3) arrayList2.get(i9)).c();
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

    public void i(ez3 ez3Var) {
    }
}

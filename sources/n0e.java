// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n0e extends e {
    public qx1 H;
    public int I;
    public pp J;
    public long a;
    public long b;
    public long c;
    public bnd d;
    public EditTextBoldCursor e;
    public m0e f;
    public vg0[] h;
    public String n;
    public boolean r;
    public jr2 s;
    public kr9 w;
    public TLRPC.TL_forumTopic x;
    public fx4 y;

    public static n0e n0(long j, long j2) {
        Bundle j3 = cz6.j(j, "chat_id");
        j3.putLong("topic_id", j2);
        n0e n0eVar = new n0e(j3);
        n0eVar.h = new vg0[2];
        n0eVar.n = "";
        n0eVar.J = new pp((int[]) null);
        return n0eVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        vg0[] vg0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(oo6.M0(2131751139, null));
        } else {
            aVar.setTitle(oo6.M0(2131747885, null));
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new j0e(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        final byte b = 1;
        if (tL_forumTopic2 == null) {
            aVar2.y().d(1, oo6.M0(2131751676, null));
        } else {
            aVar2.y().a(2, R.drawable.ic_ab_done);
        }
        a aVar3 = this.actionBar;
        int i = fqd.U6;
        hrd.h(i, getResourceProvider(), aVar3);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        k0e k0eVar = new k0e(context, null);
        this.fragmentView = k0eVar;
        hrd.h(i, getResourceProvider(), k0eVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        k0eVar.addView(linearLayout);
        mr5 mr5Var = new mr5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 == null || tL_forumTopic3.id != 1) {
            mr5Var.setText(oo6.M0(2131751624, null));
        } else {
            mr5Var.setText(oo6.M0(2131751672, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(oo6.M0(2131751036, null));
        hrd.A(this.e, fqd.Ge, getResourceProvider());
        hrd.X(this.e, fqd.Fe, getResourceProvider());
        this.e.setPadding(an.M(0.0f), this.e.getPaddingTop(), an.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | TLObject.FLAG_14);
        frameLayout.addView(this.e, hyg.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new gs6(this, (byte) 23));
        l0e l0eVar = new l0e(context, b2);
        l0eVar.setOnClickListener(new View.OnClickListener(this) { // from class: h0e
            public final /* synthetic */ n0e b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                n0e n0eVar = this.b;
                switch (b3) {
                    case 0:
                        if (n0eVar.b == 0 && n0eVar.x == null) {
                            fx4 fx4Var = n0eVar.y;
                            int i2 = fx4Var.e + 1;
                            fx4Var.e = i2;
                            int[] iArr = fx4.k;
                            if (i2 > 5) {
                                fx4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = fx4Var.h;
                            int i3 = iArr[i2];
                            fx4Var.i = i3;
                            fx4Var.h = (int[]) fx4.l.get(i3);
                            if (fqd.I.o()) {
                                fx4Var.h = new int[]{fr2.f(0.2f, fx4Var.h[0], -1), fr2.f(0.2f, fx4Var.h[1], -1)};
                            }
                            fx4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new em(fx4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            n0eVar.I = iArr[fx4Var.e];
                            break;
                        }
                        break;
                    default:
                        n0eVar.d.setChecked(!r7.d.h);
                        break;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            vg0 vg0Var = new vg0(context);
            vg0VarArr[i2] = vg0Var;
            l0eVar.addView(vg0Var, hyg.e(28, 28, 17));
        }
        frameLayout.addView(l0eVar, hyg.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(mr5Var);
        linearLayout2.addView(frameLayout);
        int M = an.M(16.0f);
        int i3 = fqd.X5;
        Drawable b0 = fqd.b0(M, getThemedColor(i3));
        drd M2 = hrd.M(i3);
        bqd resourceProvider = getResourceProvider();
        linearLayout2.setBackground(b0);
        hrd.j(linearLayout2, b0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, hyg.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 == null || tL_forumTopic4.id != 1) {
            m0e m0eVar = new m0e(this, this, getParentActivity());
            this.f = m0eVar;
            m0eVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, hyg.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            jr2 d = ix4.d(this.I, "");
            this.y = (fx4) d.a;
            this.w = new kr9(context);
            jr2 jr2Var = new jr2(d, this.w, 0, 0);
            jr2Var.x = true;
            this.f.setForumIconDrawable(jr2Var);
            this.s = jr2Var;
            kr9 kr9Var = this.w;
            vg0 vg0Var2 = vg0VarArr[0];
            ArrayList arrayList = kr9Var.n;
            if (!arrayList.contains(vg0Var2)) {
                arrayList.add(vg0Var2);
            }
            kr9 kr9Var2 = this.w;
            vg0 vg0Var3 = vg0VarArr[1];
            ArrayList arrayList2 = kr9Var2.n;
            if (!arrayList2.contains(vg0Var3)) {
                arrayList2.add(vg0Var3);
            }
            vg0VarArr[0].setImageDrawable(this.s);
            an.Y3(vg0VarArr[0], true, 1.0f, true, false);
            an.Y3(vg0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(vg0VarArr[0]);
            this.y.d.add(vg0VarArr[1]);
        } else {
            ImageView l = jl4.l(context, R.drawable.msg_filled_general);
            hrd.s(l, fqd.ld, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            l0eVar.addView(l, hyg.e(22, 22, 17));
            frameLayout2.addView(new View(context), hyg.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable b02 = fqd.b0(an.M(16.0f), getThemedColor(i3));
            drd M3 = hrd.M(i3);
            bqd resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(b02);
            hrd.j(frameLayout3, b02, M3, null, resourceProvider2);
            bnd bndVar = new bnd(context);
            this.d = bndVar;
            bndVar.getCheckBox().setDrawIconType(0);
            this.d.d(oo6.M0(2131751138, null), !this.x.hidden, false, false);
            bnd bndVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = fqd.c6;
            hrd.R(bndVar2, fqd.X(themedColor, getThemedColor(i4), 16, 16), hrd.M(i3), hrd.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: h0e
                public final /* synthetic */ n0e b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    n0e n0eVar = this.b;
                    switch (b3) {
                        case 0:
                            if (n0eVar.b == 0 && n0eVar.x == null) {
                                fx4 fx4Var = n0eVar.y;
                                int i22 = fx4Var.e + 1;
                                fx4Var.e = i22;
                                int[] iArr = fx4.k;
                                if (i22 > 5) {
                                    fx4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = fx4Var.h;
                                int i32 = iArr[i22];
                                fx4Var.i = i32;
                                fx4Var.h = (int[]) fx4.l.get(i32);
                                if (fqd.I.o()) {
                                    fx4Var.h = new int[]{fr2.f(0.2f, fx4Var.h[0], -1), fr2.f(0.2f, fx4Var.h[1], -1)};
                                }
                                fx4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new em(fx4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                n0eVar.I = iArr[fx4Var.e];
                                break;
                            }
                            break;
                        default:
                            n0eVar.d.setChecked(!r7.d.h);
                            break;
                    }
                }
            });
            frameLayout3.addView(this.d, hyg.e(-1, 50, q28.D1));
            frameLayout2.addView(frameLayout3, hyg.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            ond ondVar = new ond(context);
            ondVar.setText(oo6.M0(2131751137, null));
            frameLayout2.addView(ondVar, hyg.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        }
        linearLayout.addView(frameLayout2, hyg.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            o0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            o0(0L, true);
        }
        return this.fragmentView;
    }

    public final void o0(Long l, boolean z) {
        vg0[] vg0VarArr = this.h;
        if (this.f == null || this.w == null) {
            return;
        }
        long longValue = l == null ? 0L : l.longValue();
        this.f.setSelected(Long.valueOf(longValue));
        if (this.b != longValue) {
            byte b = 0;
            if (!z && longValue != 0 && !getUserConfig().p()) {
                TLRPC.Document e = pn.e(this.currentAccount, l.longValue());
                if (e != null) {
                    w51.b0(this).r(e, an.X2(oo6.M0(2131743313, null)), oo6.M0(2131746599, null), new i0e(this, b)).j();
                    return;
                }
                return;
            }
            this.b = longValue;
            if (longValue != 0) {
                pn pnVar = new pn(10, this.currentAccount, longValue);
                pnVar.setColorFilter(fqd.p3);
                vg0VarArr[1].setAnimatedEmojiDrawable(pnVar);
                vg0VarArr[1].setImageDrawable(null);
            } else {
                nf6 nf6Var = new nf6(1, null);
                nf6Var.a(this.n);
                this.w.b(nf6Var, false);
                vg0VarArr[1].setImageDrawable(this.s);
                vg0VarArr[1].setAnimatedEmojiDrawable(null);
            }
            vg0 vg0Var = vg0VarArr[0];
            vg0 vg0Var2 = vg0VarArr[1];
            vg0VarArr[0] = vg0Var2;
            vg0VarArr[1] = vg0Var;
            an.Y3(vg0Var2, true, 0.5f, true, true);
            an.Y3(vg0VarArr[1], false, 0.5f, true, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(-this.a, this.c);
            this.x = g;
            if (g == null) {
                return false;
            }
            this.I = g.icon_color;
        } else {
            this.I = fx4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        an.J3(this.e);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.J.e();
        m0e m0eVar = this.f;
        if (m0eVar != null) {
            m0eVar.setAnimationsEnabled(this.fragmentBeginToShow);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z) {
            this.J.d();
        }
    }
}

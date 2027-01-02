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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a5f extends e {
    public ku1 H;
    public int I;
    public ep J;
    public long a;
    public long b;
    public long c;
    public zre d;
    public EditTextBoldCursor e;
    public dd0 f;
    public vf0[] h;
    public String n;
    public boolean r;
    public mm2 s;
    public tb9 w;
    public xvb x;
    public ap4 y;

    public static a5f l0(long j, long j2) {
        Bundle i = s98.i(j, "chat_id");
        i.putLong("topic_id", j2);
        a5f a5fVar = new a5f(i);
        a5fVar.h = new vf0[2];
        a5fVar.n = "";
        a5fVar.J = new ep((int[]) null);
        return a5fVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        vf0[] vf0VarArr = this.h;
        xvb xvbVar = this.x;
        a aVar = this.actionBar;
        if (xvbVar != null) {
            aVar.setTitle(md6.M0(2131751139, null));
        } else {
            aVar.setTitle(md6.M0(2131747852, null));
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new d0f(this, (byte) 2));
        xvb xvbVar2 = this.x;
        a aVar2 = this.actionBar;
        final byte b = 1;
        if (xvbVar2 == null) {
            aVar2.y().d(1, md6.M0(2131751676, null));
        } else {
            aVar2.y().a(2, R.drawable.ic_ab_done);
        }
        a aVar3 = this.actionBar;
        int i = eve.U6;
        fwe.h(i, getResourceProvider(), aVar3);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        y4f y4fVar = new y4f(context, null);
        this.fragmentView = y4fVar;
        fwe.h(i, getResourceProvider(), y4fVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        y4fVar.addView(linearLayout);
        bh5 bh5Var = new bh5(context);
        xvb xvbVar3 = this.x;
        if (xvbVar3 == null || xvbVar3.id != 1) {
            bh5Var.setText(md6.M0(2131751624, null));
        } else {
            bh5Var.setText(md6.M0(2131751672, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(md6.M0(2131751036, null));
        fwe.A(this.e, eve.Ge, getResourceProvider());
        fwe.X(this.e, eve.Fe, getResourceProvider());
        this.e.setPadding(pm.M(0.0f), this.e.getPaddingTop(), pm.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | TLObject.FLAG_14);
        frameLayout.addView(this.e, f2i.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new qcb(this, (byte) 3));
        z4f z4fVar = new z4f(context, b2);
        z4fVar.setOnClickListener(new View.OnClickListener(this) { // from class: v4f
            public final /* synthetic */ a5f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                a5f a5fVar = this.b;
                switch (b3) {
                    case 0:
                        if (a5fVar.b == 0 && a5fVar.x == null) {
                            ap4 ap4Var = a5fVar.y;
                            int i2 = ap4Var.e + 1;
                            ap4Var.e = i2;
                            int[] iArr = ap4.k;
                            if (i2 > 5) {
                                ap4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = ap4Var.h;
                            int i3 = iArr[i2];
                            ap4Var.i = i3;
                            ap4Var.h = (int[]) ap4.l.get(i3);
                            if (eve.I.o()) {
                                ap4Var.h = new int[]{im2.f(0.2f, ap4Var.h[0], -1), im2.f(0.2f, ap4Var.h[1], -1)};
                            }
                            ap4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new tl(ap4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            a5fVar.I = iArr[ap4Var.e];
                            break;
                        }
                        break;
                    default:
                        a5fVar.d.setChecked(!r7.d.h);
                        break;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            vf0 vf0Var = new vf0(context);
            vf0VarArr[i2] = vf0Var;
            z4fVar.addView(vf0Var, f2i.e(28, 28, 17));
        }
        frameLayout.addView(z4fVar, f2i.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(bh5Var);
        linearLayout2.addView(frameLayout);
        int M = pm.M(16.0f);
        int i3 = eve.X5;
        Drawable b0 = eve.b0(M, getThemedColor(i3));
        bwe M2 = fwe.M(i3);
        ave resourceProvider = getResourceProvider();
        linearLayout2.setBackground(b0);
        fwe.j(linearLayout2, b0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, f2i.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        xvb xvbVar4 = this.x;
        if (xvbVar4 == null || xvbVar4.id != 1) {
            dd0 dd0Var = new dd0(this, this, getParentActivity());
            this.f = dd0Var;
            dd0Var.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, f2i.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            mm2 d = dp4.d(this.I, "");
            this.y = (ap4) d.a;
            this.w = new tb9(context);
            mm2 mm2Var = new mm2(d, this.w, 0, 0);
            mm2Var.x = true;
            this.f.setForumIconDrawable(mm2Var);
            this.s = mm2Var;
            tb9 tb9Var = this.w;
            vf0 vf0Var2 = vf0VarArr[0];
            ArrayList arrayList = tb9Var.n;
            if (!arrayList.contains(vf0Var2)) {
                arrayList.add(vf0Var2);
            }
            tb9 tb9Var2 = this.w;
            vf0 vf0Var3 = vf0VarArr[1];
            ArrayList arrayList2 = tb9Var2.n;
            if (!arrayList2.contains(vf0Var3)) {
                arrayList2.add(vf0Var3);
            }
            vf0VarArr[0].setImageDrawable(this.s);
            pm.Y3(vf0VarArr[0], true, 1.0f, true, false);
            pm.Y3(vf0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(vf0VarArr[0]);
            this.y.d.add(vf0VarArr[1]);
        } else {
            ImageView m = vd4.m(context, R.drawable.msg_filled_general);
            fwe.s(m, eve.ld, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            z4fVar.addView(m, f2i.e(22, 22, 17));
            frameLayout2.addView(new View(context), f2i.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable b02 = eve.b0(pm.M(16.0f), getThemedColor(i3));
            bwe M3 = fwe.M(i3);
            ave resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(b02);
            fwe.j(frameLayout3, b02, M3, null, resourceProvider2);
            zre zreVar = new zre(context);
            this.d = zreVar;
            zreVar.getCheckBox().setDrawIconType(0);
            this.d.d(md6.M0(2131751138, null), !this.x.hidden, false, false);
            zre zreVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = eve.c6;
            fwe.R(zreVar2, eve.X(themedColor, getThemedColor(i4), 16, 16), fwe.M(i3), fwe.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: v4f
                public final /* synthetic */ a5f b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    a5f a5fVar = this.b;
                    switch (b3) {
                        case 0:
                            if (a5fVar.b == 0 && a5fVar.x == null) {
                                ap4 ap4Var = a5fVar.y;
                                int i22 = ap4Var.e + 1;
                                ap4Var.e = i22;
                                int[] iArr = ap4.k;
                                if (i22 > 5) {
                                    ap4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = ap4Var.h;
                                int i32 = iArr[i22];
                                ap4Var.i = i32;
                                ap4Var.h = (int[]) ap4.l.get(i32);
                                if (eve.I.o()) {
                                    ap4Var.h = new int[]{im2.f(0.2f, ap4Var.h[0], -1), im2.f(0.2f, ap4Var.h[1], -1)};
                                }
                                ap4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new tl(ap4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                a5fVar.I = iArr[ap4Var.e];
                                break;
                            }
                            break;
                        default:
                            a5fVar.d.setChecked(!r7.d.h);
                            break;
                    }
                }
            });
            frameLayout3.addView(this.d, f2i.e(-1, 50, jq7.D1));
            frameLayout2.addView(frameLayout3, f2i.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            mse mseVar = new mse(context);
            mseVar.setText(md6.M0(2131751137, null));
            frameLayout2.addView(mseVar, f2i.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        }
        linearLayout.addView(frameLayout2, f2i.c(-1.0f, -1));
        xvb xvbVar5 = this.x;
        if (xvbVar5 != null) {
            this.e.setText(xvbVar5.title);
            m0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            m0(0L, true);
        }
        return this.fragmentView;
    }

    public final void m0(Long l, boolean z) {
        vf0[] vf0VarArr = this.h;
        if (this.f == null || this.w == null) {
            return;
        }
        long longValue = l == null ? 0L : l.longValue();
        this.f.setSelected(Long.valueOf(longValue));
        if (this.b != longValue) {
            byte b = 0;
            if (!z && longValue != 0 && !getUserConfig().p()) {
                dsb e = en.e(this.currentAccount, l.longValue());
                if (e != null) {
                    d41.b0(this).r(e, pm.X2(md6.M0(2131743215, null)), md6.M0(2131746566, null), new w4f(this, b)).j();
                    return;
                }
                return;
            }
            this.b = longValue;
            if (longValue != 0) {
                en enVar = new en(10, this.currentAccount, longValue);
                enVar.setColorFilter(eve.p3);
                vf0VarArr[1].setAnimatedEmojiDrawable(enVar);
                vf0VarArr[1].setImageDrawable(null);
            } else {
                b46 b46Var = new b46(1, null);
                b46Var.a(this.n);
                this.w.b(b46Var, false);
                vf0VarArr[1].setImageDrawable(this.s);
                vf0VarArr[1].setAnimatedEmojiDrawable(null);
            }
            vf0 vf0Var = vf0VarArr[0];
            vf0 vf0Var2 = vf0VarArr[1];
            vf0VarArr[0] = vf0Var2;
            vf0VarArr[1] = vf0Var;
            pm.Y3(vf0Var2, true, 0.5f, true, true);
            pm.Y3(vf0VarArr[1], false, 0.5f, true, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            xvb g = getMessagesController().m4.g(-this.a, this.c);
            this.x = g;
            if (g == null) {
                return false;
            }
            this.I = g.icon_color;
        } else {
            this.I = ap4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        pm.J3(this.e);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.J.e();
        dd0 dd0Var = this.f;
        if (dd0Var != null) {
            dd0Var.setAnimationsEnabled(this.fragmentBeginToShow);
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

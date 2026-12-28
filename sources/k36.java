// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class k36 extends LinearLayout {
    public final zl5 a;
    public final xfe b;
    public final xfe c;
    public final jge d;
    public final jge e;
    public boolean f;
    public boolean h;
    public tub n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public k36(Context context, tub tubVar) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = tubVar;
        this.f = tubVar.join_to_send;
        this.h = tubVar.join_request;
        final byte b = 1;
        setOrientation(1);
        zl5 zl5Var = new zl5(context, 20);
        this.a = zl5Var;
        zl5Var.setText(ki6.M0(2131752225, null));
        cke.h(aje.X5, null, zl5Var);
        addView(zl5Var);
        xfe xfeVar = new xfe(context, 20);
        this.b = xfeVar;
        String M0 = ki6.M0(2131752224, null);
        boolean z = this.f;
        xfeVar.f(M0, z, z);
        xfeVar.setEnabled(tubVar.creator || ((tL_chatAdminRights2 = tubVar.admin_rights) != null && tL_chatAdminRights2.ban_users));
        xfeVar.setOnClickListener(new View.OnClickListener(this) { // from class: h36
            public final /* synthetic */ k36 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                k36 k36Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = k36Var.f;
                        boolean z3 = !z2;
                        if (k36Var.b(z3, new j36(k36Var, k36Var.h, z2, b3))) {
                            k36Var.setJoinRequest(false);
                            k36Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = k36Var.h;
                        boolean z5 = !z4;
                        if (k36Var.a(z5, new i36(k36Var, z4, b3))) {
                            k36Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(xfeVar);
        xfe xfeVar2 = new xfe(context, 20);
        this.c = xfeVar2;
        xfeVar2.f(ki6.M0(2131752229, null), this.h, false);
        xfeVar2.setPivotY(0.0f);
        xfeVar2.setEnabled(tubVar.creator || ((tL_chatAdminRights = tubVar.admin_rights) != null && tL_chatAdminRights.ban_users));
        xfeVar2.setOnClickListener(new View.OnClickListener(this) { // from class: h36
            public final /* synthetic */ k36 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                k36 k36Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = k36Var.f;
                        boolean z3 = !z2;
                        if (k36Var.b(z3, new j36(k36Var, k36Var.h, z2, b3))) {
                            k36Var.setJoinRequest(false);
                            k36Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = k36Var.h;
                        boolean z5 = !z4;
                        if (k36Var.a(z5, new i36(k36Var, z4, b3))) {
                            k36Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(xfeVar2);
        jge jgeVar = new jge(12, null, context);
        this.d = jgeVar;
        jgeVar.setText(ki6.M0(2131752223, null));
        addView(jgeVar);
        jge jgeVar2 = new jge(12, null, context);
        this.e = jgeVar2;
        jgeVar2.setText(ki6.M0(2131752228, null));
        addView(jgeVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        xfeVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, i36 i36Var);

    public boolean b(boolean z, j36 j36Var) {
        return true;
    }

    public final void c(boolean z) {
        this.a.setVisibility(z ? 0 : 8);
        this.b.setVisibility(z ? 0 : 8);
        if (!z) {
            this.f = true;
            this.c.setVisibility(0);
            d(1.0f);
        }
        requestLayout();
    }

    public final void d(float f) {
        this.s = f;
        xfe xfeVar = this.c;
        xfeVar.setAlpha(f);
        float f2 = 1.0f - f;
        xfeVar.setTranslationY((-nm.M(16.0f)) * f2);
        xfeVar.setScaleY(1.0f - (0.1f * f2));
        int M = xfeVar.getMeasuredHeight() <= 0 ? nm.M(50.0f) : xfeVar.getMeasuredHeight();
        jge jgeVar = this.d;
        jgeVar.setAlpha(f2);
        float f3 = (-M) * f2;
        jgeVar.setTranslationY(((-nm.M(4.0f)) * f) + f3);
        jge jgeVar2 = this.e;
        jgeVar2.setAlpha(f);
        jgeVar2.setTranslationY((nm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xfe xfeVar = this.b;
        if (xfeVar.getVisibility() == 0) {
            int i6 = i3 - i;
            zl5 zl5Var = this.a;
            int measuredHeight = zl5Var.getMeasuredHeight();
            zl5Var.layout(0, 0, i6, measuredHeight);
            i5 = xfeVar.getMeasuredHeight() + measuredHeight;
            xfeVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        xfe xfeVar2 = this.c;
        int measuredHeight2 = xfeVar2.getMeasuredHeight() + i5;
        xfeVar2.layout(0, i5, i7, measuredHeight2);
        jge jgeVar = this.d;
        jgeVar.layout(0, measuredHeight2, i7, jgeVar.getMeasuredHeight() + measuredHeight2);
        jge jgeVar2 = this.e;
        jgeVar2.layout(0, measuredHeight2, i7, jgeVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        zl5 zl5Var = this.a;
        int i3 = this.w;
        zl5Var.measure(i, i3);
        xfe xfeVar = this.b;
        xfeVar.measure(i, i3);
        xfe xfeVar2 = this.c;
        xfeVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (xfeVar.getVisibility() == 0) {
            measuredHeight = (xfeVar2.getMeasuredHeight() * this.s) + xfeVar.getMeasuredHeight() + zl5Var.getMeasuredHeight();
        } else {
            measuredHeight = xfeVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + nm.Y1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
    }

    public void setChat(tub tubVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.n = tubVar;
        boolean z = true;
        this.b.setEnabled(tubVar.creator || ((tL_chatAdminRights2 = tubVar.admin_rights) != null && tL_chatAdminRights2.ban_users));
        tub tubVar2 = this.n;
        if (!tubVar2.creator && ((tL_chatAdminRights = tubVar2.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z = false;
        }
        this.c.setEnabled(z);
    }

    public void setJoinRequest(boolean z) {
        this.h = z;
        this.c.setChecked(z);
    }

    public void setJoinToSend(boolean z) {
        this.f = z;
        xfe xfeVar = this.b;
        xfeVar.setChecked(z);
        xfeVar.setDivider(this.f);
        boolean z2 = this.h;
        xfe xfeVar2 = this.c;
        xfeVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(h63.f);
        this.r.addUpdateListener(new nd4((Object) this, (byte) 29));
        this.r.addListener(new ti4((Object) this, (byte) 19));
        xfeVar2.setVisibility(0);
        this.r.start();
    }
}

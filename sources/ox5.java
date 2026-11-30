// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class ox5 extends LinearLayout {
    public final kg5 a;
    public final lnb b;
    public final lnb c;
    public final xnb d;
    public final xnb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public ox5(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        kg5 kg5Var = new kg5(context, 20);
        this.a = kg5Var;
        kg5Var.setText(sc6.M0(2131752258, null));
        nrb.h(pqb.d6, null, kg5Var);
        addView(kg5Var);
        lnb lnbVar = new lnb(context, 20);
        this.b = lnbVar;
        String M0 = sc6.M0(2131752257, null);
        boolean z = this.f;
        lnbVar.f(M0, z, z);
        lnbVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        lnbVar.setOnClickListener(new View.OnClickListener(this) { // from class: lx5
            public final /* synthetic */ ox5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                ox5 ox5Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = ox5Var.f;
                        boolean z3 = !z2;
                        if (ox5Var.b(z3, new nx5(ox5Var, ox5Var.h, z2, b3))) {
                            ox5Var.setJoinRequest(false);
                            ox5Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = ox5Var.h;
                        boolean z5 = !z4;
                        if (ox5Var.a(z5, new mx5(ox5Var, z4, b3))) {
                            ox5Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(lnbVar);
        lnb lnbVar2 = new lnb(context, 20);
        this.c = lnbVar2;
        lnbVar2.f(sc6.M0(2131752262, null), this.h, false);
        lnbVar2.setPivotY(0.0f);
        lnbVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        lnbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: lx5
            public final /* synthetic */ ox5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ox5 ox5Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = ox5Var.f;
                        boolean z3 = !z2;
                        if (ox5Var.b(z3, new nx5(ox5Var, ox5Var.h, z2, b3))) {
                            ox5Var.setJoinRequest(false);
                            ox5Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = ox5Var.h;
                        boolean z5 = !z4;
                        if (ox5Var.a(z5, new mx5(ox5Var, z4, b3))) {
                            ox5Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(lnbVar2);
        xnb xnbVar = new xnb(12, null, context);
        this.d = xnbVar;
        xnbVar.setText(sc6.M0(2131752256, null));
        addView(xnbVar);
        xnb xnbVar2 = new xnb(12, null, context);
        this.e = xnbVar2;
        xnbVar2.setText(sc6.M0(2131752261, null));
        addView(xnbVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        lnbVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, mx5 mx5Var);

    public boolean b(boolean z, nx5 nx5Var) {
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
        lnb lnbVar = this.c;
        lnbVar.setAlpha(f);
        float f2 = 1.0f - f;
        lnbVar.setTranslationY((-gl.M(16.0f)) * f2);
        lnbVar.setScaleY(1.0f - (0.1f * f2));
        int M = lnbVar.getMeasuredHeight() <= 0 ? gl.M(50.0f) : lnbVar.getMeasuredHeight();
        xnb xnbVar = this.d;
        xnbVar.setAlpha(f2);
        float f3 = (-M) * f2;
        xnbVar.setTranslationY(((-gl.M(4.0f)) * f) + f3);
        xnb xnbVar2 = this.e;
        xnbVar2.setAlpha(f);
        xnbVar2.setTranslationY((gl.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        lnb lnbVar = this.b;
        if (lnbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            kg5 kg5Var = this.a;
            int measuredHeight = kg5Var.getMeasuredHeight();
            kg5Var.layout(0, 0, i6, measuredHeight);
            i5 = lnbVar.getMeasuredHeight() + measuredHeight;
            lnbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        lnb lnbVar2 = this.c;
        int measuredHeight2 = lnbVar2.getMeasuredHeight() + i5;
        lnbVar2.layout(0, i5, i7, measuredHeight2);
        xnb xnbVar = this.d;
        xnbVar.layout(0, measuredHeight2, i7, xnbVar.getMeasuredHeight() + measuredHeight2);
        xnb xnbVar2 = this.e;
        xnbVar2.layout(0, measuredHeight2, i7, xnbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        kg5 kg5Var = this.a;
        int i3 = this.w;
        kg5Var.measure(i, i3);
        lnb lnbVar = this.b;
        lnbVar.measure(i, i3);
        lnb lnbVar2 = this.c;
        lnbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (lnbVar.getVisibility() == 0) {
            measuredHeight = (lnbVar2.getMeasuredHeight() * this.s) + lnbVar.getMeasuredHeight() + kg5Var.getMeasuredHeight();
        } else {
            measuredHeight = lnbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + gl.V1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
    }

    public void setChat(TLRPC.Chat chat) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.n = chat;
        boolean z = true;
        this.b.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        TLRPC.Chat chat2 = this.n;
        if (!chat2.creator && ((tL_chatAdminRights = chat2.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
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
        lnb lnbVar = this.b;
        lnbVar.setChecked(z);
        lnbVar.setDivider(this.f);
        boolean z2 = this.h;
        lnb lnbVar2 = this.c;
        lnbVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(t43.f);
        this.r.addUpdateListener(new zh4((Object) this, (byte) 17));
        this.r.addListener(new yd5((Object) this, (byte) 7));
        lnbVar2.setVisibility(0);
        this.r.start();
    }
}

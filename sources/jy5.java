// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class jy5 extends LinearLayout {
    public final fh5 a;
    public final xnb b;
    public final xnb c;
    public final job d;
    public final job e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public jy5(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        fh5 fh5Var = new fh5(context, 20);
        this.a = fh5Var;
        fh5Var.setText(nd6.M0(2131752234, null));
        asb.h(brb.d6, null, fh5Var);
        addView(fh5Var);
        xnb xnbVar = new xnb(context, 20);
        this.b = xnbVar;
        String M0 = nd6.M0(2131752233, null);
        boolean z = this.f;
        xnbVar.f(M0, z, z);
        xnbVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        xnbVar.setOnClickListener(new View.OnClickListener(this) { // from class: gy5
            public final /* synthetic */ jy5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                jy5 jy5Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = jy5Var.f;
                        boolean z3 = !z2;
                        if (jy5Var.b(z3, new iy5(jy5Var, jy5Var.h, z2, b3))) {
                            jy5Var.setJoinRequest(false);
                            jy5Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = jy5Var.h;
                        boolean z5 = !z4;
                        if (jy5Var.a(z5, new hy5(jy5Var, z4, b3))) {
                            jy5Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(xnbVar);
        xnb xnbVar2 = new xnb(context, 20);
        this.c = xnbVar2;
        xnbVar2.f(nd6.M0(2131752238, null), this.h, false);
        xnbVar2.setPivotY(0.0f);
        xnbVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        xnbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: gy5
            public final /* synthetic */ jy5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                jy5 jy5Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = jy5Var.f;
                        boolean z3 = !z2;
                        if (jy5Var.b(z3, new iy5(jy5Var, jy5Var.h, z2, b3))) {
                            jy5Var.setJoinRequest(false);
                            jy5Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = jy5Var.h;
                        boolean z5 = !z4;
                        if (jy5Var.a(z5, new hy5(jy5Var, z4, b3))) {
                            jy5Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(xnbVar2);
        job jobVar = new job(12, null, context);
        this.d = jobVar;
        jobVar.setText(nd6.M0(2131752232, null));
        addView(jobVar);
        job jobVar2 = new job(12, null, context);
        this.e = jobVar2;
        jobVar2.setText(nd6.M0(2131752237, null));
        addView(jobVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        xnbVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, hy5 hy5Var);

    public boolean b(boolean z, iy5 iy5Var) {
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
        xnb xnbVar = this.c;
        xnbVar.setAlpha(f);
        float f2 = 1.0f - f;
        xnbVar.setTranslationY((-hm.L(16.0f)) * f2);
        xnbVar.setScaleY(1.0f - (0.1f * f2));
        int L = xnbVar.getMeasuredHeight() <= 0 ? hm.L(50.0f) : xnbVar.getMeasuredHeight();
        job jobVar = this.d;
        jobVar.setAlpha(f2);
        float f3 = (-L) * f2;
        jobVar.setTranslationY(((-hm.L(4.0f)) * f) + f3);
        job jobVar2 = this.e;
        jobVar2.setAlpha(f);
        jobVar2.setTranslationY((hm.L(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xnb xnbVar = this.b;
        if (xnbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            fh5 fh5Var = this.a;
            int measuredHeight = fh5Var.getMeasuredHeight();
            fh5Var.layout(0, 0, i6, measuredHeight);
            i5 = xnbVar.getMeasuredHeight() + measuredHeight;
            xnbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        xnb xnbVar2 = this.c;
        int measuredHeight2 = xnbVar2.getMeasuredHeight() + i5;
        xnbVar2.layout(0, i5, i7, measuredHeight2);
        job jobVar = this.d;
        jobVar.layout(0, measuredHeight2, i7, jobVar.getMeasuredHeight() + measuredHeight2);
        job jobVar2 = this.e;
        jobVar2.layout(0, measuredHeight2, i7, jobVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        fh5 fh5Var = this.a;
        int i3 = this.w;
        fh5Var.measure(i, i3);
        xnb xnbVar = this.b;
        xnbVar.measure(i, i3);
        xnb xnbVar2 = this.c;
        xnbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (xnbVar.getVisibility() == 0) {
            measuredHeight = (xnbVar2.getMeasuredHeight() * this.s) + xnbVar.getMeasuredHeight() + fh5Var.getMeasuredHeight();
        } else {
            measuredHeight = xnbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + hm.U1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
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
        xnb xnbVar = this.b;
        xnbVar.setChecked(z);
        xnbVar.setDivider(this.f);
        boolean z2 = this.h;
        xnb xnbVar2 = this.c;
        xnbVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(r53.f);
        this.r.addUpdateListener(new ah4(this, (byte) 18));
        this.r.addListener(new zb5(this, (byte) 9));
        xnbVar2.setVisibility(0);
        this.r.start();
    }
}

// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class b26 extends LinearLayout {
    public final yk5 a;
    public final ftb b;
    public final ftb c;
    public final rtb d;
    public final rtb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public b26(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        yk5 yk5Var = new yk5(context, 20);
        this.a = yk5Var;
        yk5Var.setText(jh6.M0(2131752260, null));
        hxb.h(jwb.d6, null, yk5Var);
        addView(yk5Var);
        ftb ftbVar = new ftb(context, 20);
        this.b = ftbVar;
        String M0 = jh6.M0(2131752259, null);
        boolean z = this.f;
        ftbVar.f(M0, z, z);
        ftbVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        ftbVar.setOnClickListener(new View.OnClickListener(this) { // from class: y16
            public final /* synthetic */ b26 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                b26 b26Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = b26Var.f;
                        boolean z3 = !z2;
                        if (b26Var.b(z3, new a26(b26Var, b26Var.h, z2, b3))) {
                            b26Var.setJoinRequest(false);
                            b26Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = b26Var.h;
                        boolean z5 = !z4;
                        if (b26Var.a(z5, new z16(b26Var, z4, b3))) {
                            b26Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(ftbVar);
        ftb ftbVar2 = new ftb(context, 20);
        this.c = ftbVar2;
        ftbVar2.f(jh6.M0(2131752264, null), this.h, false);
        ftbVar2.setPivotY(0.0f);
        ftbVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        ftbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: y16
            public final /* synthetic */ b26 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                b26 b26Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = b26Var.f;
                        boolean z3 = !z2;
                        if (b26Var.b(z3, new a26(b26Var, b26Var.h, z2, b3))) {
                            b26Var.setJoinRequest(false);
                            b26Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = b26Var.h;
                        boolean z5 = !z4;
                        if (b26Var.a(z5, new z16(b26Var, z4, b3))) {
                            b26Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(ftbVar2);
        rtb rtbVar = new rtb(12, null, context);
        this.d = rtbVar;
        rtbVar.setText(jh6.M0(2131752258, null));
        addView(rtbVar);
        rtb rtbVar2 = new rtb(12, null, context);
        this.e = rtbVar2;
        rtbVar2.setText(jh6.M0(2131752263, null));
        addView(rtbVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        ftbVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, z16 z16Var);

    public boolean b(boolean z, a26 a26Var) {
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
        ftb ftbVar = this.c;
        ftbVar.setAlpha(f);
        float f2 = 1.0f - f;
        ftbVar.setTranslationY((-am.M(16.0f)) * f2);
        ftbVar.setScaleY(1.0f - (0.1f * f2));
        int M = ftbVar.getMeasuredHeight() <= 0 ? am.M(50.0f) : ftbVar.getMeasuredHeight();
        rtb rtbVar = this.d;
        rtbVar.setAlpha(f2);
        float f3 = (-M) * f2;
        rtbVar.setTranslationY(((-am.M(4.0f)) * f) + f3);
        rtb rtbVar2 = this.e;
        rtbVar2.setAlpha(f);
        rtbVar2.setTranslationY((am.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ftb ftbVar = this.b;
        if (ftbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            yk5 yk5Var = this.a;
            int measuredHeight = yk5Var.getMeasuredHeight();
            yk5Var.layout(0, 0, i6, measuredHeight);
            i5 = ftbVar.getMeasuredHeight() + measuredHeight;
            ftbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        ftb ftbVar2 = this.c;
        int measuredHeight2 = ftbVar2.getMeasuredHeight() + i5;
        ftbVar2.layout(0, i5, i7, measuredHeight2);
        rtb rtbVar = this.d;
        rtbVar.layout(0, measuredHeight2, i7, rtbVar.getMeasuredHeight() + measuredHeight2);
        rtb rtbVar2 = this.e;
        rtbVar2.layout(0, measuredHeight2, i7, rtbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        yk5 yk5Var = this.a;
        int i3 = this.w;
        yk5Var.measure(i, i3);
        ftb ftbVar = this.b;
        ftbVar.measure(i, i3);
        ftb ftbVar2 = this.c;
        ftbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (ftbVar.getVisibility() == 0) {
            measuredHeight = (ftbVar2.getMeasuredHeight() * this.s) + ftbVar.getMeasuredHeight() + yk5Var.getMeasuredHeight();
        } else {
            measuredHeight = ftbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + am.X1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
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
        ftb ftbVar = this.b;
        ftbVar.setChecked(z);
        ftbVar.setDivider(this.f);
        boolean z2 = this.h;
        ftb ftbVar2 = this.c;
        ftbVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(r63.f);
        this.r.addUpdateListener(new wc4((Object) this, (byte) 26));
        this.r.addListener(new ax4((Object) this, (byte) 15));
        ftbVar2.setVisibility(0);
        this.r.start();
    }
}

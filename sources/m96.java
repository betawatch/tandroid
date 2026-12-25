// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class m96 extends LinearLayout {
    public final tr5 a;
    public final a4c b;
    public final a4c c;
    public final m4c d;
    public final m4c e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public m96(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        tr5 tr5Var = new tr5(context, 20);
        this.a = tr5Var;
        tr5Var.setText(uo6.M0(2131752225, null));
        f8c.h(d7c.X5, null, tr5Var);
        addView(tr5Var);
        a4c a4cVar = new a4c(context, 20);
        this.b = a4cVar;
        String M0 = uo6.M0(2131752224, null);
        boolean z = this.f;
        a4cVar.f(M0, z, z);
        a4cVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        a4cVar.setOnClickListener(new View.OnClickListener(this) { // from class: j96
            public final /* synthetic */ m96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                m96 m96Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = m96Var.f;
                        boolean z3 = !z2;
                        if (m96Var.b(z3, new l96(m96Var, m96Var.h, z2, b3))) {
                            m96Var.setJoinRequest(false);
                            m96Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = m96Var.h;
                        boolean z5 = !z4;
                        if (m96Var.a(z5, new k96(m96Var, z4, b3))) {
                            m96Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(a4cVar);
        a4c a4cVar2 = new a4c(context, 20);
        this.c = a4cVar2;
        a4cVar2.f(uo6.M0(2131752229, null), this.h, false);
        a4cVar2.setPivotY(0.0f);
        a4cVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        a4cVar2.setOnClickListener(new View.OnClickListener(this) { // from class: j96
            public final /* synthetic */ m96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                m96 m96Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = m96Var.f;
                        boolean z3 = !z2;
                        if (m96Var.b(z3, new l96(m96Var, m96Var.h, z2, b3))) {
                            m96Var.setJoinRequest(false);
                            m96Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = m96Var.h;
                        boolean z5 = !z4;
                        if (m96Var.a(z5, new k96(m96Var, z4, b3))) {
                            m96Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(a4cVar2);
        m4c m4cVar = new m4c(12, null, context);
        this.d = m4cVar;
        m4cVar.setText(uo6.M0(2131752223, null));
        addView(m4cVar);
        m4c m4cVar2 = new m4c(12, null, context);
        this.e = m4cVar2;
        m4cVar2.setText(uo6.M0(2131752228, null));
        addView(m4cVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        a4cVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, k96 k96Var);

    public boolean b(boolean z, l96 l96Var) {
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
        a4c a4cVar = this.c;
        a4cVar.setAlpha(f);
        float f2 = 1.0f - f;
        a4cVar.setTranslationY((-cn.M(16.0f)) * f2);
        a4cVar.setScaleY(1.0f - (0.1f * f2));
        int M = a4cVar.getMeasuredHeight() <= 0 ? cn.M(50.0f) : a4cVar.getMeasuredHeight();
        m4c m4cVar = this.d;
        m4cVar.setAlpha(f2);
        float f3 = (-M) * f2;
        m4cVar.setTranslationY(((-cn.M(4.0f)) * f) + f3);
        m4c m4cVar2 = this.e;
        m4cVar2.setAlpha(f);
        m4cVar2.setTranslationY((cn.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        a4c a4cVar = this.b;
        if (a4cVar.getVisibility() == 0) {
            int i6 = i3 - i;
            tr5 tr5Var = this.a;
            int measuredHeight = tr5Var.getMeasuredHeight();
            tr5Var.layout(0, 0, i6, measuredHeight);
            i5 = a4cVar.getMeasuredHeight() + measuredHeight;
            a4cVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        a4c a4cVar2 = this.c;
        int measuredHeight2 = a4cVar2.getMeasuredHeight() + i5;
        a4cVar2.layout(0, i5, i7, measuredHeight2);
        m4c m4cVar = this.d;
        m4cVar.layout(0, measuredHeight2, i7, m4cVar.getMeasuredHeight() + measuredHeight2);
        m4c m4cVar2 = this.e;
        m4cVar2.layout(0, measuredHeight2, i7, m4cVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        tr5 tr5Var = this.a;
        int i3 = this.w;
        tr5Var.measure(i, i3);
        a4c a4cVar = this.b;
        a4cVar.measure(i, i3);
        a4c a4cVar2 = this.c;
        a4cVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (a4cVar.getVisibility() == 0) {
            measuredHeight = (a4cVar2.getMeasuredHeight() * this.s) + a4cVar.getMeasuredHeight() + tr5Var.getMeasuredHeight();
        } else {
            measuredHeight = a4cVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + cn.Y1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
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
        a4c a4cVar = this.b;
        a4cVar.setChecked(z);
        a4cVar.setDivider(this.f);
        boolean z2 = this.h;
        a4c a4cVar2 = this.c;
        a4cVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(k93.f);
        this.r.addUpdateListener(new lh4((Object) this, (byte) 29));
        this.r.addListener(new qo4((Object) this, (byte) 18));
        a4cVar2.setVisibility(0);
        this.r.start();
    }
}

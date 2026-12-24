// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class n36 extends LinearLayout {
    public final jm5 a;
    public final kxb b;
    public final kxb c;
    public final wxb d;
    public final wxb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public n36(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        jm5 jm5Var = new jm5(context, 20);
        this.a = jm5Var;
        jm5Var.setText(wi6.M0(2131752257, null));
        r1c.h(p0c.X5, null, jm5Var);
        addView(jm5Var);
        kxb kxbVar = new kxb(context, 20);
        this.b = kxbVar;
        String M0 = wi6.M0(2131752256, null);
        boolean z = this.f;
        kxbVar.f(M0, z, z);
        kxbVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        kxbVar.setOnClickListener(new View.OnClickListener(this) { // from class: k36
            public final /* synthetic */ n36 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                n36 n36Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = n36Var.f;
                        boolean z3 = !z2;
                        if (n36Var.b(z3, new m36(n36Var, n36Var.h, z2, b3))) {
                            n36Var.setJoinRequest(false);
                            n36Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = n36Var.h;
                        boolean z5 = !z4;
                        if (n36Var.a(z5, new l36(n36Var, z4, b3))) {
                            n36Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(kxbVar);
        kxb kxbVar2 = new kxb(context, 20);
        this.c = kxbVar2;
        kxbVar2.f(wi6.M0(2131752261, null), this.h, false);
        kxbVar2.setPivotY(0.0f);
        kxbVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        kxbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: k36
            public final /* synthetic */ n36 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                n36 n36Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = n36Var.f;
                        boolean z3 = !z2;
                        if (n36Var.b(z3, new m36(n36Var, n36Var.h, z2, b3))) {
                            n36Var.setJoinRequest(false);
                            n36Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = n36Var.h;
                        boolean z5 = !z4;
                        if (n36Var.a(z5, new l36(n36Var, z4, b3))) {
                            n36Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(kxbVar2);
        wxb wxbVar = new wxb(12, null, context);
        this.d = wxbVar;
        wxbVar.setText(wi6.M0(2131752255, null));
        addView(wxbVar);
        wxb wxbVar2 = new wxb(12, null, context);
        this.e = wxbVar2;
        wxbVar2.setText(wi6.M0(2131752260, null));
        addView(wxbVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        kxbVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, l36 l36Var);

    public boolean b(boolean z, m36 m36Var) {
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
        kxb kxbVar = this.c;
        kxbVar.setAlpha(f);
        float f2 = 1.0f - f;
        kxbVar.setTranslationY((-bm.M(16.0f)) * f2);
        kxbVar.setScaleY(1.0f - (0.1f * f2));
        int M = kxbVar.getMeasuredHeight() <= 0 ? bm.M(50.0f) : kxbVar.getMeasuredHeight();
        wxb wxbVar = this.d;
        wxbVar.setAlpha(f2);
        float f3 = (-M) * f2;
        wxbVar.setTranslationY(((-bm.M(4.0f)) * f) + f3);
        wxb wxbVar2 = this.e;
        wxbVar2.setAlpha(f);
        wxbVar2.setTranslationY((bm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        kxb kxbVar = this.b;
        if (kxbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            jm5 jm5Var = this.a;
            int measuredHeight = jm5Var.getMeasuredHeight();
            jm5Var.layout(0, 0, i6, measuredHeight);
            i5 = kxbVar.getMeasuredHeight() + measuredHeight;
            kxbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        kxb kxbVar2 = this.c;
        int measuredHeight2 = kxbVar2.getMeasuredHeight() + i5;
        kxbVar2.layout(0, i5, i7, measuredHeight2);
        wxb wxbVar = this.d;
        wxbVar.layout(0, measuredHeight2, i7, wxbVar.getMeasuredHeight() + measuredHeight2);
        wxb wxbVar2 = this.e;
        wxbVar2.layout(0, measuredHeight2, i7, wxbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        jm5 jm5Var = this.a;
        int i3 = this.w;
        jm5Var.measure(i, i3);
        kxb kxbVar = this.b;
        kxbVar.measure(i, i3);
        kxb kxbVar2 = this.c;
        kxbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (kxbVar.getVisibility() == 0) {
            measuredHeight = (kxbVar2.getMeasuredHeight() * this.s) + kxbVar.getMeasuredHeight() + jm5Var.getMeasuredHeight();
        } else {
            measuredHeight = kxbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + bm.Y1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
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
        kxb kxbVar = this.b;
        kxbVar.setChecked(z);
        kxbVar.setDivider(this.f);
        boolean z2 = this.h;
        kxb kxbVar2 = this.c;
        kxbVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(a73.f);
        this.r.addUpdateListener(new kd4((Object) this, (byte) 26));
        this.r.addListener(new xx4((Object) this, (byte) 16));
        kxbVar2.setVisibility(0);
        this.r.start();
    }
}

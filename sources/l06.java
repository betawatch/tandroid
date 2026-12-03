// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class l06 extends LinearLayout {
    public final hj5 a;
    public final uqb b;
    public final uqb c;
    public final grb d;
    public final grb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public l06(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        hj5 hj5Var = new hj5(context, 20);
        this.a = hj5Var;
        hj5Var.setText(qf6.M0(2131752258, null));
        uub.h(wtb.d6, null, hj5Var);
        addView(hj5Var);
        uqb uqbVar = new uqb(context, 20);
        this.b = uqbVar;
        String M0 = qf6.M0(2131752257, null);
        boolean z = this.f;
        uqbVar.f(M0, z, z);
        uqbVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        uqbVar.setOnClickListener(new View.OnClickListener(this) { // from class: i06
            public final /* synthetic */ l06 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                l06 l06Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = l06Var.f;
                        boolean z3 = !z2;
                        if (l06Var.b(z3, new k06(l06Var, l06Var.h, z2, b3))) {
                            l06Var.setJoinRequest(false);
                            l06Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = l06Var.h;
                        boolean z5 = !z4;
                        if (l06Var.a(z5, new j06(l06Var, z4, b3))) {
                            l06Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(uqbVar);
        uqb uqbVar2 = new uqb(context, 20);
        this.c = uqbVar2;
        uqbVar2.f(qf6.M0(2131752262, null), this.h, false);
        uqbVar2.setPivotY(0.0f);
        uqbVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        uqbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: i06
            public final /* synthetic */ l06 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                l06 l06Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = l06Var.f;
                        boolean z3 = !z2;
                        if (l06Var.b(z3, new k06(l06Var, l06Var.h, z2, b3))) {
                            l06Var.setJoinRequest(false);
                            l06Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = l06Var.h;
                        boolean z5 = !z4;
                        if (l06Var.a(z5, new j06(l06Var, z4, b3))) {
                            l06Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(uqbVar2);
        grb grbVar = new grb(12, null, context);
        this.d = grbVar;
        grbVar.setText(qf6.M0(2131752256, null));
        addView(grbVar);
        grb grbVar2 = new grb(12, null, context);
        this.e = grbVar2;
        grbVar2.setText(qf6.M0(2131752261, null));
        addView(grbVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        uqbVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, j06 j06Var);

    public boolean b(boolean z, k06 k06Var) {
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
        uqb uqbVar = this.c;
        uqbVar.setAlpha(f);
        float f2 = 1.0f - f;
        uqbVar.setTranslationY((-pl.M(16.0f)) * f2);
        uqbVar.setScaleY(1.0f - (0.1f * f2));
        int M = uqbVar.getMeasuredHeight() <= 0 ? pl.M(50.0f) : uqbVar.getMeasuredHeight();
        grb grbVar = this.d;
        grbVar.setAlpha(f2);
        float f3 = (-M) * f2;
        grbVar.setTranslationY(((-pl.M(4.0f)) * f) + f3);
        grb grbVar2 = this.e;
        grbVar2.setAlpha(f);
        grbVar2.setTranslationY((pl.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        uqb uqbVar = this.b;
        if (uqbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            hj5 hj5Var = this.a;
            int measuredHeight = hj5Var.getMeasuredHeight();
            hj5Var.layout(0, 0, i6, measuredHeight);
            i5 = uqbVar.getMeasuredHeight() + measuredHeight;
            uqbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        uqb uqbVar2 = this.c;
        int measuredHeight2 = uqbVar2.getMeasuredHeight() + i5;
        uqbVar2.layout(0, i5, i7, measuredHeight2);
        grb grbVar = this.d;
        grbVar.layout(0, measuredHeight2, i7, grbVar.getMeasuredHeight() + measuredHeight2);
        grb grbVar2 = this.e;
        grbVar2.layout(0, measuredHeight2, i7, grbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        hj5 hj5Var = this.a;
        int i3 = this.w;
        hj5Var.measure(i, i3);
        uqb uqbVar = this.b;
        uqbVar.measure(i, i3);
        uqb uqbVar2 = this.c;
        uqbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (uqbVar.getVisibility() == 0) {
            measuredHeight = (uqbVar2.getMeasuredHeight() * this.s) + uqbVar.getMeasuredHeight() + hj5Var.getMeasuredHeight();
        } else {
            measuredHeight = uqbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + pl.W1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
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
        uqb uqbVar = this.b;
        uqbVar.setChecked(z);
        uqbVar.setDivider(this.f);
        boolean z2 = this.h;
        uqb uqbVar2 = this.c;
        uqbVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(k63.f);
        this.r.addUpdateListener(new yh4((Object) this, (byte) 20));
        this.r.addListener(new be5((Object) this, (byte) 9));
        uqbVar2.setVisibility(0);
        this.r.start();
    }
}

// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class j06 extends LinearLayout {
    public final fj5 a;
    public final tqb b;
    public final tqb c;
    public final frb d;
    public final frb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public j06(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        fj5 fj5Var = new fj5(context, 20);
        this.a = fj5Var;
        fj5Var.setText(of6.M0(2131752258, null));
        uub.h(wtb.d6, null, fj5Var);
        addView(fj5Var);
        tqb tqbVar = new tqb(context, 20);
        this.b = tqbVar;
        String M0 = of6.M0(2131752257, null);
        boolean z = this.f;
        tqbVar.f(M0, z, z);
        tqbVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        tqbVar.setOnClickListener(new View.OnClickListener(this) { // from class: g06
            public final /* synthetic */ j06 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                j06 j06Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = j06Var.f;
                        boolean z3 = !z2;
                        if (j06Var.b(z3, new i06(j06Var, j06Var.h, z2, b3))) {
                            j06Var.setJoinRequest(false);
                            j06Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = j06Var.h;
                        boolean z5 = !z4;
                        if (j06Var.a(z5, new h06(j06Var, z4, b3))) {
                            j06Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(tqbVar);
        tqb tqbVar2 = new tqb(context, 20);
        this.c = tqbVar2;
        tqbVar2.f(of6.M0(2131752262, null), this.h, false);
        tqbVar2.setPivotY(0.0f);
        tqbVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        tqbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: g06
            public final /* synthetic */ j06 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                j06 j06Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = j06Var.f;
                        boolean z3 = !z2;
                        if (j06Var.b(z3, new i06(j06Var, j06Var.h, z2, b3))) {
                            j06Var.setJoinRequest(false);
                            j06Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = j06Var.h;
                        boolean z5 = !z4;
                        if (j06Var.a(z5, new h06(j06Var, z4, b3))) {
                            j06Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(tqbVar2);
        frb frbVar = new frb(12, null, context);
        this.d = frbVar;
        frbVar.setText(of6.M0(2131752256, null));
        addView(frbVar);
        frb frbVar2 = new frb(12, null, context);
        this.e = frbVar2;
        frbVar2.setText(of6.M0(2131752261, null));
        addView(frbVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        tqbVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, h06 h06Var);

    public boolean b(boolean z, i06 i06Var) {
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
        tqb tqbVar = this.c;
        tqbVar.setAlpha(f);
        float f2 = 1.0f - f;
        tqbVar.setTranslationY((-ol.M(16.0f)) * f2);
        tqbVar.setScaleY(1.0f - (0.1f * f2));
        int M = tqbVar.getMeasuredHeight() <= 0 ? ol.M(50.0f) : tqbVar.getMeasuredHeight();
        frb frbVar = this.d;
        frbVar.setAlpha(f2);
        float f3 = (-M) * f2;
        frbVar.setTranslationY(((-ol.M(4.0f)) * f) + f3);
        frb frbVar2 = this.e;
        frbVar2.setAlpha(f);
        frbVar2.setTranslationY((ol.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        tqb tqbVar = this.b;
        if (tqbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            fj5 fj5Var = this.a;
            int measuredHeight = fj5Var.getMeasuredHeight();
            fj5Var.layout(0, 0, i6, measuredHeight);
            i5 = tqbVar.getMeasuredHeight() + measuredHeight;
            tqbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        tqb tqbVar2 = this.c;
        int measuredHeight2 = tqbVar2.getMeasuredHeight() + i5;
        tqbVar2.layout(0, i5, i7, measuredHeight2);
        frb frbVar = this.d;
        frbVar.layout(0, measuredHeight2, i7, frbVar.getMeasuredHeight() + measuredHeight2);
        frb frbVar2 = this.e;
        frbVar2.layout(0, measuredHeight2, i7, frbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        fj5 fj5Var = this.a;
        int i3 = this.w;
        fj5Var.measure(i, i3);
        tqb tqbVar = this.b;
        tqbVar.measure(i, i3);
        tqb tqbVar2 = this.c;
        tqbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (tqbVar.getVisibility() == 0) {
            measuredHeight = (tqbVar2.getMeasuredHeight() * this.s) + tqbVar.getMeasuredHeight() + fj5Var.getMeasuredHeight();
        } else {
            measuredHeight = tqbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + ol.V1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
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
        tqb tqbVar = this.b;
        tqbVar.setChecked(z);
        tqbVar.setDivider(this.f);
        boolean z2 = this.h;
        tqb tqbVar2 = this.c;
        tqbVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(j63.f);
        this.r.addUpdateListener(new xh4((Object) this, (byte) 20));
        this.r.addListener(new zd5((Object) this, (byte) 9));
        tqbVar2.setVisibility(0);
        this.r.start();
    }
}

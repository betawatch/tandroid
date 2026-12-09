// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class d26 extends LinearLayout {
    public final zk5 a;
    public final ktb b;
    public final ktb c;
    public final wtb d;
    public final wtb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public d26(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        zk5 zk5Var = new zk5(context, 20);
        this.a = zk5Var;
        zk5Var.setText(kh6.M0(2131752259, null));
        lxb.h(nwb.d6, null, zk5Var);
        addView(zk5Var);
        ktb ktbVar = new ktb(context, 20);
        this.b = ktbVar;
        String M0 = kh6.M0(2131752258, null);
        boolean z = this.f;
        ktbVar.f(M0, z, z);
        ktbVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        ktbVar.setOnClickListener(new View.OnClickListener(this) { // from class: a26
            public final /* synthetic */ d26 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                d26 d26Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = d26Var.f;
                        boolean z3 = !z2;
                        if (d26Var.b(z3, new c26(d26Var, d26Var.h, z2, b3))) {
                            d26Var.setJoinRequest(false);
                            d26Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = d26Var.h;
                        boolean z5 = !z4;
                        if (d26Var.a(z5, new b26(d26Var, z4, b3))) {
                            d26Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(ktbVar);
        ktb ktbVar2 = new ktb(context, 20);
        this.c = ktbVar2;
        ktbVar2.f(kh6.M0(2131752263, null), this.h, false);
        ktbVar2.setPivotY(0.0f);
        ktbVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        ktbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: a26
            public final /* synthetic */ d26 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                d26 d26Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = d26Var.f;
                        boolean z3 = !z2;
                        if (d26Var.b(z3, new c26(d26Var, d26Var.h, z2, b3))) {
                            d26Var.setJoinRequest(false);
                            d26Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = d26Var.h;
                        boolean z5 = !z4;
                        if (d26Var.a(z5, new b26(d26Var, z4, b3))) {
                            d26Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(ktbVar2);
        wtb wtbVar = new wtb(12, null, context);
        this.d = wtbVar;
        wtbVar.setText(kh6.M0(2131752257, null));
        addView(wtbVar);
        wtb wtbVar2 = new wtb(12, null, context);
        this.e = wtbVar2;
        wtbVar2.setText(kh6.M0(2131752262, null));
        addView(wtbVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        ktbVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, b26 b26Var);

    public boolean b(boolean z, c26 c26Var) {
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
        ktb ktbVar = this.c;
        ktbVar.setAlpha(f);
        float f2 = 1.0f - f;
        ktbVar.setTranslationY((-bm.M(16.0f)) * f2);
        ktbVar.setScaleY(1.0f - (0.1f * f2));
        int M = ktbVar.getMeasuredHeight() <= 0 ? bm.M(50.0f) : ktbVar.getMeasuredHeight();
        wtb wtbVar = this.d;
        wtbVar.setAlpha(f2);
        float f3 = (-M) * f2;
        wtbVar.setTranslationY(((-bm.M(4.0f)) * f) + f3);
        wtb wtbVar2 = this.e;
        wtbVar2.setAlpha(f);
        wtbVar2.setTranslationY((bm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ktb ktbVar = this.b;
        if (ktbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            zk5 zk5Var = this.a;
            int measuredHeight = zk5Var.getMeasuredHeight();
            zk5Var.layout(0, 0, i6, measuredHeight);
            i5 = ktbVar.getMeasuredHeight() + measuredHeight;
            ktbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        ktb ktbVar2 = this.c;
        int measuredHeight2 = ktbVar2.getMeasuredHeight() + i5;
        ktbVar2.layout(0, i5, i7, measuredHeight2);
        wtb wtbVar = this.d;
        wtbVar.layout(0, measuredHeight2, i7, wtbVar.getMeasuredHeight() + measuredHeight2);
        wtb wtbVar2 = this.e;
        wtbVar2.layout(0, measuredHeight2, i7, wtbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        zk5 zk5Var = this.a;
        int i3 = this.w;
        zk5Var.measure(i, i3);
        ktb ktbVar = this.b;
        ktbVar.measure(i, i3);
        ktb ktbVar2 = this.c;
        ktbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (ktbVar.getVisibility() == 0) {
            measuredHeight = (ktbVar2.getMeasuredHeight() * this.s) + ktbVar.getMeasuredHeight() + zk5Var.getMeasuredHeight();
        } else {
            measuredHeight = ktbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + bm.X1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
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
        ktb ktbVar = this.b;
        ktbVar.setChecked(z);
        ktbVar.setDivider(this.f);
        boolean z2 = this.h;
        ktb ktbVar2 = this.c;
        ktbVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(t63.f);
        this.r.addUpdateListener(new gc4((Object) this, (byte) 28));
        this.r.addListener(new cx4((Object) this, (byte) 15));
        ktbVar2.setVisibility(0);
        this.r.start();
    }
}

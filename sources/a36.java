// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class a36 extends LinearLayout {
    public final wl5 a;
    public final cvb b;
    public final cvb c;
    public final ovb d;
    public final ovb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public a36(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        wl5 wl5Var = new wl5(context, 20);
        this.a = wl5Var;
        wl5Var.setText(ii6.M0(2131752260, null));
        gzb.h(eyb.X5, null, wl5Var);
        addView(wl5Var);
        cvb cvbVar = new cvb(context, 20);
        this.b = cvbVar;
        String M0 = ii6.M0(2131752259, null);
        boolean z = this.f;
        cvbVar.f(M0, z, z);
        cvbVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        cvbVar.setOnClickListener(new View.OnClickListener(this) { // from class: x26
            public final /* synthetic */ a36 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                a36 a36Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = a36Var.f;
                        boolean z3 = !z2;
                        if (a36Var.b(z3, new z26(a36Var, a36Var.h, z2, b3))) {
                            a36Var.setJoinRequest(false);
                            a36Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = a36Var.h;
                        boolean z5 = !z4;
                        if (a36Var.a(z5, new y26(a36Var, z4, b3))) {
                            a36Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(cvbVar);
        cvb cvbVar2 = new cvb(context, 20);
        this.c = cvbVar2;
        cvbVar2.f(ii6.M0(2131752264, null), this.h, false);
        cvbVar2.setPivotY(0.0f);
        cvbVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        cvbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: x26
            public final /* synthetic */ a36 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                a36 a36Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = a36Var.f;
                        boolean z3 = !z2;
                        if (a36Var.b(z3, new z26(a36Var, a36Var.h, z2, b3))) {
                            a36Var.setJoinRequest(false);
                            a36Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = a36Var.h;
                        boolean z5 = !z4;
                        if (a36Var.a(z5, new y26(a36Var, z4, b3))) {
                            a36Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(cvbVar2);
        ovb ovbVar = new ovb(12, null, context);
        this.d = ovbVar;
        ovbVar.setText(ii6.M0(2131752258, null));
        addView(ovbVar);
        ovb ovbVar2 = new ovb(12, null, context);
        this.e = ovbVar2;
        ovbVar2.setText(ii6.M0(2131752263, null));
        addView(ovbVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        cvbVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, y26 y26Var);

    public boolean b(boolean z, z26 z26Var) {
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
        cvb cvbVar = this.c;
        cvbVar.setAlpha(f);
        float f2 = 1.0f - f;
        cvbVar.setTranslationY((-bm.M(16.0f)) * f2);
        cvbVar.setScaleY(1.0f - (0.1f * f2));
        int M = cvbVar.getMeasuredHeight() <= 0 ? bm.M(50.0f) : cvbVar.getMeasuredHeight();
        ovb ovbVar = this.d;
        ovbVar.setAlpha(f2);
        float f3 = (-M) * f2;
        ovbVar.setTranslationY(((-bm.M(4.0f)) * f) + f3);
        ovb ovbVar2 = this.e;
        ovbVar2.setAlpha(f);
        ovbVar2.setTranslationY((bm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        cvb cvbVar = this.b;
        if (cvbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            wl5 wl5Var = this.a;
            int measuredHeight = wl5Var.getMeasuredHeight();
            wl5Var.layout(0, 0, i6, measuredHeight);
            i5 = cvbVar.getMeasuredHeight() + measuredHeight;
            cvbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        cvb cvbVar2 = this.c;
        int measuredHeight2 = cvbVar2.getMeasuredHeight() + i5;
        cvbVar2.layout(0, i5, i7, measuredHeight2);
        ovb ovbVar = this.d;
        ovbVar.layout(0, measuredHeight2, i7, ovbVar.getMeasuredHeight() + measuredHeight2);
        ovb ovbVar2 = this.e;
        ovbVar2.layout(0, measuredHeight2, i7, ovbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        wl5 wl5Var = this.a;
        int i3 = this.w;
        wl5Var.measure(i, i3);
        cvb cvbVar = this.b;
        cvbVar.measure(i, i3);
        cvb cvbVar2 = this.c;
        cvbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (cvbVar.getVisibility() == 0) {
            measuredHeight = (cvbVar2.getMeasuredHeight() * this.s) + cvbVar.getMeasuredHeight() + wl5Var.getMeasuredHeight();
        } else {
            measuredHeight = cvbVar2.getMeasuredHeight();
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
        cvb cvbVar = this.b;
        cvbVar.setChecked(z);
        cvbVar.setDivider(this.f);
        boolean z2 = this.h;
        cvb cvbVar2 = this.c;
        cvbVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(f73.f);
        this.r.addUpdateListener(new nd4((Object) this, (byte) 26));
        this.r.addListener(new qx4((Object) this, (byte) 16));
        cvbVar2.setVisibility(0);
        this.r.start();
    }
}

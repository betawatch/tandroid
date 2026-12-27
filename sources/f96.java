// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class f96 extends LinearLayout {
    public final mr5 a;
    public final cnd b;
    public final cnd c;
    public final ond d;
    public final ond e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public f96(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        mr5 mr5Var = new mr5(context, 20);
        this.a = mr5Var;
        mr5Var.setText(oo6.M0(2131752225, null));
        hrd.h(fqd.X5, null, mr5Var);
        addView(mr5Var);
        cnd cndVar = new cnd(context, 20);
        this.b = cndVar;
        String M0 = oo6.M0(2131752224, null);
        boolean z = this.f;
        cndVar.f(M0, z, z);
        cndVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        cndVar.setOnClickListener(new View.OnClickListener(this) { // from class: c96
            public final /* synthetic */ f96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                f96 f96Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = f96Var.f;
                        boolean z3 = !z2;
                        if (f96Var.b(z3, new e96(f96Var, f96Var.h, z2, b3))) {
                            f96Var.setJoinRequest(false);
                            f96Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = f96Var.h;
                        boolean z5 = !z4;
                        if (f96Var.a(z5, new d96(f96Var, z4, b3))) {
                            f96Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(cndVar);
        cnd cndVar2 = new cnd(context, 20);
        this.c = cndVar2;
        cndVar2.f(oo6.M0(2131752229, null), this.h, false);
        cndVar2.setPivotY(0.0f);
        cndVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        cndVar2.setOnClickListener(new View.OnClickListener(this) { // from class: c96
            public final /* synthetic */ f96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                f96 f96Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = f96Var.f;
                        boolean z3 = !z2;
                        if (f96Var.b(z3, new e96(f96Var, f96Var.h, z2, b3))) {
                            f96Var.setJoinRequest(false);
                            f96Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = f96Var.h;
                        boolean z5 = !z4;
                        if (f96Var.a(z5, new d96(f96Var, z4, b3))) {
                            f96Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(cndVar2);
        ond ondVar = new ond(12, null, context);
        this.d = ondVar;
        ondVar.setText(oo6.M0(2131752223, null));
        addView(ondVar);
        ond ondVar2 = new ond(12, null, context);
        this.e = ondVar2;
        ondVar2.setText(oo6.M0(2131752228, null));
        addView(ondVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        cndVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, d96 d96Var);

    public boolean b(boolean z, e96 e96Var) {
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
        cnd cndVar = this.c;
        cndVar.setAlpha(f);
        float f2 = 1.0f - f;
        cndVar.setTranslationY((-an.M(16.0f)) * f2);
        cndVar.setScaleY(1.0f - (0.1f * f2));
        int M = cndVar.getMeasuredHeight() <= 0 ? an.M(50.0f) : cndVar.getMeasuredHeight();
        ond ondVar = this.d;
        ondVar.setAlpha(f2);
        float f3 = (-M) * f2;
        ondVar.setTranslationY(((-an.M(4.0f)) * f) + f3);
        ond ondVar2 = this.e;
        ondVar2.setAlpha(f);
        ondVar2.setTranslationY((an.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        cnd cndVar = this.b;
        if (cndVar.getVisibility() == 0) {
            int i6 = i3 - i;
            mr5 mr5Var = this.a;
            int measuredHeight = mr5Var.getMeasuredHeight();
            mr5Var.layout(0, 0, i6, measuredHeight);
            i5 = cndVar.getMeasuredHeight() + measuredHeight;
            cndVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        cnd cndVar2 = this.c;
        int measuredHeight2 = cndVar2.getMeasuredHeight() + i5;
        cndVar2.layout(0, i5, i7, measuredHeight2);
        ond ondVar = this.d;
        ondVar.layout(0, measuredHeight2, i7, ondVar.getMeasuredHeight() + measuredHeight2);
        ond ondVar2 = this.e;
        ondVar2.layout(0, measuredHeight2, i7, ondVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        mr5 mr5Var = this.a;
        int i3 = this.w;
        mr5Var.measure(i, i3);
        cnd cndVar = this.b;
        cndVar.measure(i, i3);
        cnd cndVar2 = this.c;
        cndVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (cndVar.getVisibility() == 0) {
            measuredHeight = (cndVar2.getMeasuredHeight() * this.s) + cndVar.getMeasuredHeight() + mr5Var.getMeasuredHeight();
        } else {
            measuredHeight = cndVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + an.Y1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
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
        cnd cndVar = this.b;
        cndVar.setChecked(z);
        cndVar.setDivider(this.f);
        boolean z2 = this.h;
        cnd cndVar2 = this.c;
        cndVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(c93.f);
        this.r.addUpdateListener(new fh4((Object) this, (byte) 29));
        this.r.addListener(new io4((Object) this, (byte) 18));
        cndVar2.setVisibility(0);
        this.r.start();
    }
}

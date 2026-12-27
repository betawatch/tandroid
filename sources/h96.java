// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class h96 extends LinearLayout {
    public final or5 a;
    public final lod b;
    public final lod c;
    public final xod d;
    public final xod e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public h96(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        or5 or5Var = new or5(context, 20);
        this.a = or5Var;
        or5Var.setText(qo6.M0(2131752225, null));
        qsd.h(ord.X5, null, or5Var);
        addView(or5Var);
        lod lodVar = new lod(context, 20);
        this.b = lodVar;
        String M0 = qo6.M0(2131752224, null);
        boolean z = this.f;
        lodVar.f(M0, z, z);
        lodVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        lodVar.setOnClickListener(new View.OnClickListener(this) { // from class: e96
            public final /* synthetic */ h96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                h96 h96Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = h96Var.f;
                        boolean z3 = !z2;
                        if (h96Var.b(z3, new g96(h96Var, h96Var.h, z2, b3))) {
                            h96Var.setJoinRequest(false);
                            h96Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = h96Var.h;
                        boolean z5 = !z4;
                        if (h96Var.a(z5, new f96(h96Var, z4, b3))) {
                            h96Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(lodVar);
        lod lodVar2 = new lod(context, 20);
        this.c = lodVar2;
        lodVar2.f(qo6.M0(2131752229, null), this.h, false);
        lodVar2.setPivotY(0.0f);
        lodVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        lodVar2.setOnClickListener(new View.OnClickListener(this) { // from class: e96
            public final /* synthetic */ h96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                h96 h96Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = h96Var.f;
                        boolean z3 = !z2;
                        if (h96Var.b(z3, new g96(h96Var, h96Var.h, z2, b3))) {
                            h96Var.setJoinRequest(false);
                            h96Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = h96Var.h;
                        boolean z5 = !z4;
                        if (h96Var.a(z5, new f96(h96Var, z4, b3))) {
                            h96Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(lodVar2);
        xod xodVar = new xod(12, null, context);
        this.d = xodVar;
        xodVar.setText(qo6.M0(2131752223, null));
        addView(xodVar);
        xod xodVar2 = new xod(12, null, context);
        this.e = xodVar2;
        xodVar2.setText(qo6.M0(2131752228, null));
        addView(xodVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        lodVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, f96 f96Var);

    public boolean b(boolean z, g96 g96Var) {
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
        lod lodVar = this.c;
        lodVar.setAlpha(f);
        float f2 = 1.0f - f;
        lodVar.setTranslationY((-an.M(16.0f)) * f2);
        lodVar.setScaleY(1.0f - (0.1f * f2));
        int M = lodVar.getMeasuredHeight() <= 0 ? an.M(50.0f) : lodVar.getMeasuredHeight();
        xod xodVar = this.d;
        xodVar.setAlpha(f2);
        float f3 = (-M) * f2;
        xodVar.setTranslationY(((-an.M(4.0f)) * f) + f3);
        xod xodVar2 = this.e;
        xodVar2.setAlpha(f);
        xodVar2.setTranslationY((an.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        lod lodVar = this.b;
        if (lodVar.getVisibility() == 0) {
            int i6 = i3 - i;
            or5 or5Var = this.a;
            int measuredHeight = or5Var.getMeasuredHeight();
            or5Var.layout(0, 0, i6, measuredHeight);
            i5 = lodVar.getMeasuredHeight() + measuredHeight;
            lodVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        lod lodVar2 = this.c;
        int measuredHeight2 = lodVar2.getMeasuredHeight() + i5;
        lodVar2.layout(0, i5, i7, measuredHeight2);
        xod xodVar = this.d;
        xodVar.layout(0, measuredHeight2, i7, xodVar.getMeasuredHeight() + measuredHeight2);
        xod xodVar2 = this.e;
        xodVar2.layout(0, measuredHeight2, i7, xodVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        or5 or5Var = this.a;
        int i3 = this.w;
        or5Var.measure(i, i3);
        lod lodVar = this.b;
        lodVar.measure(i, i3);
        lod lodVar2 = this.c;
        lodVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (lodVar.getVisibility() == 0) {
            measuredHeight = (lodVar2.getMeasuredHeight() * this.s) + lodVar.getMeasuredHeight() + or5Var.getMeasuredHeight();
        } else {
            measuredHeight = lodVar2.getMeasuredHeight();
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
        lod lodVar = this.b;
        lodVar.setChecked(z);
        lodVar.setDivider(this.f);
        boolean z2 = this.h;
        lod lodVar2 = this.c;
        lodVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(d93.f);
        this.r.addUpdateListener(new gh4((Object) this, (byte) 29));
        this.r.addListener(new jo4((Object) this, (byte) 18));
        lodVar2.setVisibility(0);
        this.r.start();
    }
}

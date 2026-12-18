// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class h86 extends LinearLayout {
    public final qq5 a;
    public final f3c b;
    public final f3c c;
    public final r3c d;
    public final r3c e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public h86(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        qq5 qq5Var = new qq5(context, 20);
        this.a = qq5Var;
        qq5Var.setText(on6.M0(2131752260, null));
        m7c.h(j6c.X5, null, qq5Var);
        addView(qq5Var);
        f3c f3cVar = new f3c(context, 20);
        this.b = f3cVar;
        String M0 = on6.M0(2131752259, null);
        boolean z = this.f;
        f3cVar.f(M0, z, z);
        f3cVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        f3cVar.setOnClickListener(new View.OnClickListener(this) { // from class: e86
            public final /* synthetic */ h86 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                h86 h86Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = h86Var.f;
                        boolean z3 = !z2;
                        if (h86Var.b(z3, new g86(h86Var, h86Var.h, z2, b3))) {
                            h86Var.setJoinRequest(false);
                            h86Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = h86Var.h;
                        boolean z5 = !z4;
                        if (h86Var.a(z5, new f86(h86Var, z4, b3))) {
                            h86Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(f3cVar);
        f3c f3cVar2 = new f3c(context, 20);
        this.c = f3cVar2;
        f3cVar2.f(on6.M0(2131752264, null), this.h, false);
        f3cVar2.setPivotY(0.0f);
        f3cVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        f3cVar2.setOnClickListener(new View.OnClickListener(this) { // from class: e86
            public final /* synthetic */ h86 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                h86 h86Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = h86Var.f;
                        boolean z3 = !z2;
                        if (h86Var.b(z3, new g86(h86Var, h86Var.h, z2, b3))) {
                            h86Var.setJoinRequest(false);
                            h86Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = h86Var.h;
                        boolean z5 = !z4;
                        if (h86Var.a(z5, new f86(h86Var, z4, b3))) {
                            h86Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(f3cVar2);
        r3c r3cVar = new r3c(12, null, context);
        this.d = r3cVar;
        r3cVar.setText(on6.M0(2131752258, null));
        addView(r3cVar);
        r3c r3cVar2 = new r3c(12, null, context);
        this.e = r3cVar2;
        r3cVar2.setText(on6.M0(2131752263, null));
        addView(r3cVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        f3cVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, f86 f86Var);

    public boolean b(boolean z, g86 g86Var) {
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
        f3c f3cVar = this.c;
        f3cVar.setAlpha(f);
        float f2 = 1.0f - f;
        f3cVar.setTranslationY((-cm.M(16.0f)) * f2);
        f3cVar.setScaleY(1.0f - (0.1f * f2));
        int M = f3cVar.getMeasuredHeight() <= 0 ? cm.M(50.0f) : f3cVar.getMeasuredHeight();
        r3c r3cVar = this.d;
        r3cVar.setAlpha(f2);
        float f3 = (-M) * f2;
        r3cVar.setTranslationY(((-cm.M(4.0f)) * f) + f3);
        r3c r3cVar2 = this.e;
        r3cVar2.setAlpha(f);
        r3cVar2.setTranslationY((cm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        f3c f3cVar = this.b;
        if (f3cVar.getVisibility() == 0) {
            int i6 = i3 - i;
            qq5 qq5Var = this.a;
            int measuredHeight = qq5Var.getMeasuredHeight();
            qq5Var.layout(0, 0, i6, measuredHeight);
            i5 = f3cVar.getMeasuredHeight() + measuredHeight;
            f3cVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        f3c f3cVar2 = this.c;
        int measuredHeight2 = f3cVar2.getMeasuredHeight() + i5;
        f3cVar2.layout(0, i5, i7, measuredHeight2);
        r3c r3cVar = this.d;
        r3cVar.layout(0, measuredHeight2, i7, r3cVar.getMeasuredHeight() + measuredHeight2);
        r3c r3cVar2 = this.e;
        r3cVar2.layout(0, measuredHeight2, i7, r3cVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        qq5 qq5Var = this.a;
        int i3 = this.w;
        qq5Var.measure(i, i3);
        f3c f3cVar = this.b;
        f3cVar.measure(i, i3);
        f3c f3cVar2 = this.c;
        f3cVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (f3cVar.getVisibility() == 0) {
            measuredHeight = (f3cVar2.getMeasuredHeight() * this.s) + f3cVar.getMeasuredHeight() + qq5Var.getMeasuredHeight();
        } else {
            measuredHeight = f3cVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + cm.X1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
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
        f3c f3cVar = this.b;
        f3cVar.setChecked(z);
        f3cVar.setDivider(this.f);
        boolean z2 = this.h;
        f3c f3cVar2 = this.c;
        f3cVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(i83.f);
        this.r.addUpdateListener(new kg4((Object) this, (byte) 27));
        this.r.addListener(new g15((Object) this, (byte) 16));
        f3cVar2.setVisibility(0);
        this.r.start();
    }
}

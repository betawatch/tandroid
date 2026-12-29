// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class l36 extends LinearLayout {
    public final bm5 a;
    public final tie b;
    public final tie c;
    public final fje d;
    public final fje e;
    public boolean f;
    public boolean h;
    public bxb n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public l36(Context context, bxb bxbVar) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = bxbVar;
        this.f = bxbVar.join_to_send;
        this.h = bxbVar.join_request;
        final byte b = 1;
        setOrientation(1);
        bm5 bm5Var = new bm5(context, 20);
        this.a = bm5Var;
        bm5Var.setText(fj6.M0(2131752225, null));
        ane.h(yle.X5, null, bm5Var);
        addView(bm5Var);
        tie tieVar = new tie(context, 20);
        this.b = tieVar;
        String M0 = fj6.M0(2131752224, null);
        boolean z = this.f;
        tieVar.f(M0, z, z);
        tieVar.setEnabled(bxbVar.creator || ((tL_chatAdminRights2 = bxbVar.admin_rights) != null && tL_chatAdminRights2.ban_users));
        tieVar.setOnClickListener(new View.OnClickListener(this) { // from class: i36
            public final /* synthetic */ l36 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                l36 l36Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = l36Var.f;
                        boolean z3 = !z2;
                        if (l36Var.b(z3, new k36(l36Var, l36Var.h, z2, b3))) {
                            l36Var.setJoinRequest(false);
                            l36Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = l36Var.h;
                        boolean z5 = !z4;
                        if (l36Var.a(z5, new j36(l36Var, z4, b3))) {
                            l36Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(tieVar);
        tie tieVar2 = new tie(context, 20);
        this.c = tieVar2;
        tieVar2.f(fj6.M0(2131752229, null), this.h, false);
        tieVar2.setPivotY(0.0f);
        tieVar2.setEnabled(bxbVar.creator || ((tL_chatAdminRights = bxbVar.admin_rights) != null && tL_chatAdminRights.ban_users));
        tieVar2.setOnClickListener(new View.OnClickListener(this) { // from class: i36
            public final /* synthetic */ l36 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                l36 l36Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = l36Var.f;
                        boolean z3 = !z2;
                        if (l36Var.b(z3, new k36(l36Var, l36Var.h, z2, b3))) {
                            l36Var.setJoinRequest(false);
                            l36Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = l36Var.h;
                        boolean z5 = !z4;
                        if (l36Var.a(z5, new j36(l36Var, z4, b3))) {
                            l36Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(tieVar2);
        fje fjeVar = new fje(12, null, context);
        this.d = fjeVar;
        fjeVar.setText(fj6.M0(2131752223, null));
        addView(fjeVar);
        fje fjeVar2 = new fje(12, null, context);
        this.e = fjeVar2;
        fjeVar2.setText(fj6.M0(2131752228, null));
        addView(fjeVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        tieVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, j36 j36Var);

    public boolean b(boolean z, k36 k36Var) {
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
        tie tieVar = this.c;
        tieVar.setAlpha(f);
        float f2 = 1.0f - f;
        tieVar.setTranslationY((-nm.M(16.0f)) * f2);
        tieVar.setScaleY(1.0f - (0.1f * f2));
        int M = tieVar.getMeasuredHeight() <= 0 ? nm.M(50.0f) : tieVar.getMeasuredHeight();
        fje fjeVar = this.d;
        fjeVar.setAlpha(f2);
        float f3 = (-M) * f2;
        fjeVar.setTranslationY(((-nm.M(4.0f)) * f) + f3);
        fje fjeVar2 = this.e;
        fjeVar2.setAlpha(f);
        fjeVar2.setTranslationY((nm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        tie tieVar = this.b;
        if (tieVar.getVisibility() == 0) {
            int i6 = i3 - i;
            bm5 bm5Var = this.a;
            int measuredHeight = bm5Var.getMeasuredHeight();
            bm5Var.layout(0, 0, i6, measuredHeight);
            i5 = tieVar.getMeasuredHeight() + measuredHeight;
            tieVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        tie tieVar2 = this.c;
        int measuredHeight2 = tieVar2.getMeasuredHeight() + i5;
        tieVar2.layout(0, i5, i7, measuredHeight2);
        fje fjeVar = this.d;
        fjeVar.layout(0, measuredHeight2, i7, fjeVar.getMeasuredHeight() + measuredHeight2);
        fje fjeVar2 = this.e;
        fjeVar2.layout(0, measuredHeight2, i7, fjeVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        bm5 bm5Var = this.a;
        int i3 = this.w;
        bm5Var.measure(i, i3);
        tie tieVar = this.b;
        tieVar.measure(i, i3);
        tie tieVar2 = this.c;
        tieVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (tieVar.getVisibility() == 0) {
            measuredHeight = (tieVar2.getMeasuredHeight() * this.s) + tieVar.getMeasuredHeight() + bm5Var.getMeasuredHeight();
        } else {
            measuredHeight = tieVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + nm.Y1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
    }

    public void setChat(bxb bxbVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.n = bxbVar;
        boolean z = true;
        this.b.setEnabled(bxbVar.creator || ((tL_chatAdminRights2 = bxbVar.admin_rights) != null && tL_chatAdminRights2.ban_users));
        bxb bxbVar2 = this.n;
        if (!bxbVar2.creator && ((tL_chatAdminRights = bxbVar2.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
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
        tie tieVar = this.b;
        tieVar.setChecked(z);
        tieVar.setDivider(this.f);
        boolean z2 = this.h;
        tie tieVar2 = this.c;
        tieVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(i63.f);
        this.r.addUpdateListener(new od4((Object) this, (byte) 29));
        this.r.addListener(new ui4((Object) this, (byte) 19));
        tieVar2.setVisibility(0);
        this.r.start();
    }
}

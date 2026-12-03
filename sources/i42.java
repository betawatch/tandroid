// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i42 extends FrameLayout {
    public final af0 a;
    public final cg0 b;
    public final tra c;
    public final di2 d;
    public final oc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public i42(Context context, rtb rtbVar) {
        super(context);
        this.e = new oc0(rtbVar);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(23.0f));
        boolean z = of6.a0;
        addView(af0Var, sye.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context, (byte) 1);
        this.b = cg0Var;
        ds7.i(cg0Var);
        uub.W(cg0Var, wtb.j5, rtbVar);
        cg0Var.setTypeface(ol.o());
        cg0Var.setTextSize(16);
        cg0Var.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z2 = of6.a0;
        addView(cg0Var, sye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        tra traVar = new tra(context);
        this.c = traVar;
        traVar.setTextSize(13);
        uub.W(traVar, wtb.q5, rtbVar);
        traVar.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z3 = of6.a0;
        addView(traVar, sye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        di2 di2Var = new di2(21, rtbVar, context);
        this.d = di2Var;
        di2Var.b(-1, wtb.d6, wtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        boolean z4 = of6.a0;
        addView(di2Var, sye.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, h42 h42Var, boolean z) {
        af0 af0Var = this.a;
        cg0 cg0Var = this.b;
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            cg0Var.l("", false);
            this.c.l("", false);
            af0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            oc0 oc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                oc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    oc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    oc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                cg0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                cg0Var.l(user3 != null ? lhc.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                af0Var.g(user4, oc0Var);
            } else {
                af0Var.setImageDrawable(oc0Var);
            }
        }
        Utilities.e.c(new fz1(this, h42Var, (byte) 12));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(70.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.h = i;
    }

    public void setStatus(CharSequence charSequence) {
        String str;
        this.r = charSequence;
        if (charSequence != null) {
            this.c.l(charSequence, false);
            return;
        }
        TLRPC.User user = this.f;
        if (user != null) {
            if (TextUtils.isEmpty(user.phone)) {
                this.c.l(of6.M0(2131747546, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.c(new g42(this, (byte) 0));
            }
        }
    }
}

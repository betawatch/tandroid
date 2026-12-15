// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n42 extends FrameLayout {
    public final mf0 a;
    public final og0 b;
    public final vva c;
    public final yi2 d;
    public final ad0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public n42(Context context, yxb yxbVar) {
        super(context);
        this.e = new ad0(yxbVar);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(23.0f));
        boolean z = hi6.a0;
        addView(mf0Var, h3f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        og0 og0Var = new og0(context, (byte) 1);
        this.b = og0Var;
        rv7.i(og0Var);
        ezb.W(og0Var, cyb.d5, yxbVar);
        og0Var.setTypeface(bm.o());
        og0Var.setTextSize(16);
        og0Var.setGravity((hi6.a0 ? 5 : 3) | 48);
        boolean z2 = hi6.a0;
        addView(og0Var, h3f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        vva vvaVar = new vva(context);
        this.c = vvaVar;
        vvaVar.setTextSize(13);
        ezb.W(vvaVar, cyb.k5, yxbVar);
        vvaVar.setGravity((hi6.a0 ? 5 : 3) | 48);
        boolean z3 = hi6.a0;
        addView(vvaVar, h3f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        yi2 yi2Var = new yi2(21, yxbVar, context);
        this.d = yi2Var;
        yi2Var.b(-1, cyb.X5, cyb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        boolean z4 = hi6.a0;
        addView(yi2Var, h3f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, m42 m42Var, boolean z) {
        mf0 mf0Var = this.a;
        og0 og0Var = this.b;
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            og0Var.l("", false);
            this.c.l("", false);
            mf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            ad0 ad0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                ad0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    ad0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    ad0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                og0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                og0Var.l(user3 != null ? rlc.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                mf0Var.g(user4, ad0Var);
            } else {
                mf0Var.setImageDrawable(ad0Var);
            }
        }
        Utilities.e.b(new kz1(this, m42Var, (byte) 11));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(hi6.a0 ? 0.0f : bm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(70.0f) : 0), getMeasuredHeight() - 1, cyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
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
                this.c.l(hi6.M0(2131747474, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new l42(this, (byte) 0));
            }
        }
    }
}

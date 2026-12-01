// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v32 extends FrameLayout {
    public final ne0 a;
    public final pf0 b;
    public final dra c;
    public final qh2 d;
    public final bc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public v32(Context context, ysb ysbVar) {
        super(context);
        this.e = new bc0(ysbVar);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(23.0f));
        boolean z = ve6.a0;
        addView(ne0Var, uxe.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        pf0 pf0Var = new pf0(context, (byte) 1);
        this.b = pf0Var;
        nr7.i(pf0Var);
        aub.W(pf0Var, ctb.j5, ysbVar);
        pf0Var.setTypeface(gl.o());
        pf0Var.setTextSize(16);
        pf0Var.setGravity((ve6.a0 ? 5 : 3) | 48);
        boolean z2 = ve6.a0;
        addView(pf0Var, uxe.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        dra draVar = new dra(context);
        this.c = draVar;
        draVar.setTextSize(13);
        aub.W(draVar, ctb.q5, ysbVar);
        draVar.setGravity((ve6.a0 ? 5 : 3) | 48);
        boolean z3 = ve6.a0;
        addView(draVar, uxe.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        qh2 qh2Var = new qh2(21, ysbVar, context);
        this.d = qh2Var;
        qh2Var.b(-1, ctb.d6, ctb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        boolean z4 = ve6.a0;
        addView(qh2Var, uxe.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, u32 u32Var, boolean z) {
        ne0 ne0Var = this.a;
        pf0 pf0Var = this.b;
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            pf0Var.l("", false);
            this.c.l("", false);
            ne0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            bc0 bc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                bc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    bc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    bc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                pf0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                pf0Var.l(user3 != null ? ogc.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                ne0Var.g(user4, bc0Var);
            } else {
                ne0Var.setImageDrawable(bc0Var);
            }
        }
        Utilities.e.c(new sy1(this, u32Var, (byte) 12));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(ve6.a0 ? 0.0f : gl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(70.0f) : 0), getMeasuredHeight() - 1, ctb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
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
                this.c.l(ve6.M0(2131747551, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.c(new t32(this, (byte) 0));
            }
        }
    }
}

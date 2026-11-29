// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b42 extends FrameLayout {
    public final df0 a;
    public final fg0 b;
    public final yoa c;
    public final vh2 d;
    public final rc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public b42(Context context, wqb wqbVar) {
        super(context);
        this.e = new rc0(wqbVar);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(23.0f));
        boolean z = nd6.a0;
        addView(df0Var, dve.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        fg0 fg0Var = new fg0(context, (byte) 1);
        this.b = fg0Var;
        op7.i(fg0Var);
        asb.W(fg0Var, brb.j5, wqbVar);
        fg0Var.setTypeface(hm.o());
        fg0Var.setTextSize(16);
        fg0Var.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z2 = nd6.a0;
        addView(fg0Var, dve.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        yoaVar.setTextSize(13);
        asb.W(yoaVar, brb.q5, wqbVar);
        yoaVar.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z3 = nd6.a0;
        addView(yoaVar, dve.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.d = vh2Var;
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(3);
        boolean z4 = nd6.a0;
        addView(vh2Var, dve.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, a42 a42Var, boolean z) {
        df0 df0Var = this.a;
        fg0 fg0Var = this.b;
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            fg0Var.l("", false);
            this.c.l("", false);
            df0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            rc0 rc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                rc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    rc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    rc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                fg0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                fg0Var.l(user3 != null ? nec.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                df0Var.g(user4, rc0Var);
            } else {
                df0Var.setImageDrawable(rc0Var);
            }
        }
        Utilities.e.c(new zy1(this, a42Var, (byte) 13));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(70.0f) : 0), getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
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
                this.c.l(nd6.M0(2131747527, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.c(new z32(this, (byte) 0));
            }
        }
    }
}

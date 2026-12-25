// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k62 extends FrameLayout {
    public final yg0 a;
    public final ai0 b;
    public final q4b c;
    public final dl2 d;
    public final le0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public k62(Context context, z6c z6cVar) {
        super(context);
        this.e = new le0(z6cVar);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(23.0f));
        boolean z = uo6.a0;
        addView(yg0Var, eff.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        ai0 ai0Var = new ai0(context, (byte) 1);
        this.b = ai0Var;
        v28.i(ai0Var);
        f8c.W(ai0Var, d7c.d5, z6cVar);
        ai0Var.setTypeface(cn.o());
        ai0Var.setTextSize(16);
        ai0Var.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z2 = uo6.a0;
        addView(ai0Var, eff.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        q4bVar.setTextSize(13);
        f8c.W(q4bVar, d7c.k5, z6cVar);
        q4bVar.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z3 = uo6.a0;
        addView(q4bVar, eff.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.d = dl2Var;
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(3);
        boolean z4 = uo6.a0;
        addView(dl2Var, eff.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, j62 j62Var, boolean z) {
        yg0 yg0Var = this.a;
        ai0 ai0Var = this.b;
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            ai0Var.l("", false);
            this.c.l("", false);
            yg0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            le0 le0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                le0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    le0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    le0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                ai0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                ai0Var.l(user3 != null ? lvc.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                yg0Var.g(user4, le0Var);
            } else {
                yg0Var.setImageDrawable(le0Var);
            }
        }
        Utilities.e.b(new a12(this, j62Var, (byte) 13));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(70.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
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
                this.c.l(uo6.M0(2131747397, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new i62(this, (byte) 0));
            }
        }
    }
}

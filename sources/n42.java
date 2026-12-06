// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n42 extends FrameLayout {
    public final gf0 a;
    public final ig0 b;
    public final tta c;
    public final ii2 d;
    public final uc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public n42(Context context, nvb nvbVar) {
        super(context);
        this.e = new uc0(nvbVar);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(23.0f));
        boolean z = fg6.a0;
        addView(gf0Var, n0f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        ig0 ig0Var = new ig0(context, (byte) 1);
        this.b = ig0Var;
        yt7.i(ig0Var);
        qwb.W(ig0Var, svb.j5, nvbVar);
        ig0Var.setTypeface(ul.o());
        ig0Var.setTextSize(16);
        ig0Var.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z2 = fg6.a0;
        addView(ig0Var, n0f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        ttaVar.setTextSize(13);
        qwb.W(ttaVar, svb.q5, nvbVar);
        ttaVar.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z3 = fg6.a0;
        addView(ttaVar, n0f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        ii2 ii2Var = new ii2(21, nvbVar, context);
        this.d = ii2Var;
        ii2Var.b(-1, svb.d6, svb.k7);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(3);
        boolean z4 = fg6.a0;
        addView(ii2Var, n0f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, m42 m42Var, boolean z) {
        gf0 gf0Var = this.a;
        ig0 ig0Var = this.b;
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            ig0Var.l("", false);
            this.c.l("", false);
            gf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            uc0 uc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                uc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    uc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    uc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                ig0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                ig0Var.l(user3 != null ? ijc.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                gf0Var.g(user4, uc0Var);
            } else {
                gf0Var.setImageDrawable(uc0Var);
            }
        }
        Utilities.e.b(new kz1(this, m42Var, (byte) 12));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(70.0f) : 0), getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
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
                this.c.l(fg6.M0(2131747507, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new l42(this, (byte) 0));
            }
        }
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n42 extends FrameLayout {
    public final lf0 a;
    public final ng0 b;
    public final kua c;
    public final mi2 d;
    public final zc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public n42(Context context, ewb ewbVar) {
        super(context);
        this.e = new zc0(ewbVar);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(23.0f));
        boolean z = jh6.a0;
        addView(lf0Var, b1f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        ng0 ng0Var = new ng0(context, (byte) 1);
        this.b = ng0Var;
        ru7.i(ng0Var);
        hxb.W(ng0Var, jwb.j5, ewbVar);
        ng0Var.setTypeface(am.o());
        ng0Var.setTextSize(16);
        ng0Var.setGravity((jh6.a0 ? 5 : 3) | 48);
        boolean z2 = jh6.a0;
        addView(ng0Var, b1f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.c = kuaVar;
        kuaVar.setTextSize(13);
        hxb.W(kuaVar, jwb.q5, ewbVar);
        kuaVar.setGravity((jh6.a0 ? 5 : 3) | 48);
        boolean z3 = jh6.a0;
        addView(kuaVar, b1f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        mi2 mi2Var = new mi2(21, ewbVar, context);
        this.d = mi2Var;
        mi2Var.b(-1, jwb.d6, jwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        boolean z4 = jh6.a0;
        addView(mi2Var, b1f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, m42 m42Var, boolean z) {
        lf0 lf0Var = this.a;
        ng0 ng0Var = this.b;
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            ng0Var.l("", false);
            this.c.l("", false);
            lf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            zc0 zc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                zc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    zc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    zc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                ng0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                ng0Var.l(user3 != null ? rjc.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                lf0Var.g(user4, zc0Var);
            } else {
                lf0Var.setImageDrawable(zc0Var);
            }
        }
        Utilities.e.b(new gz1(this, m42Var, (byte) 13));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(70.0f) : 0), getMeasuredHeight() - 1, jwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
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
                this.c.l(jh6.M0(2131747490, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new l42(this, (byte) 0));
            }
        }
    }
}

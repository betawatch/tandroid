// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i42 extends FrameLayout {
    public final bf0 a;
    public final dg0 b;
    public final gta c;
    public final di2 d;
    public final pc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public i42(Context context, hvb hvbVar) {
        super(context);
        this.e = new pc0(hvbVar);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(23.0f));
        boolean z = ag6.a0;
        addView(bf0Var, j0f.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        dg0 dg0Var = new dg0(context, (byte) 1);
        this.b = dg0Var;
        rt7.i(dg0Var);
        jwb.W(dg0Var, lvb.j5, hvbVar);
        dg0Var.setTypeface(pl.o());
        dg0Var.setTextSize(16);
        dg0Var.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z2 = ag6.a0;
        addView(dg0Var, j0f.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.c = gtaVar;
        gtaVar.setTextSize(13);
        jwb.W(gtaVar, lvb.q5, hvbVar);
        gtaVar.setGravity((ag6.a0 ? 5 : 3) | 48);
        boolean z3 = ag6.a0;
        addView(gtaVar, j0f.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        di2 di2Var = new di2(21, hvbVar, context);
        this.d = di2Var;
        di2Var.b(-1, lvb.d6, lvb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        boolean z4 = ag6.a0;
        addView(di2Var, j0f.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, h42 h42Var, boolean z) {
        bf0 bf0Var = this.a;
        dg0 dg0Var = this.b;
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            dg0Var.l("", false);
            this.c.l("", false);
            bf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            pc0 pc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                pc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    pc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    pc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                dg0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                dg0Var.l(user3 != null ? bjc.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                bf0Var.g(user4, pc0Var);
            } else {
                bf0Var.setImageDrawable(pc0Var);
            }
        }
        Utilities.e.b(new fz1(this, h42Var, (byte) 12));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(70.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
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
                this.c.l(ag6.M0(2131747506, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new g42(this, (byte) 0));
            }
        }
    }
}

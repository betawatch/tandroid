// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class j42 extends FrameLayout {
    public final bf0 a;
    public final dg0 b;
    public final ura c;
    public final ei2 d;
    public final pc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public j42(Context context, stb stbVar) {
        super(context);
        this.e = new pc0(stbVar);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(23.0f));
        boolean z = qf6.a0;
        addView(bf0Var, sye.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        dg0 dg0Var = new dg0(context, (byte) 1);
        this.b = dg0Var;
        es7.i(dg0Var);
        uub.W(dg0Var, wtb.j5, stbVar);
        dg0Var.setTypeface(pl.o());
        dg0Var.setTextSize(16);
        dg0Var.setGravity((qf6.a0 ? 5 : 3) | 48);
        boolean z2 = qf6.a0;
        addView(dg0Var, sye.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        ura uraVar = new ura(context);
        this.c = uraVar;
        uraVar.setTextSize(13);
        uub.W(uraVar, wtb.q5, stbVar);
        uraVar.setGravity((qf6.a0 ? 5 : 3) | 48);
        boolean z3 = qf6.a0;
        addView(uraVar, sye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        ei2 ei2Var = new ei2(21, stbVar, context);
        this.d = ei2Var;
        ei2Var.b(-1, wtb.d6, wtb.k7);
        ei2Var.setDrawUnchecked(false);
        ei2Var.setDrawBackgroundAsArc(3);
        boolean z4 = qf6.a0;
        addView(ei2Var, sye.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, i42 i42Var, boolean z) {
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
                dg0Var.l(user3 != null ? mhc.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                bf0Var.g(user4, pc0Var);
            } else {
                bf0Var.setImageDrawable(pc0Var);
            }
        }
        Utilities.e.b(new gz1(this, i42Var, (byte) 12));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(qf6.a0 ? 0.0f : pl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(70.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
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
                this.c.l(qf6.M0(2131747546, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new h42(this, (byte) 0));
            }
        }
    }
}

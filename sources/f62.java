// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f62 extends FrameLayout {
    public final vg0 a;
    public final xh0 b;
    public final i5b c;
    public final wk2 d;
    public final je0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public f62(Context context, krd krdVar) {
        super(context);
        this.e = new je0(krdVar);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(23.0f));
        boolean z = qo6.a0;
        addView(vg0Var, tzg.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        xh0 xh0Var = new xh0(context, (byte) 1);
        this.b = xh0Var;
        e38.i(xh0Var);
        qsd.W(xh0Var, ord.d5, krdVar);
        xh0Var.setTypeface(an.o());
        xh0Var.setTextSize(16);
        xh0Var.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z2 = qo6.a0;
        addView(xh0Var, tzg.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        i5bVar.setTextSize(13);
        qsd.W(i5bVar, ord.k5, krdVar);
        i5bVar.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z3 = qo6.a0;
        addView(i5bVar, tzg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        wk2 wk2Var = new wk2(21, krdVar, context);
        this.d = wk2Var;
        wk2Var.b(-1, ord.X5, ord.e7);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(3);
        boolean z4 = qo6.a0;
        addView(wk2Var, tzg.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, e62 e62Var, boolean z) {
        vg0 vg0Var = this.a;
        xh0 xh0Var = this.b;
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            xh0Var.l("", false);
            this.c.l("", false);
            vg0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            je0 je0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                je0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    je0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    je0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                xh0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                xh0Var.l(user3 != null ? zfe.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                vg0Var.g(user4, je0Var);
            } else {
                vg0Var.setImageDrawable(je0Var);
            }
        }
        Utilities.e.b(new v02(this, e62Var, (byte) 13));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(70.0f) : 0), getMeasuredHeight() - 1, ord.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.h = i;
    }

    public void setStatus(CharSequence charSequence) {
        String str;
        this.r = charSequence;
        byte b = 0;
        if (charSequence != null) {
            this.c.l(charSequence, false);
            return;
        }
        TLRPC.User user = this.f;
        if (user != null) {
            if (TextUtils.isEmpty(user.phone)) {
                this.c.l(qo6.M0(2131747397, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new d62(this, b));
            }
        }
    }
}

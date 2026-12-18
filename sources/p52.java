// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p52 extends FrameLayout {
    public final xf0 a;
    public final zg0 b;
    public final t3b c;
    public final ck2 d;
    public final ld0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public p52(Context context, f6c f6cVar) {
        super(context);
        this.e = new ld0(f6cVar);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(23.0f));
        boolean z = on6.a0;
        addView(xf0Var, zdf.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        zg0 zg0Var = new zg0(context, (byte) 1);
        this.b = zg0Var;
        v18.i(zg0Var);
        m7c.W(zg0Var, j6c.d5, f6cVar);
        zg0Var.setTypeface(cm.o());
        zg0Var.setTextSize(16);
        zg0Var.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z2 = on6.a0;
        addView(zg0Var, zdf.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        t3bVar.setTextSize(13);
        m7c.W(t3bVar, j6c.k5, f6cVar);
        t3bVar.setGravity((on6.a0 ? 5 : 3) | 48);
        boolean z3 = on6.a0;
        addView(t3bVar, zdf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.d = ck2Var;
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        boolean z4 = on6.a0;
        addView(ck2Var, zdf.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, o52 o52Var, boolean z) {
        xf0 xf0Var = this.a;
        zg0 zg0Var = this.b;
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            zg0Var.l("", false);
            this.c.l("", false);
            xf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            ld0 ld0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                ld0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    ld0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    ld0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                zg0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                zg0Var.l(user3 != null ? muc.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                xf0Var.g(user4, ld0Var);
            } else {
                xf0Var.setImageDrawable(ld0Var);
            }
        }
        Utilities.e.b(new e02(this, o52Var, (byte) 12));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(70.0f) : 0), getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + (this.x ? 1 : 0), TLObject.FLAG_30));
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
                this.c.l(on6.M0(2131747438, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new n52(this, (byte) 0));
            }
        }
    }
}

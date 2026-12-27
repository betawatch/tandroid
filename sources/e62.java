// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e62 extends FrameLayout {
    public final vg0 a;
    public final xh0 b;
    public final j4b c;
    public final vk2 d;
    public final je0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public e62(Context context, bqd bqdVar) {
        super(context);
        this.e = new je0(bqdVar);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(23.0f));
        boolean z = oo6.a0;
        addView(vg0Var, hyg.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 14.0f, 9.0f, z ? 14.0f : 0.0f, 0.0f));
        xh0 xh0Var = new xh0(context, (byte) 1);
        this.b = xh0Var;
        q28.i(xh0Var);
        hrd.W(xh0Var, fqd.d5, bqdVar);
        xh0Var.setTypeface(an.o());
        xh0Var.setTextSize(16);
        xh0Var.setGravity((oo6.a0 ? 5 : 3) | 48);
        boolean z2 = oo6.a0;
        addView(xh0Var, hyg.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 12.0f, z2 ? 72.0f : 28.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        this.c = j4bVar;
        j4bVar.setTextSize(13);
        hrd.W(j4bVar, fqd.k5, bqdVar);
        j4bVar.setGravity((oo6.a0 ? 5 : 3) | 48);
        boolean z3 = oo6.a0;
        addView(j4bVar, hyg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 36.0f, z3 ? 72.0f : 28.0f, 0.0f));
        vk2 vk2Var = new vk2(21, bqdVar, context);
        this.d = vk2Var;
        vk2Var.b(-1, fqd.X5, fqd.e7);
        vk2Var.setDrawUnchecked(false);
        vk2Var.setDrawBackgroundAsArc(3);
        boolean z4 = oo6.a0;
        addView(vk2Var, hyg.d(24, 24.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 44.0f, 37.0f, z4 ? 44.0f : 0.0f, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, d62 d62Var, boolean z) {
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
                xh0Var.l(user3 != null ? nee.r(user3) : "", false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                vg0Var.g(user4, je0Var);
            } else {
                vg0Var.setImageDrawable(je0Var);
            }
        }
        Utilities.e.b(new u02(this, d62Var, (byte) 13));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(70.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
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
                this.c.l(oo6.M0(2131747397, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new c62(this, b));
            }
        }
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hk8 extends View implements e8c {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final h8c d;
    public final Drawable e;
    public final z4c f;
    public final ud h;
    public final Paint n;
    public z4c r;
    public int s;
    public boolean w;
    public xk8 x;
    public xk8 y;

    public hk8(int i, long j, h8c h8cVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        pq7 v1 = pq7.v1(i);
        ht htVar = v1.r4;
        TLRPC.Chat N0 = v1.N0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !hh2.V(N0);
        this.c = z2;
        this.d = h8cVar;
        Drawable e = y50.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        n9c.x(this, e, l8c.k6, h8cVar, PorterDuff.Mode.SRC_IN);
        String M0 = xo6.M0(z ? z2 ? 2131752489 : 2131752494 : 2131752473, null);
        if (z && !z2 && pq7.v1(i).d4.getInt("boostingappearance", 0) < 3) {
            gq7 gq7Var = v1.K3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (gq7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, gq7Var.e(false));
                int max = Math.max(0, v1.K3.e(false));
                int min2 = Math.min(min, v1.K3.f());
                int max2 = Math.max(max, v1.K3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            cx2 cx2Var = htVar.k2;
            cx2 cx2Var2 = htVar.v2;
            cx2 cx2Var3 = htVar.u2;
            cx2 cx2Var4 = htVar.m2;
            cx2 cx2Var5 = htVar.l2;
            int min3 = Math.min(i3, cx2Var.f());
            int min4 = Math.min(i2, htVar.k2.f());
            gq7 gq7Var2 = v1.L3;
            if (gq7Var2 != null) {
                int min5 = Math.min(min3, gq7Var2.e(false));
                int max3 = Math.max(min4, v1.L3.e(false));
                min3 = Math.min(min5, v1.L3.f());
                min4 = Math.max(max3, v1.L3.f());
            }
            int min6 = Math.min(min3, cx2Var5.f());
            int max4 = Math.max(min4, cx2Var5.f());
            int min7 = Math.min(min6, cx2Var4.f());
            int max5 = Math.max(max4, cx2Var4.f());
            int min8 = Math.min(min7, cx2Var3.f());
            int max6 = Math.max(max5, cx2Var3.f());
            int min9 = Math.min(min8, cx2Var2.f());
            int max7 = Math.max(max6, cx2Var2.f());
            int i4 = N0 != null ? N0.level : 0;
            if (i4 < max7) {
                this.h = new ud(Math.max(i4, min9), h8cVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new z4c(M0, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = cn.M(64.0f) / 2;
        if (xo6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        yx3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - cn.M(171.0f);
        ud udVar = this.h;
        int M2 = udVar != null ? cn.M(8.0f) + udVar.getIntrinsicWidth() : 0;
        z4c z4cVar = this.f;
        z4cVar.p = measuredWidth - M2;
        float measuredWidth2 = xo6.a0 ? (getMeasuredWidth() - z4cVar.j()) - cn.M(71.0f) : cn.M(71.0f);
        z4cVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (udVar != null) {
            int j = (int) (z4cVar.j() + measuredWidth2 + cn.M(6.0f));
            udVar.setBounds(j, 0, j, getHeight());
            udVar.draw(canvas);
        }
        h8c h8cVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = xo6.a0 ? cn.M(58.0f) : getMeasuredWidth() - cn.M(24.0f);
            this.y.setBounds(M3 - cn.M(11.0f), j19.E(11.0f, getMeasuredHeight(), 2), M3, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(cn.O(3.0f), l8c.u0(l8c.X5, h8cVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = xo6.a0 ? cn.M(58.0f) : getMeasuredWidth() - cn.M(24.0f);
            this.y.setBounds(M4 - cn.M(11.0f), j19.E(11.0f, getMeasuredHeight(), 2), M4, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            xk8 xk8Var = this.y;
            float O = cn.O(3.0f);
            int i = l8c.X5;
            xk8Var.f(O, l8c.u0(i, h8cVar));
            this.y.draw(canvas);
            int M5 = M4 - cn.M(18.0f);
            this.x.setBounds(M5 - cn.M(11.0f), j19.E(11.0f, getMeasuredHeight(), 2), M5, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(cn.O(3.0f), l8c.u0(i, h8cVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - cn.M(116.0f)) - Math.min(z4cVar.j() + (udVar == null ? 0 : cn.M(12.0f) + udVar.getIntrinsicWidth()), getMeasuredWidth() - cn.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = cn.P;
            rectF.set(xo6.a0 ? cn.M(15.0f) : yz6.y(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - cn.M(22.0f)) / 2.0f, xo6.a0 ? cn.M(33.0f) + min : getMeasuredWidth() - cn.M(15.0f), (cn.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), this.n);
            z4c z4cVar2 = this.r;
            z4cVar2.p = measuredWidth3;
            z4cVar2.e(canvas, xo6.a0 ? cn.M(24.0f) : yz6.y(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = h8cVar != null ? h8cVar.c("paintDivider") : null;
            if (c == null) {
                c = l8c.h0;
            }
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        xk8 xk8Var;
        int u0;
        ArrayList<Integer> arrayList;
        if (user == null) {
            return;
        }
        String str = user.first_name;
        String trim = str == null ? "" : str.trim();
        int indexOf = trim.indexOf(" ");
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        this.r = new z4c(u24.m(trim, l8c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cn.o());
        xk8 xk8Var2 = this.x;
        if (xk8Var2 != null) {
            xk8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = xk8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            xk8Var = new xk8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = xk8Var;
        } else {
            if (uwc.n(user) >= 0) {
                xk8 c = xk8.c(i, uwc.n(user));
                c.a = cn.M(11.0f);
                c.d();
                xk8Var = c;
            } else {
                xk8Var = null;
            }
            this.x = xk8Var;
        }
        if (xk8Var != null) {
            xk8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        h8c h8cVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = h8cVar != null ? h8cVar.a() : l8c.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(l8c.q1(0.1f, i4));
            xk8 xk8Var3 = new xk8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            xk8Var3.a = cn.M(11.0f);
            xk8Var3.d();
            this.y = xk8Var3;
            xk8Var3.e(this);
            return;
        }
        int f = uwc.f(user);
        if (f < 7) {
            int i5 = l8c.l8[f];
            this.s = i5;
            u0 = l8c.u0(i5, h8cVar);
        } else {
            gq7 gq7Var = pq7.v1(hwc.w0).K3;
            fq7 d = gq7Var != null ? gq7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                u0 = d.f();
            } else {
                int i6 = l8c.l8[0];
                this.s = i6;
                u0 = l8c.u0(i6, h8cVar);
            }
        }
        this.r.m(u0);
        paint.setColor(l8c.q1(0.1f, u0));
        xk8 a2 = xk8.a(i, f);
        a2.a = cn.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // e8c
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? l8c.g6 : l8c.k6;
        h8c h8cVar = this.d;
        int u0 = l8c.u0(i2, h8cVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(l8c.u0(z ? l8c.A6 : l8c.k6, h8cVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = l8c.u0(i, h8cVar);
        this.r.m(u02);
        paint.setColor(l8c.q1(0.1f, u02));
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fj8 extends View implements w6c {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final z6c d;
    public final Drawable e;
    public final t3c f;
    public final ud h;
    public final Paint n;
    public t3c r;
    public int s;
    public boolean w;
    public wj8 x;
    public wj8 y;

    public fj8(int i, long j, z6c z6cVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        cq7 w1 = cq7.w1(i);
        ht htVar = w1.r4;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !fh2.V(O0);
        this.c = z2;
        this.d = z6cVar;
        Drawable e = y50.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        f8c.x(this, e, d7c.k6, z6cVar, PorterDuff.Mode.SRC_IN);
        String M0 = uo6.M0(z ? z2 ? 2131752489 : 2131752494 : 2131752473, null);
        if (z && !z2 && cq7.w1(i).d4.getInt("boostingappearance", 0) < 3) {
            tp7 tp7Var = w1.K3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (tp7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, tp7Var.e(false));
                int max = Math.max(0, w1.K3.e(false));
                int min2 = Math.min(min, w1.K3.f());
                int max2 = Math.max(max, w1.K3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            ax2 ax2Var = htVar.k2;
            ax2 ax2Var2 = htVar.v2;
            ax2 ax2Var3 = htVar.u2;
            ax2 ax2Var4 = htVar.m2;
            ax2 ax2Var5 = htVar.l2;
            int min3 = Math.min(i3, ax2Var.f());
            int min4 = Math.min(i2, htVar.k2.f());
            tp7 tp7Var2 = w1.L3;
            if (tp7Var2 != null) {
                int min5 = Math.min(min3, tp7Var2.e(false));
                int max3 = Math.max(min4, w1.L3.e(false));
                min3 = Math.min(min5, w1.L3.f());
                min4 = Math.max(max3, w1.L3.f());
            }
            int min6 = Math.min(min3, ax2Var5.f());
            int max4 = Math.max(min4, ax2Var5.f());
            int min7 = Math.min(min6, ax2Var4.f());
            int max5 = Math.max(max4, ax2Var4.f());
            int min8 = Math.min(min7, ax2Var3.f());
            int max6 = Math.max(max5, ax2Var3.f());
            int min9 = Math.min(min8, ax2Var2.f());
            int max7 = Math.max(max6, ax2Var2.f());
            int i4 = O0 != null ? O0.level : 0;
            if (i4 < max7) {
                this.h = new ud(Math.max(i4, min9), z6cVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new t3c(M0, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = cn.M(64.0f) / 2;
        if (uo6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        wx3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - cn.M(171.0f);
        ud udVar = this.h;
        int M2 = udVar != null ? cn.M(8.0f) + udVar.getIntrinsicWidth() : 0;
        t3c t3cVar = this.f;
        t3cVar.p = measuredWidth - M2;
        float measuredWidth2 = uo6.a0 ? (getMeasuredWidth() - t3cVar.j()) - cn.M(71.0f) : cn.M(71.0f);
        t3cVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (udVar != null) {
            int j = (int) (t3cVar.j() + measuredWidth2 + cn.M(6.0f));
            udVar.setBounds(j, 0, j, getHeight());
            udVar.draw(canvas);
        }
        z6c z6cVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = uo6.a0 ? cn.M(58.0f) : getMeasuredWidth() - cn.M(24.0f);
            this.y.setBounds(M3 - cn.M(11.0f), k09.E(11.0f, getMeasuredHeight(), 2), M3, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(cn.O(3.0f), d7c.u0(d7c.X5, z6cVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = uo6.a0 ? cn.M(58.0f) : getMeasuredWidth() - cn.M(24.0f);
            this.y.setBounds(M4 - cn.M(11.0f), k09.E(11.0f, getMeasuredHeight(), 2), M4, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            wj8 wj8Var = this.y;
            float O = cn.O(3.0f);
            int i = d7c.X5;
            wj8Var.f(O, d7c.u0(i, z6cVar));
            this.y.draw(canvas);
            int M5 = M4 - cn.M(18.0f);
            this.x.setBounds(M5 - cn.M(11.0f), k09.E(11.0f, getMeasuredHeight(), 2), M5, (cn.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(cn.O(3.0f), d7c.u0(i, z6cVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - cn.M(116.0f)) - Math.min(t3cVar.j() + (udVar == null ? 0 : cn.M(12.0f) + udVar.getIntrinsicWidth()), getMeasuredWidth() - cn.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = cn.P;
            rectF.set(uo6.a0 ? cn.M(15.0f) : jz6.z(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - cn.M(22.0f)) / 2.0f, uo6.a0 ? cn.M(33.0f) + min : getMeasuredWidth() - cn.M(15.0f), (cn.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), this.n);
            t3c t3cVar2 = this.r;
            t3cVar2.p = measuredWidth3;
            t3cVar2.e(canvas, uo6.a0 ? cn.M(24.0f) : jz6.z(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = z6cVar != null ? z6cVar.c("paintDivider") : null;
            if (c == null) {
                c = d7c.h0;
            }
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        wj8 wj8Var;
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
        this.r = new t3c(s24.m(trim, d7c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cn.o());
        wj8 wj8Var2 = this.x;
        if (wj8Var2 != null) {
            wj8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = wj8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            wj8Var = new wj8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = wj8Var;
        } else {
            if (lvc.n(user) >= 0) {
                wj8 c = wj8.c(i, lvc.n(user));
                c.a = cn.M(11.0f);
                c.d();
                wj8Var = c;
            } else {
                wj8Var = null;
            }
            this.x = wj8Var;
        }
        if (wj8Var != null) {
            wj8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        z6c z6cVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(d7c.q1(0.1f, i4));
            wj8 wj8Var3 = new wj8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            wj8Var3.a = cn.M(11.0f);
            wj8Var3.d();
            this.y = wj8Var3;
            wj8Var3.e(this);
            return;
        }
        int f = lvc.f(user);
        if (f < 7) {
            int i5 = d7c.l8[f];
            this.s = i5;
            u0 = d7c.u0(i5, z6cVar);
        } else {
            tp7 tp7Var = cq7.w1(yuc.w0).K3;
            sp7 d = tp7Var != null ? tp7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                u0 = d.f();
            } else {
                int i6 = d7c.l8[0];
                this.s = i6;
                u0 = d7c.u0(i6, z6cVar);
            }
        }
        this.r.m(u0);
        paint.setColor(d7c.q1(0.1f, u0));
        wj8 a2 = wj8.a(i, f);
        a2.a = cn.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // w6c
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? d7c.g6 : d7c.k6;
        z6c z6cVar = this.d;
        int u0 = d7c.u0(i2, z6cVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(d7c.u0(z ? d7c.A6 : d7c.k6, z6cVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = d7c.u0(i, z6cVar);
        this.r.m(u02);
        paint.setColor(d7c.q1(0.1f, u02));
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

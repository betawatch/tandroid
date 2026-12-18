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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ui8 extends View implements c6c {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final f6c d;
    public final Drawable e;
    public final y2c f;
    public final sc h;
    public final Paint n;
    public y2c r;
    public int s;
    public boolean w;
    public kj8 x;
    public kj8 y;

    public ui8(int i, long j, f6c f6cVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        ep7 s1 = ep7.s1(i);
        hs hsVar = s1.q4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !dg2.V(M0);
        this.c = z2;
        this.d = f6cVar;
        Drawable e = y40.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        m7c.x(this, e, j6c.k6, f6cVar, PorterDuff.Mode.SRC_IN);
        String M02 = on6.M0(z ? z2 ? 2131752521 : 2131752526 : 2131752505, null);
        if (z && !z2 && ep7.s1(i).d4.getInt("boostingappearance", 0) < 3) {
            vo7 vo7Var = s1.K3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (vo7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, vo7Var.e(false));
                int max = Math.max(0, s1.K3.e(false));
                int min2 = Math.min(min, s1.K3.f());
                int max2 = Math.max(max, s1.K3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            zv2 zv2Var = hsVar.f2;
            zv2 zv2Var2 = hsVar.q2;
            zv2 zv2Var3 = hsVar.p2;
            zv2 zv2Var4 = hsVar.h2;
            zv2 zv2Var5 = hsVar.g2;
            int min3 = Math.min(i3, zv2Var.f());
            int min4 = Math.min(i2, hsVar.f2.f());
            vo7 vo7Var2 = s1.L3;
            if (vo7Var2 != null) {
                int min5 = Math.min(min3, vo7Var2.e(false));
                int max3 = Math.max(min4, s1.L3.e(false));
                min3 = Math.min(min5, s1.L3.f());
                min4 = Math.max(max3, s1.L3.f());
            }
            int min6 = Math.min(min3, zv2Var5.f());
            int max4 = Math.max(min4, zv2Var5.f());
            int min7 = Math.min(min6, zv2Var4.f());
            int max5 = Math.max(max4, zv2Var4.f());
            int min8 = Math.min(min7, zv2Var3.f());
            int max6 = Math.max(max5, zv2Var3.f());
            int min9 = Math.min(min8, zv2Var2.f());
            int max7 = Math.max(max6, zv2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new sc(Math.max(i4, min9), f6cVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new y2c(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = cm.M(64.0f) / 2;
        if (on6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        rw3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - cm.M(171.0f);
        sc scVar = this.h;
        int M2 = scVar != null ? cm.M(8.0f) + scVar.getIntrinsicWidth() : 0;
        y2c y2cVar = this.f;
        y2cVar.p = measuredWidth - M2;
        float measuredWidth2 = on6.a0 ? (getMeasuredWidth() - y2cVar.j()) - cm.M(71.0f) : cm.M(71.0f);
        y2cVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (scVar != null) {
            int j = (int) (y2cVar.j() + measuredWidth2 + cm.M(6.0f));
            scVar.setBounds(j, 0, j, getHeight());
            scVar.draw(canvas);
        }
        f6c f6cVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = on6.a0 ? cm.M(58.0f) : getMeasuredWidth() - cm.M(24.0f);
            this.y.setBounds(M3 - cm.M(11.0f), wz8.E(11.0f, getMeasuredHeight(), 2), M3, (cm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(cm.O(3.0f), j6c.u0(j6c.X5, f6cVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = on6.a0 ? cm.M(58.0f) : getMeasuredWidth() - cm.M(24.0f);
            this.y.setBounds(M4 - cm.M(11.0f), wz8.E(11.0f, getMeasuredHeight(), 2), M4, (cm.M(11.0f) + getMeasuredHeight()) / 2);
            kj8 kj8Var = this.y;
            float O = cm.O(3.0f);
            int i = j6c.X5;
            kj8Var.f(O, j6c.u0(i, f6cVar));
            this.y.draw(canvas);
            int M5 = M4 - cm.M(18.0f);
            this.x.setBounds(M5 - cm.M(11.0f), wz8.E(11.0f, getMeasuredHeight(), 2), M5, (cm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(cm.O(3.0f), j6c.u0(i, f6cVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - cm.M(116.0f)) - Math.min(y2cVar.j() + (scVar == null ? 0 : cm.M(12.0f) + scVar.getIntrinsicWidth()), getMeasuredWidth() - cm.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = cm.P;
            rectF.set(on6.a0 ? cm.M(15.0f) : ny6.y(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - cm.M(22.0f)) / 2.0f, on6.a0 ? cm.M(33.0f) + min : getMeasuredWidth() - cm.M(15.0f), (cm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), this.n);
            y2c y2cVar2 = this.r;
            y2cVar2.p = measuredWidth3;
            y2cVar2.e(canvas, on6.a0 ? cm.M(24.0f) : ny6.y(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = f6cVar != null ? f6cVar.c("paintDivider") : null;
            if (c == null) {
                c = j6c.h0;
            }
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        kj8 kj8Var;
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
        this.r = new y2c(m14.m(trim, j6c.i2.getFontMetricsInt(), false, null, 0), 13.0f, cm.o());
        kj8 kj8Var2 = this.x;
        if (kj8Var2 != null) {
            kj8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = kj8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            kj8Var = new kj8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = kj8Var;
        } else {
            if (muc.n(user) >= 0) {
                kj8 c = kj8.c(i, muc.n(user));
                c.a = cm.M(11.0f);
                c.d();
                kj8Var = c;
            } else {
                kj8Var = null;
            }
            this.x = kj8Var;
        }
        if (kj8Var != null) {
            kj8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        f6c f6cVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(j6c.p1(0.1f, i4));
            kj8 kj8Var3 = new kj8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            kj8Var3.a = cm.M(11.0f);
            kj8Var3.d();
            this.y = kj8Var3;
            kj8Var3.e(this);
            return;
        }
        int f = muc.f(user);
        if (f < 7) {
            int i5 = j6c.l8[f];
            this.s = i5;
            u0 = j6c.u0(i5, f6cVar);
        } else {
            vo7 vo7Var = ep7.s1(ztc.w0).K3;
            uo7 d = vo7Var != null ? vo7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                u0 = d.f();
            } else {
                int i6 = j6c.l8[0];
                this.s = i6;
                u0 = j6c.u0(i6, f6cVar);
            }
        }
        this.r.m(u0);
        paint.setColor(j6c.p1(0.1f, u0));
        kj8 a2 = kj8.a(i, f);
        a2.a = cm.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // c6c
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? j6c.g6 : j6c.k6;
        f6c f6cVar = this.d;
        int u0 = j6c.u0(i2, f6cVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(j6c.u0(z ? j6c.A6 : j6c.k6, f6cVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = j6c.u0(i, f6cVar);
        this.r.m(u02);
        paint.setColor(j6c.p1(0.1f, u02));
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

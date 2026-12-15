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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dc8 extends View implements zxb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final cyb d;
    public final Drawable e;
    public final xub f;
    public final sc h;
    public final Paint n;
    public xub r;
    public int s;
    public boolean w;
    public uc8 x;
    public uc8 y;

    public dc8(int i, long j, cyb cybVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        oj7 s1 = oj7.s1(i);
        gs gsVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !bf2.V(M0);
        this.c = z2;
        this.d = cybVar;
        Drawable e = o40.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        izb.x(this, e, gyb.k6, cybVar, PorterDuff.Mode.SRC_IN);
        String M02 = ki6.M0(z ? z2 ? 2131752521 : 2131752526 : 2131752505, null);
        if (z && !z2 && oj7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            ej7 ej7Var = s1.H3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (ej7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, ej7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            su2 su2Var = gsVar.e2;
            su2 su2Var2 = gsVar.p2;
            su2 su2Var3 = gsVar.o2;
            su2 su2Var4 = gsVar.g2;
            su2 su2Var5 = gsVar.f2;
            int min3 = Math.min(i3, su2Var.f());
            int min4 = Math.min(i2, gsVar.e2.f());
            ej7 ej7Var2 = s1.I3;
            if (ej7Var2 != null) {
                int min5 = Math.min(min3, ej7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
            }
            int min6 = Math.min(min3, su2Var5.f());
            int max4 = Math.max(min4, su2Var5.f());
            int min7 = Math.min(min6, su2Var4.f());
            int max5 = Math.max(max4, su2Var4.f());
            int min8 = Math.min(min7, su2Var3.f());
            int max6 = Math.max(max5, su2Var3.f());
            int min9 = Math.min(min8, su2Var2.f());
            int max7 = Math.max(max6, su2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new sc(Math.max(i4, min9), cybVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new xub(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(64.0f) / 2;
        if (ki6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        bu3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - bm.M(171.0f);
        sc scVar = this.h;
        int M2 = scVar != null ? bm.M(8.0f) + scVar.getIntrinsicWidth() : 0;
        xub xubVar = this.f;
        xubVar.p = measuredWidth - M2;
        float measuredWidth2 = ki6.a0 ? (getMeasuredWidth() - xubVar.j()) - bm.M(71.0f) : bm.M(71.0f);
        xubVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (scVar != null) {
            int j = (int) (xubVar.j() + measuredWidth2 + bm.M(6.0f));
            scVar.setBounds(j, 0, j, getHeight());
            scVar.draw(canvas);
        }
        cyb cybVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = ki6.a0 ? bm.M(58.0f) : getMeasuredWidth() - bm.M(24.0f);
            this.y.setBounds(M3 - bm.M(11.0f), ft8.E(11.0f, getMeasuredHeight(), 2), M3, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(bm.O(3.0f), gyb.u0(gyb.X5, cybVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = ki6.a0 ? bm.M(58.0f) : getMeasuredWidth() - bm.M(24.0f);
            this.y.setBounds(M4 - bm.M(11.0f), ft8.E(11.0f, getMeasuredHeight(), 2), M4, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            uc8 uc8Var = this.y;
            float O = bm.O(3.0f);
            int i = gyb.X5;
            uc8Var.f(O, gyb.u0(i, cybVar));
            this.y.draw(canvas);
            int M5 = M4 - bm.M(18.0f);
            this.x.setBounds(M5 - bm.M(11.0f), ft8.E(11.0f, getMeasuredHeight(), 2), M5, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(bm.O(3.0f), gyb.u0(i, cybVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - bm.M(116.0f)) - Math.min(xubVar.j() + (scVar == null ? 0 : bm.M(12.0f) + scVar.getIntrinsicWidth()), getMeasuredWidth() - bm.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = bm.P;
            rectF.set(ki6.a0 ? bm.M(15.0f) : g37.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - bm.M(22.0f)) / 2.0f, ki6.a0 ? bm.M(33.0f) + min : getMeasuredWidth() - bm.M(15.0f), (bm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.n);
            xub xubVar2 = this.r;
            xubVar2.p = measuredWidth3;
            xubVar2.e(canvas, ki6.a0 ? bm.M(24.0f) : g37.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = cybVar != null ? cybVar.c("paintDivider") : null;
            if (c == null) {
                c = gyb.h0;
            }
            canvas.drawLine(ki6.a0 ? 0.0f : bm.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        uc8 uc8Var;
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
        this.r = new xub(ry3.m(trim, gyb.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
        uc8 uc8Var2 = this.x;
        if (uc8Var2 != null) {
            uc8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = uc8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            uc8Var = new uc8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = uc8Var;
        } else {
            if (wlc.n(user) >= 0) {
                uc8 c = uc8.c(i, wlc.n(user));
                c.a = bm.M(11.0f);
                c.d();
                uc8Var = c;
            } else {
                uc8Var = null;
            }
            this.x = uc8Var;
        }
        if (uc8Var != null) {
            uc8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        cyb cybVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = cybVar != null ? cybVar.a() : gyb.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(gyb.p1(0.1f, i4));
            uc8 uc8Var3 = new uc8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            uc8Var3.a = bm.M(11.0f);
            uc8Var3.d();
            this.y = uc8Var3;
            uc8Var3.e(this);
            return;
        }
        int f = wlc.f(user);
        if (f < 7) {
            int i5 = gyb.l8[f];
            this.s = i5;
            u0 = gyb.u0(i5, cybVar);
        } else {
            ej7 ej7Var = oj7.s1(ilc.t0).H3;
            dj7 d = ej7Var != null ? ej7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                u0 = d.f();
            } else {
                int i6 = gyb.l8[0];
                this.s = i6;
                u0 = gyb.u0(i6, cybVar);
            }
        }
        this.r.m(u0);
        paint.setColor(gyb.p1(0.1f, u0));
        uc8 a2 = uc8.a(i, f);
        a2.a = bm.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // zxb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? gyb.g6 : gyb.k6;
        cyb cybVar = this.d;
        int u0 = gyb.u0(i2, cybVar);
        if (!this.E || this.F != u0) {
            this.E = true;
            this.F = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(gyb.u0(z ? gyb.A6 : gyb.k6, cybVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = gyb.u0(i, cybVar);
        this.r.m(u02);
        paint.setColor(gyb.p1(0.1f, u02));
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sd8 extends View implements h0c {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final k0c d;
    public final Drawable e;
    public final dxb f;
    public final sc h;
    public final Paint n;
    public dxb r;
    public int s;
    public boolean w;
    public ie8 x;
    public ie8 y;

    public sd8(int i, long j, k0c k0cVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        pk7 u1 = pk7.u1(i);
        gs gsVar = u1.n4;
        TLRPC.Chat M0 = u1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !bf2.V(M0);
        this.c = z2;
        this.d = k0cVar;
        Drawable e = o40.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        r1c.x(this, e, p0c.k6, k0cVar, PorterDuff.Mode.SRC_IN);
        String M02 = wi6.M0(z ? z2 ? 2131752521 : 2131752526 : 2131752505, null);
        if (z && !z2 && pk7.u1(i).a4.getInt("boostingappearance", 0) < 3) {
            gk7 gk7Var = u1.H3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (gk7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, gk7Var.e(false));
                int max = Math.max(0, u1.H3.e(false));
                int min2 = Math.min(min, u1.H3.f());
                int max2 = Math.max(max, u1.H3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            qu2 qu2Var = gsVar.k2;
            qu2 qu2Var2 = gsVar.v2;
            qu2 qu2Var3 = gsVar.u2;
            qu2 qu2Var4 = gsVar.m2;
            qu2 qu2Var5 = gsVar.l2;
            int min3 = Math.min(i3, qu2Var.f());
            int min4 = Math.min(i2, gsVar.k2.f());
            gk7 gk7Var2 = u1.I3;
            if (gk7Var2 != null) {
                int min5 = Math.min(min3, gk7Var2.e(false));
                int max3 = Math.max(min4, u1.I3.e(false));
                min3 = Math.min(min5, u1.I3.f());
                min4 = Math.max(max3, u1.I3.f());
            }
            int min6 = Math.min(min3, qu2Var5.f());
            int max4 = Math.max(min4, qu2Var5.f());
            int min7 = Math.min(min6, qu2Var4.f());
            int max5 = Math.max(max4, qu2Var4.f());
            int min8 = Math.min(min7, qu2Var3.f());
            int max6 = Math.max(max5, qu2Var3.f());
            int min9 = Math.min(min8, qu2Var2.f());
            int max7 = Math.max(max6, qu2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new sc(Math.max(i4, min9), k0cVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new dxb(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(64.0f) / 2;
        if (wi6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        eu3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - bm.M(171.0f);
        sc scVar = this.h;
        int M2 = scVar != null ? bm.M(8.0f) + scVar.getIntrinsicWidth() : 0;
        dxb dxbVar = this.f;
        dxbVar.p = measuredWidth - M2;
        float measuredWidth2 = wi6.a0 ? (getMeasuredWidth() - dxbVar.j()) - bm.M(71.0f) : bm.M(71.0f);
        dxbVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (scVar != null) {
            int j = (int) (dxbVar.j() + measuredWidth2 + bm.M(6.0f));
            scVar.setBounds(j, 0, j, getHeight());
            scVar.draw(canvas);
        }
        k0c k0cVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = wi6.a0 ? bm.M(58.0f) : getMeasuredWidth() - bm.M(24.0f);
            this.y.setBounds(M3 - bm.M(11.0f), vu8.E(11.0f, getMeasuredHeight(), 2), M3, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(bm.O(3.0f), p0c.u0(p0c.X5, k0cVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = wi6.a0 ? bm.M(58.0f) : getMeasuredWidth() - bm.M(24.0f);
            this.y.setBounds(M4 - bm.M(11.0f), vu8.E(11.0f, getMeasuredHeight(), 2), M4, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            ie8 ie8Var = this.y;
            float O = bm.O(3.0f);
            int i = p0c.X5;
            ie8Var.f(O, p0c.u0(i, k0cVar));
            this.y.draw(canvas);
            int M5 = M4 - bm.M(18.0f);
            this.x.setBounds(M5 - bm.M(11.0f), vu8.E(11.0f, getMeasuredHeight(), 2), M5, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(bm.O(3.0f), p0c.u0(i, k0cVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - bm.M(116.0f)) - Math.min(dxbVar.j() + (scVar == null ? 0 : bm.M(12.0f) + scVar.getIntrinsicWidth()), getMeasuredWidth() - bm.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = bm.P;
            rectF.set(wi6.a0 ? bm.M(15.0f) : j47.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - bm.M(22.0f)) / 2.0f, wi6.a0 ? bm.M(33.0f) + min : getMeasuredWidth() - bm.M(15.0f), (bm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.n);
            dxb dxbVar2 = this.r;
            dxbVar2.p = measuredWidth3;
            dxbVar2.e(canvas, wi6.a0 ? bm.M(24.0f) : j47.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = k0cVar != null ? k0cVar.c("paintDivider") : null;
            if (c == null) {
                c = p0c.h0;
            }
            canvas.drawLine(wi6.a0 ? 0.0f : bm.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        ie8 ie8Var;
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
        this.r = new dxb(sy3.m(trim, p0c.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
        ie8 ie8Var2 = this.x;
        if (ie8Var2 != null) {
            ie8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = ie8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            ie8Var = new ie8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = ie8Var;
        } else {
            if (moc.n(user) >= 0) {
                ie8 c = ie8.c(i, moc.n(user));
                c.a = bm.M(11.0f);
                c.d();
                ie8Var = c;
            } else {
                ie8Var = null;
            }
            this.x = ie8Var;
        }
        if (ie8Var != null) {
            ie8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        k0c k0cVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(p0c.p1(0.1f, i4));
            ie8 ie8Var3 = new ie8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            ie8Var3.a = bm.M(11.0f);
            ie8Var3.d();
            this.y = ie8Var3;
            ie8Var3.e(this);
            return;
        }
        int f = moc.f(user);
        if (f < 7) {
            int i5 = p0c.l8[f];
            this.s = i5;
            u0 = p0c.u0(i5, k0cVar);
        } else {
            gk7 gk7Var = pk7.u1(znc.t0).H3;
            fk7 d = gk7Var != null ? gk7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                u0 = d.f();
            } else {
                int i6 = p0c.l8[0];
                this.s = i6;
                u0 = p0c.u0(i6, k0cVar);
            }
        }
        this.r.m(u0);
        paint.setColor(p0c.p1(0.1f, u0));
        ie8 a2 = ie8.a(i, f);
        a2.a = bm.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // h0c
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? p0c.g6 : p0c.k6;
        k0c k0cVar = this.d;
        int u0 = p0c.u0(i2, k0cVar);
        if (!this.E || this.F != u0) {
            this.E = true;
            this.F = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(p0c.u0(z ? p0c.A6 : p0c.k6, k0cVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = p0c.u0(i, k0cVar);
        this.r.m(u02);
        paint.setColor(p0c.p1(0.1f, u02));
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}

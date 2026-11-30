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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q68 extends View implements qrb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final trb d;
    public final Drawable e;
    public final mob f;
    public final hc h;
    public final Paint n;
    public mob r;
    public int s;
    public boolean w;
    public h78 x;
    public h78 y;

    public q68(int i, long j, trb trbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        ef7 s1 = ef7.s1(i);
        gr grVar = s1.l4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !gd2.V(M0);
        this.c = z2;
        this.d = trbVar;
        Drawable e = b00.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        vsb.x(this, e, xrb.q6, trbVar, PorterDuff.Mode.SRC_IN);
        String M02 = xd6.M0(z ? z2 ? 2131752519 : 2131752524 : 2131752503, null);
        if (z && !z2 && ef7.s1(i).Y3.getInt("boostingappearance", 0) < 3) {
            ve7 ve7Var = s1.F3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (ve7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, ve7Var.e(false));
                int max = Math.max(0, s1.F3.e(false));
                int min2 = Math.min(min, s1.F3.f());
                int max2 = Math.max(max, s1.F3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            ns2 ns2Var = grVar.e2;
            ns2 ns2Var2 = grVar.p2;
            ns2 ns2Var3 = grVar.o2;
            ns2 ns2Var4 = grVar.g2;
            ns2 ns2Var5 = grVar.f2;
            int min3 = Math.min(i3, ns2Var.f());
            int min4 = Math.min(i2, grVar.e2.f());
            ve7 ve7Var2 = s1.G3;
            if (ve7Var2 != null) {
                int min5 = Math.min(min3, ve7Var2.e(false));
                int max3 = Math.max(min4, s1.G3.e(false));
                min3 = Math.min(min5, s1.G3.f());
                min4 = Math.max(max3, s1.G3.f());
            }
            int min6 = Math.min(min3, ns2Var5.f());
            int max4 = Math.max(min4, ns2Var5.f());
            int min7 = Math.min(min6, ns2Var4.f());
            int max5 = Math.max(max4, ns2Var4.f());
            int min8 = Math.min(min7, ns2Var3.f());
            int max6 = Math.max(max5, ns2Var3.f());
            int min9 = Math.min(min8, ns2Var2.f());
            int max7 = Math.max(max6, ns2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new hc(Math.max(i4, min9), trbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new mob(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = hl.M(64.0f) / 2;
        if (xd6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        or3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - hl.M(171.0f);
        hc hcVar = this.h;
        int M2 = hcVar != null ? hl.M(8.0f) + hcVar.getIntrinsicWidth() : 0;
        mob mobVar = this.f;
        mobVar.p = measuredWidth - M2;
        float measuredWidth2 = xd6.a0 ? (getMeasuredWidth() - mobVar.j()) - hl.M(71.0f) : hl.M(71.0f);
        mobVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (hcVar != null) {
            int j = (int) (mobVar.j() + measuredWidth2 + hl.M(6.0f));
            hcVar.setBounds(j, 0, j, getHeight());
            hcVar.draw(canvas);
        }
        trb trbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = xd6.a0 ? hl.M(58.0f) : getMeasuredWidth() - hl.M(24.0f);
            this.y.setBounds(M3 - hl.M(11.0f), tn8.D(11.0f, getMeasuredHeight(), 2), M3, (hl.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(hl.O(3.0f), xrb.v0(xrb.d6, trbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = xd6.a0 ? hl.M(58.0f) : getMeasuredWidth() - hl.M(24.0f);
            this.y.setBounds(M4 - hl.M(11.0f), tn8.D(11.0f, getMeasuredHeight(), 2), M4, (hl.M(11.0f) + getMeasuredHeight()) / 2);
            h78 h78Var = this.y;
            float O = hl.O(3.0f);
            int i = xrb.d6;
            h78Var.f(O, xrb.v0(i, trbVar));
            this.y.draw(canvas);
            int M5 = M4 - hl.M(18.0f);
            this.x.setBounds(M5 - hl.M(11.0f), tn8.D(11.0f, getMeasuredHeight(), 2), M5, (hl.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(hl.O(3.0f), xrb.v0(i, trbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - hl.M(116.0f)) - Math.min(mobVar.j() + (hcVar == null ? 0 : hl.M(12.0f) + hcVar.getIntrinsicWidth()), getMeasuredWidth() - hl.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = hl.P;
            rectF.set(xd6.a0 ? hl.M(15.0f) : uv6.y(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - hl.M(22.0f)) / 2.0f, xd6.a0 ? hl.M(33.0f) + min : getMeasuredWidth() - hl.M(15.0f), (hl.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), this.n);
            mob mobVar2 = this.r;
            mobVar2.p = measuredWidth3;
            mobVar2.e(canvas, xd6.a0 ? hl.M(24.0f) : uv6.y(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint d = trbVar != null ? trbVar.d("paintDivider") : null;
            if (d == null) {
                d = xrb.j0;
            }
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(71.0f) : 0), getMeasuredHeight() - 1, d);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        h78 h78Var;
        int v0;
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
        this.r = new mob(bw3.m(trim, xrb.o2.getFontMetricsInt(), false, null, 0), 13.0f, hl.o());
        h78 h78Var2 = this.x;
        if (h78Var2 != null) {
            h78Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = h78.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            h78Var = new h78(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = h78Var;
        } else {
            if (jfc.n(user) >= 0) {
                h78 c = h78.c(i, jfc.n(user));
                c.a = hl.M(11.0f);
                c.d();
                h78Var = c;
            } else {
                h78Var = null;
            }
            this.x = h78Var;
        }
        if (h78Var != null) {
            h78Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        trb trbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = trbVar != null ? trbVar.a() : xrb.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(xrb.p1(0.1f, i4));
            h78 h78Var3 = new h78(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            h78Var3.a = hl.M(11.0f);
            h78Var3.d();
            this.y = h78Var3;
            h78Var3.e(this);
            return;
        }
        int f = jfc.f(user);
        if (f < 7) {
            int i5 = xrb.r8[f];
            this.s = i5;
            v0 = xrb.v0(i5, trbVar);
        } else {
            ve7 ve7Var = ef7.s1(wec.t0).F3;
            ue7 d = ve7Var != null ? ve7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                v0 = d.f();
            } else {
                int i6 = xrb.r8[0];
                this.s = i6;
                v0 = xrb.v0(i6, trbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(xrb.p1(0.1f, v0));
        h78 a2 = h78.a(i, f);
        a2.a = hl.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // qrb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? xrb.m6 : xrb.q6;
        trb trbVar = this.d;
        int v0 = xrb.v0(i2, trbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(xrb.v0(z ? xrb.G6 : xrb.q6, trbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int v02 = xrb.v0(i, trbVar);
        this.r.m(v02);
        paint.setColor(xrb.p1(0.1f, v02));
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}

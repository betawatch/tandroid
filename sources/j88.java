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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j88 extends View implements otb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final rtb d;
    public final Drawable e;
    public final mqb f;
    public final oc h;
    public final Paint n;
    public mqb r;
    public int s;
    public boolean w;
    public a98 x;
    public a98 y;

    public j88(int i, long j, rtb rtbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        yg7 s1 = yg7.s1(i);
        sr srVar = s1.l4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !ne2.V(M0);
        this.c = z2;
        this.d = rtbVar;
        Drawable e = z00.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        uub.x(this, e, wtb.q6, rtbVar, PorterDuff.Mode.SRC_IN);
        String M02 = of6.M0(z ? z2 ? 2131752519 : 2131752524 : 2131752503, null);
        if (z && !z2 && yg7.s1(i).Y3.getInt("boostingappearance", 0) < 3) {
            pg7 pg7Var = s1.F3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (pg7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, pg7Var.e(false));
                int max = Math.max(0, s1.F3.e(false));
                int min2 = Math.min(min, s1.F3.f());
                int max2 = Math.max(max, s1.F3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            yt2 yt2Var = srVar.f2;
            yt2 yt2Var2 = srVar.q2;
            yt2 yt2Var3 = srVar.p2;
            yt2 yt2Var4 = srVar.h2;
            yt2 yt2Var5 = srVar.g2;
            int min3 = Math.min(i3, yt2Var.f());
            int min4 = Math.min(i2, srVar.f2.f());
            pg7 pg7Var2 = s1.G3;
            if (pg7Var2 != null) {
                int min5 = Math.min(min3, pg7Var2.e(false));
                int max3 = Math.max(min4, s1.G3.e(false));
                min3 = Math.min(min5, s1.G3.f());
                min4 = Math.max(max3, s1.G3.f());
            }
            int min6 = Math.min(min3, yt2Var5.f());
            int max4 = Math.max(min4, yt2Var5.f());
            int min7 = Math.min(min6, yt2Var4.f());
            int max5 = Math.max(max4, yt2Var4.f());
            int min8 = Math.min(min7, yt2Var3.f());
            int max6 = Math.max(max5, yt2Var3.f());
            int min9 = Math.min(min8, yt2Var2.f());
            int max7 = Math.max(max6, yt2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new oc(Math.max(i4, min9), rtbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new mqb(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = ol.M(64.0f) / 2;
        if (of6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        ct3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - ol.M(171.0f);
        oc ocVar = this.h;
        int M2 = ocVar != null ? ol.M(8.0f) + ocVar.getIntrinsicWidth() : 0;
        mqb mqbVar = this.f;
        mqbVar.p = measuredWidth - M2;
        float measuredWidth2 = of6.a0 ? (getMeasuredWidth() - mqbVar.j()) - ol.M(71.0f) : ol.M(71.0f);
        mqbVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (ocVar != null) {
            int j = (int) (mqbVar.j() + measuredWidth2 + ol.M(6.0f));
            ocVar.setBounds(j, 0, j, getHeight());
            ocVar.draw(canvas);
        }
        rtb rtbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = of6.a0 ? ol.M(58.0f) : getMeasuredWidth() - ol.M(24.0f);
            this.y.setBounds(M3 - ol.M(11.0f), np8.D(11.0f, getMeasuredHeight(), 2), M3, (ol.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(ol.O(3.0f), wtb.v0(wtb.d6, rtbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = of6.a0 ? ol.M(58.0f) : getMeasuredWidth() - ol.M(24.0f);
            this.y.setBounds(M4 - ol.M(11.0f), np8.D(11.0f, getMeasuredHeight(), 2), M4, (ol.M(11.0f) + getMeasuredHeight()) / 2);
            a98 a98Var = this.y;
            float O = ol.O(3.0f);
            int i = wtb.d6;
            a98Var.f(O, wtb.v0(i, rtbVar));
            this.y.draw(canvas);
            int M5 = M4 - ol.M(18.0f);
            this.x.setBounds(M5 - ol.M(11.0f), np8.D(11.0f, getMeasuredHeight(), 2), M5, (ol.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(ol.O(3.0f), wtb.v0(i, rtbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - ol.M(116.0f)) - Math.min(mqbVar.j() + (ocVar == null ? 0 : ol.M(12.0f) + ocVar.getIntrinsicWidth()), getMeasuredWidth() - ol.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = ol.P;
            rectF.set(of6.a0 ? ol.M(15.0f) : my6.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - ol.M(22.0f)) / 2.0f, of6.a0 ? ol.M(33.0f) + min : getMeasuredWidth() - ol.M(15.0f), (ol.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), this.n);
            mqb mqbVar2 = this.r;
            mqbVar2.p = measuredWidth3;
            mqbVar2.e(canvas, of6.a0 ? ol.M(24.0f) : my6.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint e = rtbVar != null ? rtbVar.e("paintDivider") : null;
            if (e == null) {
                e = wtb.j0;
            }
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(71.0f) : 0), getMeasuredHeight() - 1, e);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        a98 a98Var;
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
        this.r = new mqb(sx3.m(trim, wtb.o2.getFontMetricsInt(), false, null, 0), 13.0f, ol.o());
        a98 a98Var2 = this.x;
        if (a98Var2 != null) {
            a98Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = a98.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            a98Var = new a98(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = a98Var;
        } else {
            if (lhc.n(user) >= 0) {
                a98 c = a98.c(i, lhc.n(user));
                c.a = ol.M(11.0f);
                c.d();
                a98Var = c;
            } else {
                a98Var = null;
            }
            this.x = a98Var;
        }
        if (a98Var != null) {
            a98Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        rtb rtbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
            int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(wtb.p1(0.1f, i4));
            a98 a98Var3 = new a98(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            a98Var3.a = ol.M(11.0f);
            a98Var3.d();
            this.y = a98Var3;
            a98Var3.e(this);
            return;
        }
        int f = lhc.f(user);
        if (f < 7) {
            int i5 = wtb.r8[f];
            this.s = i5;
            v0 = wtb.v0(i5, rtbVar);
        } else {
            pg7 pg7Var = yg7.s1(xgc.t0).F3;
            og7 d = pg7Var != null ? pg7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                v0 = d.f();
            } else {
                int i6 = wtb.r8[0];
                this.s = i6;
                v0 = wtb.v0(i6, rtbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(wtb.p1(0.1f, v0));
        a98 a = a98.a(i, f);
        a.a = ol.M(11.0f);
        a.d();
        this.y = a;
    }

    @Override // otb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? wtb.m6 : wtb.q6;
        rtb rtbVar = this.d;
        int v0 = wtb.v0(i2, rtbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(wtb.v0(z ? wtb.G6 : wtb.q6, rtbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int v02 = wtb.v0(i, rtbVar);
        this.r.m(v02);
        paint.setColor(wtb.p1(0.1f, v02));
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eb8 extends View implements fwb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final iwb d;
    public final Drawable e;
    public final dtb f;
    public final sc h;
    public final Paint n;
    public dtb r;
    public int s;
    public boolean w;
    public vb8 x;
    public vb8 y;

    public eb8(int i, long j, iwb iwbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        xi7 s1 = xi7.s1(i);
        fs fsVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !we2.V(M0);
        this.c = z2;
        this.d = iwbVar;
        Drawable e = k10.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        lxb.x(this, e, nwb.q6, iwbVar, PorterDuff.Mode.SRC_IN);
        String M02 = kh6.M0(z ? z2 ? 2131752520 : 2131752525 : 2131752504, null);
        if (z && !z2 && xi7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            oi7 oi7Var = s1.H3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (oi7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, oi7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            hu2 hu2Var = fsVar.g2;
            hu2 hu2Var2 = fsVar.r2;
            hu2 hu2Var3 = fsVar.q2;
            hu2 hu2Var4 = fsVar.i2;
            hu2 hu2Var5 = fsVar.h2;
            int min3 = Math.min(i3, hu2Var.f());
            int min4 = Math.min(i2, fsVar.g2.f());
            oi7 oi7Var2 = s1.I3;
            if (oi7Var2 != null) {
                int min5 = Math.min(min3, oi7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
            }
            int min6 = Math.min(min3, hu2Var5.f());
            int max4 = Math.max(min4, hu2Var5.f());
            int min7 = Math.min(min6, hu2Var4.f());
            int max5 = Math.max(max4, hu2Var4.f());
            int min8 = Math.min(min7, hu2Var3.f());
            int max6 = Math.max(max5, hu2Var3.f());
            int min9 = Math.min(min8, hu2Var2.f());
            int max7 = Math.max(max6, hu2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new sc(Math.max(i4, min9), iwbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new dtb(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(64.0f) / 2;
        if (kh6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        mt3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - bm.M(171.0f);
        sc scVar = this.h;
        int M2 = scVar != null ? bm.M(8.0f) + scVar.getIntrinsicWidth() : 0;
        dtb dtbVar = this.f;
        dtbVar.p = measuredWidth - M2;
        float measuredWidth2 = kh6.a0 ? (getMeasuredWidth() - dtbVar.j()) - bm.M(71.0f) : bm.M(71.0f);
        dtbVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (scVar != null) {
            int j = (int) (dtbVar.j() + measuredWidth2 + bm.M(6.0f));
            scVar.setBounds(j, 0, j, getHeight());
            scVar.draw(canvas);
        }
        iwb iwbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = kh6.a0 ? bm.M(58.0f) : getMeasuredWidth() - bm.M(24.0f);
            this.y.setBounds(M3 - bm.M(11.0f), js8.E(11.0f, getMeasuredHeight(), 2), M3, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(bm.O(3.0f), nwb.w0(nwb.d6, iwbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = kh6.a0 ? bm.M(58.0f) : getMeasuredWidth() - bm.M(24.0f);
            this.y.setBounds(M4 - bm.M(11.0f), js8.E(11.0f, getMeasuredHeight(), 2), M4, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            vb8 vb8Var = this.y;
            float O = bm.O(3.0f);
            int i = nwb.d6;
            vb8Var.f(O, nwb.w0(i, iwbVar));
            this.y.draw(canvas);
            int M5 = M4 - bm.M(18.0f);
            this.x.setBounds(M5 - bm.M(11.0f), js8.E(11.0f, getMeasuredHeight(), 2), M5, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(bm.O(3.0f), nwb.w0(i, iwbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - bm.M(116.0f)) - Math.min(dtbVar.j() + (scVar == null ? 0 : bm.M(12.0f) + scVar.getIntrinsicWidth()), getMeasuredWidth() - bm.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = bm.P;
            rectF.set(kh6.a0 ? bm.M(15.0f) : j07.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - bm.M(22.0f)) / 2.0f, kh6.a0 ? bm.M(33.0f) + min : getMeasuredWidth() - bm.M(15.0f), (bm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.n);
            dtb dtbVar2 = this.r;
            dtbVar2.p = measuredWidth3;
            dtbVar2.e(canvas, kh6.a0 ? bm.M(24.0f) : j07.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint e = iwbVar != null ? iwbVar.e("paintDivider") : null;
            if (e == null) {
                e = nwb.j0;
            }
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(71.0f) : 0), getMeasuredHeight() - 1, e);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        vb8 vb8Var;
        int w0;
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
        this.r = new dtb(dy3.m(trim, nwb.o2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
        vb8 vb8Var2 = this.x;
        if (vb8Var2 != null) {
            vb8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = vb8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            vb8Var = new vb8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = vb8Var;
        } else {
            if (bkc.n(user) >= 0) {
                vb8 c = vb8.c(i, bkc.n(user));
                c.a = bm.M(11.0f);
                c.d();
                vb8Var = c;
            } else {
                vb8Var = null;
            }
            this.x = vb8Var;
        }
        if (vb8Var != null) {
            vb8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        iwb iwbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
            int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(nwb.r1(0.1f, i4));
            vb8 vb8Var3 = new vb8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            vb8Var3.a = bm.M(11.0f);
            vb8Var3.d();
            this.y = vb8Var3;
            vb8Var3.e(this);
            return;
        }
        int f = bkc.f(user);
        if (f < 7) {
            int i5 = nwb.r8[f];
            this.s = i5;
            w0 = nwb.w0(i5, iwbVar);
        } else {
            oi7 oi7Var = xi7.s1(njc.t0).H3;
            ni7 d = oi7Var != null ? oi7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                w0 = d.f();
            } else {
                int i6 = nwb.r8[0];
                this.s = i6;
                w0 = nwb.w0(i6, iwbVar);
            }
        }
        this.r.m(w0);
        paint.setColor(nwb.r1(0.1f, w0));
        vb8 a = vb8.a(i, f);
        a.a = bm.M(11.0f);
        a.d();
        this.y = a;
    }

    @Override // fwb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? nwb.m6 : nwb.q6;
        iwb iwbVar = this.d;
        int w0 = nwb.w0(i2, iwbVar);
        if (!this.E || this.F != w0) {
            this.E = true;
            this.F = w0;
            this.e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(nwb.w0(z ? nwb.G6 : nwb.q6, iwbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int w02 = nwb.w0(i, iwbVar);
        this.r.m(w02);
        paint.setColor(nwb.r1(0.1f, w02));
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aj8 extends View implements ypd {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final bqd d;
    public final Drawable e;
    public final vmd f;
    public final ud h;
    public final Paint n;
    public vmd r;
    public int s;
    public boolean w;
    public rj8 x;
    public rj8 y;

    public aj8(int i, long j, bqd bqdVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        wp7 w1 = wp7.w1(i);
        ft ftVar = w1.r4;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !xg2.V(O0);
        this.c = z2;
        this.d = bqdVar;
        Drawable e = w50.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        hrd.x(this, e, fqd.k6, bqdVar, PorterDuff.Mode.SRC_IN);
        String M0 = oo6.M0(z ? z2 ? 2131752489 : 2131752494 : 2131752473, null);
        if (z && !z2 && wp7.w1(i).d4.getInt("boostingappearance", 0) < 3) {
            np7 np7Var = w1.K3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (np7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, np7Var.e(false));
                int max = Math.max(0, w1.K3.e(false));
                int min2 = Math.min(min, w1.K3.f());
                int max2 = Math.max(max, w1.K3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            tw2 tw2Var = ftVar.l2;
            tw2 tw2Var2 = ftVar.w2;
            tw2 tw2Var3 = ftVar.v2;
            tw2 tw2Var4 = ftVar.n2;
            tw2 tw2Var5 = ftVar.m2;
            int min3 = Math.min(i3, tw2Var.f());
            int min4 = Math.min(i2, ftVar.l2.f());
            np7 np7Var2 = w1.L3;
            if (np7Var2 != null) {
                int min5 = Math.min(min3, np7Var2.e(false));
                int max3 = Math.max(min4, w1.L3.e(false));
                min3 = Math.min(min5, w1.L3.f());
                min4 = Math.max(max3, w1.L3.f());
            }
            int min6 = Math.min(min3, tw2Var5.f());
            int max4 = Math.max(min4, tw2Var5.f());
            int min7 = Math.min(min6, tw2Var4.f());
            int max5 = Math.max(max4, tw2Var4.f());
            int min8 = Math.min(min7, tw2Var3.f());
            int max6 = Math.max(max5, tw2Var3.f());
            int min9 = Math.min(min8, tw2Var2.f());
            int max7 = Math.max(max6, tw2Var2.f());
            int i4 = O0 != null ? O0.level : 0;
            if (i4 < max7) {
                this.h = new ud(Math.max(i4, min9), bqdVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new vmd(M0, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = an.M(64.0f) / 2;
        if (oo6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        rx3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - an.M(171.0f);
        ud udVar = this.h;
        int M2 = udVar != null ? an.M(8.0f) + udVar.getIntrinsicWidth() : 0;
        vmd vmdVar = this.f;
        vmdVar.p = measuredWidth - M2;
        float measuredWidth2 = oo6.a0 ? (getMeasuredWidth() - vmdVar.j()) - an.M(71.0f) : an.M(71.0f);
        vmdVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (udVar != null) {
            int j = (int) (vmdVar.j() + measuredWidth2 + an.M(6.0f));
            udVar.setBounds(j, 0, j, getHeight());
            udVar.draw(canvas);
        }
        bqd bqdVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = oo6.a0 ? an.M(58.0f) : getMeasuredWidth() - an.M(24.0f);
            this.y.setBounds(M3 - an.M(11.0f), g09.E(11.0f, getMeasuredHeight(), 2), M3, (an.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(an.O(3.0f), fqd.u0(fqd.X5, bqdVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = oo6.a0 ? an.M(58.0f) : getMeasuredWidth() - an.M(24.0f);
            this.y.setBounds(M4 - an.M(11.0f), g09.E(11.0f, getMeasuredHeight(), 2), M4, (an.M(11.0f) + getMeasuredHeight()) / 2);
            rj8 rj8Var = this.y;
            float O = an.O(3.0f);
            int i = fqd.X5;
            rj8Var.f(O, fqd.u0(i, bqdVar));
            this.y.draw(canvas);
            int M5 = M4 - an.M(18.0f);
            this.x.setBounds(M5 - an.M(11.0f), g09.E(11.0f, getMeasuredHeight(), 2), M5, (an.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(an.O(3.0f), fqd.u0(i, bqdVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - an.M(116.0f)) - Math.min(vmdVar.j() + (udVar == null ? 0 : an.M(12.0f) + udVar.getIntrinsicWidth()), getMeasuredWidth() - an.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = an.P;
            rectF.set(oo6.a0 ? an.M(15.0f) : cz6.z(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - an.M(22.0f)) / 2.0f, oo6.a0 ? an.M(33.0f) + min : getMeasuredWidth() - an.M(15.0f), (an.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), this.n);
            vmd vmdVar2 = this.r;
            vmdVar2.p = measuredWidth3;
            vmdVar2.e(canvas, oo6.a0 ? an.M(24.0f) : cz6.z(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = bqdVar != null ? bqdVar.c("paintDivider") : null;
            if (c == null) {
                c = fqd.h0;
            }
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        rj8 rj8Var;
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
        this.r = new vmd(o24.m(trim, fqd.i2.getFontMetricsInt(), false, null, 0), 13.0f, an.o());
        rj8 rj8Var2 = this.x;
        if (rj8Var2 != null) {
            rj8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = rj8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            rj8Var = new rj8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = rj8Var;
        } else {
            if (nee.n(user) >= 0) {
                rj8 c = rj8.c(i, nee.n(user));
                c.a = an.M(11.0f);
                c.d();
                rj8Var = c;
            } else {
                rj8Var = null;
            }
            this.x = rj8Var;
        }
        if (rj8Var != null) {
            rj8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        bqd bqdVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(fqd.q1(0.1f, i4));
            rj8 rj8Var3 = new rj8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            rj8Var3.a = an.M(11.0f);
            rj8Var3.d();
            this.y = rj8Var3;
            rj8Var3.e(this);
            return;
        }
        int f = nee.f(user);
        if (f < 7) {
            int i5 = fqd.l8[f];
            this.s = i5;
            u0 = fqd.u0(i5, bqdVar);
        } else {
            np7 np7Var = wp7.w1(aee.w0).K3;
            mp7 d = np7Var != null ? np7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                u0 = d.f();
            } else {
                int i6 = fqd.l8[0];
                this.s = i6;
                u0 = fqd.u0(i6, bqdVar);
            }
        }
        this.r.m(u0);
        paint.setColor(fqd.q1(0.1f, u0));
        rj8 a2 = rj8.a(i, f);
        a2.a = an.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // ypd
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? fqd.g6 : fqd.k6;
        bqd bqdVar = this.d;
        int u0 = fqd.u0(i2, bqdVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(fqd.u0(z ? fqd.A6 : fqd.k6, bqdVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = fqd.u0(i, bqdVar);
        this.r.m(u02);
        paint.setColor(fqd.q1(0.1f, u02));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class u78 extends View implements xsb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final atb d;
    public final Drawable e;
    public final upb f;
    public final gc h;
    public final Paint n;
    public upb r;
    public int s;
    public boolean w;
    public l88 x;
    public l88 y;

    public u78(int i, long j, atb atbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        fg7 s1 = fg7.s1(i);
        fr frVar = s1.l4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !ae2.V(M0);
        this.c = z2;
        this.d = atbVar;
        Drawable e = m00.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        cub.x(this, e, etb.q6, atbVar, PorterDuff.Mode.SRC_IN);
        String M02 = ue6.M0(z ? z2 ? 2131752519 : 2131752524 : 2131752503, null);
        if (z && !z2 && fg7.s1(i).Y3.getInt("boostingappearance", 0) < 3) {
            wf7 wf7Var = s1.F3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (wf7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, wf7Var.e(false));
                int max = Math.max(0, s1.F3.e(false));
                int min2 = Math.min(min, s1.F3.f());
                int max2 = Math.max(max, s1.F3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            gt2 gt2Var = frVar.e2;
            gt2 gt2Var2 = frVar.p2;
            gt2 gt2Var3 = frVar.o2;
            gt2 gt2Var4 = frVar.g2;
            gt2 gt2Var5 = frVar.f2;
            int min3 = Math.min(i3, gt2Var.f());
            int min4 = Math.min(i2, frVar.e2.f());
            wf7 wf7Var2 = s1.G3;
            if (wf7Var2 != null) {
                int min5 = Math.min(min3, wf7Var2.e(false));
                int max3 = Math.max(min4, s1.G3.e(false));
                min3 = Math.min(min5, s1.G3.f());
                min4 = Math.max(max3, s1.G3.f());
            }
            int min6 = Math.min(min3, gt2Var5.f());
            int max4 = Math.max(min4, gt2Var5.f());
            int min7 = Math.min(min6, gt2Var4.f());
            int max5 = Math.max(max4, gt2Var4.f());
            int min8 = Math.min(min7, gt2Var3.f());
            int max6 = Math.max(max5, gt2Var3.f());
            int min9 = Math.min(min8, gt2Var2.f());
            int max7 = Math.max(max6, gt2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new gc(Math.max(i4, min9), atbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new upb(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = gl.M(64.0f) / 2;
        if (ue6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        is3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - gl.M(171.0f);
        gc gcVar = this.h;
        int M2 = gcVar != null ? gl.M(8.0f) + gcVar.getIntrinsicWidth() : 0;
        upb upbVar = this.f;
        upbVar.p = measuredWidth - M2;
        float measuredWidth2 = ue6.a0 ? (getMeasuredWidth() - upbVar.j()) - gl.M(71.0f) : gl.M(71.0f);
        upbVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (gcVar != null) {
            int j = (int) (upbVar.j() + measuredWidth2 + gl.M(6.0f));
            gcVar.setBounds(j, 0, j, getHeight());
            gcVar.draw(canvas);
        }
        atb atbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = ue6.a0 ? gl.M(58.0f) : getMeasuredWidth() - gl.M(24.0f);
            this.y.setBounds(M3 - gl.M(11.0f), zo8.D(11.0f, getMeasuredHeight(), 2), M3, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(gl.O(3.0f), etb.v0(etb.d6, atbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = ue6.a0 ? gl.M(58.0f) : getMeasuredWidth() - gl.M(24.0f);
            this.y.setBounds(M4 - gl.M(11.0f), zo8.D(11.0f, getMeasuredHeight(), 2), M4, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            l88 l88Var = this.y;
            float O = gl.O(3.0f);
            int i = etb.d6;
            l88Var.f(O, etb.v0(i, atbVar));
            this.y.draw(canvas);
            int M5 = M4 - gl.M(18.0f);
            this.x.setBounds(M5 - gl.M(11.0f), zo8.D(11.0f, getMeasuredHeight(), 2), M5, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(gl.O(3.0f), etb.v0(i, atbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - gl.M(116.0f)) - Math.min(upbVar.j() + (gcVar == null ? 0 : gl.M(12.0f) + gcVar.getIntrinsicWidth()), getMeasuredWidth() - gl.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = gl.P;
            rectF.set(ue6.a0 ? gl.M(15.0f) : rw6.y(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - gl.M(22.0f)) / 2.0f, ue6.a0 ? gl.M(33.0f) + min : getMeasuredWidth() - gl.M(15.0f), (gl.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), this.n);
            upb upbVar2 = this.r;
            upbVar2.p = measuredWidth3;
            upbVar2.e(canvas, ue6.a0 ? gl.M(24.0f) : rw6.y(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint e = atbVar != null ? atbVar.e("paintDivider") : null;
            if (e == null) {
                e = etb.j0;
            }
            canvas.drawLine(ue6.a0 ? 0.0f : gl.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(71.0f) : 0), getMeasuredHeight() - 1, e);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        l88 l88Var;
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
        this.r = new upb(yw3.m(trim, etb.o2.getFontMetricsInt(), false, null, 0), 13.0f, gl.o());
        l88 l88Var2 = this.x;
        if (l88Var2 != null) {
            l88Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = l88.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            l88Var = new l88(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = l88Var;
        } else {
            if (rgc.n(user) >= 0) {
                l88 c = l88.c(i, rgc.n(user));
                c.a = gl.M(11.0f);
                c.d();
                l88Var = c;
            } else {
                l88Var = null;
            }
            this.x = l88Var;
        }
        if (l88Var != null) {
            l88Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        atb atbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean b = atbVar != null ? atbVar.b() : etb.I.o();
            int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(etb.p1(0.1f, i4));
            l88 l88Var3 = new l88(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            l88Var3.a = gl.M(11.0f);
            l88Var3.d();
            this.y = l88Var3;
            l88Var3.e(this);
            return;
        }
        int f = rgc.f(user);
        if (f < 7) {
            int i5 = etb.r8[f];
            this.s = i5;
            v0 = etb.v0(i5, atbVar);
        } else {
            wf7 wf7Var = fg7.s1(dgc.t0).F3;
            vf7 d = wf7Var != null ? wf7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                v0 = d.f();
            } else {
                int i6 = etb.r8[0];
                this.s = i6;
                v0 = etb.v0(i6, atbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(etb.p1(0.1f, v0));
        l88 a = l88.a(i, f);
        a.a = gl.M(11.0f);
        a.d();
        this.y = a;
    }

    @Override // xsb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? etb.m6 : etb.q6;
        atb atbVar = this.d;
        int v0 = etb.v0(i2, atbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(etb.v0(z ? etb.G6 : etb.q6, atbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int v02 = etb.v0(i, atbVar);
        this.r.m(v02);
        paint.setColor(etb.p1(0.1f, v02));
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}

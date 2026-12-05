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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s98 extends View implements evb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final hvb d;
    public final Drawable e;
    public final asb f;
    public final pc h;
    public final Paint n;
    public asb r;
    public int s;
    public boolean w;
    public ja8 x;
    public ja8 y;

    public s98(int i, long j, hvb hvbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        kh7 s1 = kh7.s1(i);
        tr trVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !ne2.V(M0);
        this.c = z2;
        this.d = hvbVar;
        Drawable e = a10.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        jwb.x(this, e, lvb.q6, hvbVar, PorterDuff.Mode.SRC_IN);
        String M02 = ag6.M0(z ? z2 ? 2131752519 : 2131752524 : 2131752503, null);
        if (z && !z2 && kh7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            bh7 bh7Var = s1.H3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (bh7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, bh7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            yt2 yt2Var = trVar.g2;
            yt2 yt2Var2 = trVar.r2;
            yt2 yt2Var3 = trVar.q2;
            yt2 yt2Var4 = trVar.i2;
            yt2 yt2Var5 = trVar.h2;
            int min3 = Math.min(i3, yt2Var.f());
            int min4 = Math.min(i2, trVar.g2.f());
            bh7 bh7Var2 = s1.I3;
            if (bh7Var2 != null) {
                int min5 = Math.min(min3, bh7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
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
                this.h = new pc(Math.max(i4, min9), hvbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new asb(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = pl.M(64.0f) / 2;
        if (ag6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        et3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - pl.M(171.0f);
        pc pcVar = this.h;
        int M2 = pcVar != null ? pl.M(8.0f) + pcVar.getIntrinsicWidth() : 0;
        asb asbVar = this.f;
        asbVar.p = measuredWidth - M2;
        float measuredWidth2 = ag6.a0 ? (getMeasuredWidth() - asbVar.j()) - pl.M(71.0f) : pl.M(71.0f);
        asbVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (pcVar != null) {
            int j = (int) (asbVar.j() + measuredWidth2 + pl.M(6.0f));
            pcVar.setBounds(j, 0, j, getHeight());
            pcVar.draw(canvas);
        }
        hvb hvbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = ag6.a0 ? pl.M(58.0f) : getMeasuredWidth() - pl.M(24.0f);
            this.y.setBounds(M3 - pl.M(11.0f), xq8.D(11.0f, getMeasuredHeight(), 2), M3, (pl.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(pl.O(3.0f), lvb.v0(lvb.d6, hvbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = ag6.a0 ? pl.M(58.0f) : getMeasuredWidth() - pl.M(24.0f);
            this.y.setBounds(M4 - pl.M(11.0f), xq8.D(11.0f, getMeasuredHeight(), 2), M4, (pl.M(11.0f) + getMeasuredHeight()) / 2);
            ja8 ja8Var = this.y;
            float O = pl.O(3.0f);
            int i = lvb.d6;
            ja8Var.f(O, lvb.v0(i, hvbVar));
            this.y.draw(canvas);
            int M5 = M4 - pl.M(18.0f);
            this.x.setBounds(M5 - pl.M(11.0f), xq8.D(11.0f, getMeasuredHeight(), 2), M5, (pl.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(pl.O(3.0f), lvb.v0(i, hvbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - pl.M(116.0f)) - Math.min(asbVar.j() + (pcVar == null ? 0 : pl.M(12.0f) + pcVar.getIntrinsicWidth()), getMeasuredWidth() - pl.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = pl.P;
            rectF.set(ag6.a0 ? pl.M(15.0f) : wx6.y(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - pl.M(22.0f)) / 2.0f, ag6.a0 ? pl.M(33.0f) + min : getMeasuredWidth() - pl.M(15.0f), (pl.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), this.n);
            asb asbVar2 = this.r;
            asbVar2.p = measuredWidth3;
            asbVar2.e(canvas, ag6.a0 ? pl.M(24.0f) : wx6.y(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint e = hvbVar != null ? hvbVar.e("paintDivider") : null;
            if (e == null) {
                e = lvb.j0;
            }
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(71.0f) : 0), getMeasuredHeight() - 1, e);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        ja8 ja8Var;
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
        this.r = new asb(ux3.m(trim, lvb.o2.getFontMetricsInt(), false, null, 0), 13.0f, pl.o());
        ja8 ja8Var2 = this.x;
        if (ja8Var2 != null) {
            ja8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = ja8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            ja8Var = new ja8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = ja8Var;
        } else {
            if (bjc.n(user) >= 0) {
                ja8 c = ja8.c(i, bjc.n(user));
                c.a = pl.M(11.0f);
                c.d();
                ja8Var = c;
            } else {
                ja8Var = null;
            }
            this.x = ja8Var;
        }
        if (ja8Var != null) {
            ja8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        hvb hvbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
            int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(lvb.p1(0.1f, i4));
            ja8 ja8Var3 = new ja8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            ja8Var3.a = pl.M(11.0f);
            ja8Var3.d();
            this.y = ja8Var3;
            ja8Var3.e(this);
            return;
        }
        int f = bjc.f(user);
        if (f < 7) {
            int i5 = lvb.r8[f];
            this.s = i5;
            v0 = lvb.v0(i5, hvbVar);
        } else {
            bh7 bh7Var = kh7.s1(nic.t0).H3;
            ah7 d = bh7Var != null ? bh7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                v0 = d.f();
            } else {
                int i6 = lvb.r8[0];
                this.s = i6;
                v0 = lvb.v0(i6, hvbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(lvb.p1(0.1f, v0));
        ja8 a = ja8.a(i, f);
        a.a = pl.M(11.0f);
        a.d();
        this.y = a;
    }

    @Override // evb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? lvb.m6 : lvb.q6;
        hvb hvbVar = this.d;
        int v0 = lvb.v0(i2, hvbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(lvb.v0(z ? lvb.G6 : lvb.q6, hvbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int v02 = lvb.v0(i, hvbVar);
        this.r.m(v02);
        paint.setColor(lvb.p1(0.1f, v02));
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}

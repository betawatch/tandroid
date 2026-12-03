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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k88 extends View implements ptb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final stb d;
    public final Drawable e;
    public final nqb f;
    public final pc h;
    public final Paint n;
    public nqb r;
    public int s;
    public boolean w;
    public b98 x;
    public b98 y;

    public k88(int i, long j, stb stbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        ah7 s1 = ah7.s1(i);
        tr trVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !oe2.V(M0);
        this.c = z2;
        this.d = stbVar;
        Drawable e = a10.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        uub.x(this, e, wtb.q6, stbVar, PorterDuff.Mode.SRC_IN);
        String M02 = qf6.M0(z ? z2 ? 2131752519 : 2131752524 : 2131752503, null);
        if (z && !z2 && ah7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            rg7 rg7Var = s1.H3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (rg7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, rg7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            yt2 yt2Var = trVar.f2;
            yt2 yt2Var2 = trVar.q2;
            yt2 yt2Var3 = trVar.p2;
            yt2 yt2Var4 = trVar.h2;
            yt2 yt2Var5 = trVar.g2;
            int min3 = Math.min(i3, yt2Var.f());
            int min4 = Math.min(i2, trVar.f2.f());
            rg7 rg7Var2 = s1.I3;
            if (rg7Var2 != null) {
                int min5 = Math.min(min3, rg7Var2.e(false));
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
                this.h = new pc(Math.max(i4, min9), stbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new nqb(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = pl.M(64.0f) / 2;
        if (qf6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        dt3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - pl.M(171.0f);
        pc pcVar = this.h;
        int M2 = pcVar != null ? pl.M(8.0f) + pcVar.getIntrinsicWidth() : 0;
        nqb nqbVar = this.f;
        nqbVar.p = measuredWidth - M2;
        float measuredWidth2 = qf6.a0 ? (getMeasuredWidth() - nqbVar.j()) - pl.M(71.0f) : pl.M(71.0f);
        nqbVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (pcVar != null) {
            int j = (int) (nqbVar.j() + measuredWidth2 + pl.M(6.0f));
            pcVar.setBounds(j, 0, j, getHeight());
            pcVar.draw(canvas);
        }
        stb stbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = qf6.a0 ? pl.M(58.0f) : getMeasuredWidth() - pl.M(24.0f);
            this.y.setBounds(M3 - pl.M(11.0f), op8.D(11.0f, getMeasuredHeight(), 2), M3, (pl.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(pl.O(3.0f), wtb.v0(wtb.d6, stbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = qf6.a0 ? pl.M(58.0f) : getMeasuredWidth() - pl.M(24.0f);
            this.y.setBounds(M4 - pl.M(11.0f), op8.D(11.0f, getMeasuredHeight(), 2), M4, (pl.M(11.0f) + getMeasuredHeight()) / 2);
            b98 b98Var = this.y;
            float O = pl.O(3.0f);
            int i = wtb.d6;
            b98Var.f(O, wtb.v0(i, stbVar));
            this.y.draw(canvas);
            int M5 = M4 - pl.M(18.0f);
            this.x.setBounds(M5 - pl.M(11.0f), op8.D(11.0f, getMeasuredHeight(), 2), M5, (pl.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(pl.O(3.0f), wtb.v0(i, stbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - pl.M(116.0f)) - Math.min(nqbVar.j() + (pcVar == null ? 0 : pl.M(12.0f) + pcVar.getIntrinsicWidth()), getMeasuredWidth() - pl.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = pl.P;
            rectF.set(qf6.a0 ? pl.M(15.0f) : x07.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - pl.M(22.0f)) / 2.0f, qf6.a0 ? pl.M(33.0f) + min : getMeasuredWidth() - pl.M(15.0f), (pl.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), this.n);
            nqb nqbVar2 = this.r;
            nqbVar2.p = measuredWidth3;
            nqbVar2.e(canvas, qf6.a0 ? pl.M(24.0f) : x07.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint e = stbVar != null ? stbVar.e("paintDivider") : null;
            if (e == null) {
                e = wtb.j0;
            }
            canvas.drawLine(qf6.a0 ? 0.0f : pl.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(71.0f) : 0), getMeasuredHeight() - 1, e);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        b98 b98Var;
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
        this.r = new nqb(tx3.m(trim, wtb.o2.getFontMetricsInt(), false, null, 0), 13.0f, pl.o());
        b98 b98Var2 = this.x;
        if (b98Var2 != null) {
            b98Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = b98.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            b98Var = new b98(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = b98Var;
        } else {
            if (mhc.n(user) >= 0) {
                b98 c = b98.c(i, mhc.n(user));
                c.a = pl.M(11.0f);
                c.d();
                b98Var = c;
            } else {
                b98Var = null;
            }
            this.x = b98Var;
        }
        if (b98Var != null) {
            b98Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        stb stbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean b = stbVar != null ? stbVar.b() : wtb.I.o();
            int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(wtb.p1(0.1f, i4));
            b98 b98Var3 = new b98(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            b98Var3.a = pl.M(11.0f);
            b98Var3.d();
            this.y = b98Var3;
            b98Var3.e(this);
            return;
        }
        int f = mhc.f(user);
        if (f < 7) {
            int i5 = wtb.r8[f];
            this.s = i5;
            v0 = wtb.v0(i5, stbVar);
        } else {
            rg7 rg7Var = ah7.s1(ygc.t0).H3;
            qg7 d = rg7Var != null ? rg7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                v0 = d.f();
            } else {
                int i6 = wtb.r8[0];
                this.s = i6;
                v0 = wtb.v0(i6, stbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(wtb.p1(0.1f, v0));
        b98 a = b98.a(i, f);
        a.a = pl.M(11.0f);
        a.d();
        this.y = a;
    }

    @Override // ptb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? wtb.m6 : wtb.q6;
        stb stbVar = this.d;
        int v0 = wtb.v0(i2, stbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(wtb.v0(z ? wtb.G6 : wtb.q6, stbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int v02 = wtb.v0(i, stbVar);
        this.r.m(v02);
        paint.setColor(wtb.p1(0.1f, v02));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s58 extends View implements tqb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final wqb d;
    public final Drawable e;
    public final qnb f;
    public final id h;
    public final Paint n;
    public qnb r;
    public int s;
    public boolean w;
    public j68 x;
    public j68 y;

    public s58(int i, long j, wqb wqbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        ye7 t1 = ye7.t1(i);
        gs gsVar = t1.m4;
        TLRPC.Chat N0 = t1.N0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !de2.V(N0);
        this.c = z2;
        this.d = wqbVar;
        Drawable e = b10.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        asb.x(this, e, brb.q6, wqbVar, PorterDuff.Mode.SRC_IN);
        String M0 = nd6.M0(z ? z2 ? 2131752495 : 2131752500 : 2131752479, null);
        if (z && !z2 && ye7.t1(i).Y3.getInt("boostingappearance", 0) < 3) {
            pe7 pe7Var = t1.F3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (pe7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, pe7Var.e(false));
                int max = Math.max(0, t1.F3.e(false));
                int min2 = Math.min(min, t1.F3.f());
                int max2 = Math.max(max, t1.F3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            jt2 jt2Var = gsVar.d2;
            jt2 jt2Var2 = gsVar.o2;
            jt2 jt2Var3 = gsVar.n2;
            jt2 jt2Var4 = gsVar.f2;
            jt2 jt2Var5 = gsVar.e2;
            int min3 = Math.min(i3, jt2Var.f());
            int min4 = Math.min(i2, gsVar.d2.f());
            pe7 pe7Var2 = t1.G3;
            if (pe7Var2 != null) {
                int min5 = Math.min(min3, pe7Var2.e(false));
                int max3 = Math.max(min4, t1.G3.e(false));
                min3 = Math.min(min5, t1.G3.f());
                min4 = Math.max(max3, t1.G3.f());
            }
            int min6 = Math.min(min3, jt2Var5.f());
            int max4 = Math.max(min4, jt2Var5.f());
            int min7 = Math.min(min6, jt2Var4.f());
            int max5 = Math.max(max4, jt2Var4.f());
            int min8 = Math.min(min7, jt2Var3.f());
            int max6 = Math.max(max5, jt2Var3.f());
            int min9 = Math.min(min8, jt2Var2.f());
            int max7 = Math.max(max6, jt2Var2.f());
            int i4 = N0 != null ? N0.level : 0;
            if (i4 < max7) {
                this.h = new id(Math.max(i4, min9), wqbVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new qnb(M0, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int L = hm.L(64.0f) / 2;
        if (nd6.a0) {
            L = getMeasuredWidth() - L;
        }
        Drawable drawable = this.e;
        is3.d(drawable, L, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - hm.L(171.0f);
        id idVar = this.h;
        int L2 = idVar != null ? hm.L(8.0f) + idVar.getIntrinsicWidth() : 0;
        qnb qnbVar = this.f;
        qnbVar.p = measuredWidth - L2;
        float measuredWidth2 = nd6.a0 ? (getMeasuredWidth() - qnbVar.j()) - hm.L(71.0f) : hm.L(71.0f);
        qnbVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (idVar != null) {
            int j = (int) (qnbVar.j() + measuredWidth2 + hm.L(6.0f));
            idVar.setBounds(j, 0, j, getHeight());
            idVar.draw(canvas);
        }
        wqb wqbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int L3 = nd6.a0 ? hm.L(58.0f) : getMeasuredWidth() - hm.L(24.0f);
            this.y.setBounds(L3 - hm.L(11.0f), um8.D(11.0f, getMeasuredHeight(), 2), L3, (hm.L(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(hm.N(3.0f), brb.v0(brb.d6, wqbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int L4 = nd6.a0 ? hm.L(58.0f) : getMeasuredWidth() - hm.L(24.0f);
            this.y.setBounds(L4 - hm.L(11.0f), um8.D(11.0f, getMeasuredHeight(), 2), L4, (hm.L(11.0f) + getMeasuredHeight()) / 2);
            j68 j68Var = this.y;
            float N = hm.N(3.0f);
            int i = brb.d6;
            j68Var.f(N, brb.v0(i, wqbVar));
            this.y.draw(canvas);
            int L5 = L4 - hm.L(18.0f);
            this.x.setBounds(L5 - hm.L(11.0f), um8.D(11.0f, getMeasuredHeight(), 2), L5, (hm.L(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(hm.N(3.0f), brb.v0(i, wqbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - hm.L(116.0f)) - Math.min(qnbVar.j() + (idVar == null ? 0 : hm.L(12.0f) + idVar.getIntrinsicWidth()), getMeasuredWidth() - hm.L(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = hm.P;
            rectF.set(nd6.a0 ? hm.L(15.0f) : ow6.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - hm.L(22.0f)) / 2.0f, nd6.a0 ? hm.L(33.0f) + min : getMeasuredWidth() - hm.L(15.0f), (hm.L(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), this.n);
            qnb qnbVar2 = this.r;
            qnbVar2.p = measuredWidth3;
            qnbVar2.e(canvas, nd6.a0 ? hm.L(24.0f) : ow6.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint d = wqbVar != null ? wqbVar.d("paintDivider") : null;
            if (d == null) {
                d = brb.j0;
            }
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(71.0f) : 0), getMeasuredHeight() - 1, d);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        j68 j68Var;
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
        this.r = new qnb(uw3.m(trim, brb.o2.getFontMetricsInt(), false, null, 0), 13.0f, hm.o());
        j68 j68Var2 = this.x;
        if (j68Var2 != null) {
            j68Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = j68.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            j68Var = new j68(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = j68Var;
        } else {
            if (nec.n(user) >= 0) {
                j68 c = j68.c(i, nec.n(user));
                c.a = hm.L(11.0f);
                c.d();
                j68Var = c;
            } else {
                j68Var = null;
            }
            this.x = j68Var;
        }
        if (j68Var != null) {
            j68Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        wqb wqbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = wqbVar != null ? wqbVar.a() : brb.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(brb.p1(0.1f, i4));
            j68 j68Var3 = new j68(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            j68Var3.a = hm.L(11.0f);
            j68Var3.d();
            this.y = j68Var3;
            j68Var3.e(this);
            return;
        }
        int f = nec.f(user);
        if (f < 7) {
            int i5 = brb.r8[f];
            this.s = i5;
            v0 = brb.v0(i5, wqbVar);
        } else {
            pe7 pe7Var = ye7.t1(aec.t0).F3;
            oe7 d = pe7Var != null ? pe7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                v0 = d.f();
            } else {
                int i6 = brb.r8[0];
                this.s = i6;
                v0 = brb.v0(i6, wqbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(brb.p1(0.1f, v0));
        j68 a2 = j68.a(i, f);
        a2.a = hm.L(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // tqb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? brb.m6 : brb.q6;
        wqb wqbVar = this.d;
        int v0 = brb.v0(i2, wqbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(brb.v0(z ? brb.G6 : brb.q6, wqbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int v02 = brb.v0(i, wqbVar);
        this.r.m(v02);
        paint.setColor(brb.p1(0.1f, v02));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qd8 extends View implements rle {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final ule d;
    public final Drawable e;
    public final mie f;
    public final qd h;
    public final Paint n;
    public mie r;
    public int s;
    public boolean w;
    public ge8 x;
    public ge8 y;

    public qd8(int i, long j, ule uleVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        mk7 w1 = mk7.w1(i);
        ss ssVar = w1.r4;
        bxb O0 = w1.O0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !qe2.V(O0);
        this.c = z2;
        this.d = uleVar;
        Drawable e = h50.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        ane.x(this, e, yle.k6, uleVar, PorterDuff.Mode.SRC_IN);
        String M0 = fj6.M0(z ? z2 ? 2131752489 : 2131752494 : 2131752473, null);
        if (z && !z2 && mk7.w1(i).d4.getInt("boostingappearance", 0) < 3) {
            l01 l01Var = w1.K3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (l01Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, l01Var.i(false));
                int max = Math.max(0, w1.K3.i(false));
                int min2 = Math.min(min, w1.K3.j());
                int max2 = Math.max(max, w1.K3.j());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            int min3 = Math.min(i3, ssVar.n2.f());
            int min4 = Math.min(i2, ssVar.n2.f());
            l01 l01Var2 = w1.L3;
            if (l01Var2 != null) {
                int min5 = Math.min(min3, l01Var2.i(false));
                int max3 = Math.max(min4, w1.L3.i(false));
                min3 = Math.min(min5, w1.L3.j());
                min4 = Math.max(max3, w1.L3.j());
            }
            int min6 = Math.min(min3, ssVar.o2.f());
            int max4 = Math.max(min4, ssVar.o2.f());
            int min7 = Math.min(min6, ssVar.p2.f());
            int max5 = Math.max(max4, ssVar.p2.f());
            int min8 = Math.min(min7, ssVar.x2.f());
            int max6 = Math.max(max5, ssVar.x2.f());
            int min9 = Math.min(min8, ssVar.y2.f());
            int max7 = Math.max(max6, ssVar.y2.f());
            int i4 = O0 != null ? O0.level : 0;
            if (i4 < max7) {
                this.h = new qd(Math.max(i4, min9), uleVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new mie(M0, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = nm.M(64.0f) / 2;
        if (fj6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        su3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - nm.M(171.0f);
        qd qdVar = this.h;
        int M2 = qdVar != null ? nm.M(8.0f) + qdVar.getIntrinsicWidth() : 0;
        mie mieVar = this.f;
        mieVar.p = measuredWidth - M2;
        float measuredWidth2 = fj6.a0 ? (getMeasuredWidth() - mieVar.j()) - nm.M(71.0f) : nm.M(71.0f);
        mieVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (qdVar != null) {
            int j = (int) (mieVar.j() + measuredWidth2 + nm.M(6.0f));
            qdVar.setBounds(j, 0, j, getHeight());
            qdVar.draw(canvas);
        }
        ule uleVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = fj6.a0 ? nm.M(58.0f) : getMeasuredWidth() - nm.M(24.0f);
            this.y.setBounds(M3 - nm.M(11.0f), nu8.E(11.0f, getMeasuredHeight(), 2), M3, (nm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(nm.O(3.0f), yle.u0(yle.X5, uleVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = fj6.a0 ? nm.M(58.0f) : getMeasuredWidth() - nm.M(24.0f);
            this.y.setBounds(M4 - nm.M(11.0f), nu8.E(11.0f, getMeasuredHeight(), 2), M4, (nm.M(11.0f) + getMeasuredHeight()) / 2);
            ge8 ge8Var = this.y;
            float O = nm.O(3.0f);
            int i = yle.X5;
            ge8Var.f(O, yle.u0(i, uleVar));
            this.y.draw(canvas);
            int M5 = M4 - nm.M(18.0f);
            this.x.setBounds(M5 - nm.M(11.0f), nu8.E(11.0f, getMeasuredHeight(), 2), M5, (nm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(nm.O(3.0f), yle.u0(i, uleVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - nm.M(116.0f)) - Math.min(mieVar.j() + (qdVar == null ? 0 : nm.M(12.0f) + qdVar.getIntrinsicWidth()), getMeasuredWidth() - nm.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = nm.P;
            rectF.set(fj6.a0 ? nm.M(15.0f) : zt6.A(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - nm.M(22.0f)) / 2.0f, fj6.a0 ? nm.M(33.0f) + min : getMeasuredWidth() - nm.M(15.0f), (nm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), this.n);
            mie mieVar2 = this.r;
            mieVar2.p = measuredWidth3;
            mieVar2.e(canvas, fj6.a0 ? nm.M(24.0f) : zt6.A(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = uleVar != null ? uleVar.c("paintDivider") : null;
            if (c == null) {
                c = yle.h0;
            }
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(k2d k2dVar) {
        ge8 ge8Var;
        int u0;
        ArrayList<Integer> arrayList;
        if (k2dVar == null) {
            return;
        }
        String str = k2dVar.first_name;
        String trim = str == null ? "" : str.trim();
        int indexOf = trim.indexOf(" ");
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        this.r = new mie(oz3.m(trim, yle.i2.getFontMetricsInt(), false, null, 0), 13.0f, nm.o());
        ge8 ge8Var2 = this.x;
        if (ge8Var2 != null) {
            ge8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = k2dVar.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = ge8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            ge8Var = new ge8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = ge8Var;
        } else {
            if (faf.n(k2dVar) >= 0) {
                ge8 c = ge8.c(i, faf.n(k2dVar));
                c.a = nm.M(11.0f);
                c.d();
                ge8Var = c;
            } else {
                ge8Var = null;
            }
            this.x = ge8Var;
        }
        if (ge8Var != null) {
            ge8Var.e(this);
        }
        TLRPC.PeerColor peerColor = k2dVar.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        ule uleVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = uleVar != null ? uleVar.a() : yle.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(yle.q1(0.1f, i4));
            ge8 ge8Var3 = new ge8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            ge8Var3.a = nm.M(11.0f);
            ge8Var3.d();
            this.y = ge8Var3;
            ge8Var3.e(this);
            return;
        }
        int f = faf.f(k2dVar);
        if (f < 7) {
            int i5 = yle.l8[f];
            this.s = i5;
            u0 = yle.u0(i5, uleVar);
        } else {
            l01 l01Var = mk7.w1(t9f.w0).K3;
            ck7 g = l01Var != null ? l01Var.g(f) : null;
            if (g != null) {
                this.s = -1;
                u0 = g.f();
            } else {
                int i6 = yle.l8[0];
                this.s = i6;
                u0 = yle.u0(i6, uleVar);
            }
        }
        this.r.m(u0);
        paint.setColor(yle.q1(0.1f, u0));
        ge8 a2 = ge8.a(i, f);
        a2.a = nm.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // rle
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? yle.g6 : yle.k6;
        ule uleVar = this.d;
        int u0 = yle.u0(i2, uleVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(yle.u0(z ? yle.A6 : yle.k6, uleVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = yle.u0(i, uleVar);
        this.r.m(u02);
        paint.setColor(yle.q1(0.1f, u02));
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}

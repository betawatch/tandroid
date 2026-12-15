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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bc8 extends View implements xxb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final ayb d;
    public final Drawable e;
    public final vub f;
    public final sc h;
    public final Paint n;
    public vub r;
    public int s;
    public boolean w;
    public sc8 x;
    public sc8 y;

    public bc8(int i, long j, ayb aybVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        mj7 s1 = mj7.s1(i);
        gs gsVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !bf2.V(M0);
        this.c = z2;
        this.d = aybVar;
        Drawable e = o40.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        gzb.x(this, e, eyb.k6, aybVar, PorterDuff.Mode.SRC_IN);
        String M02 = ii6.M0(z ? z2 ? 2131752521 : 2131752526 : 2131752505, null);
        if (z && !z2 && mj7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            cj7 cj7Var = s1.H3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (cj7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, cj7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            su2 su2Var = gsVar.e2;
            su2 su2Var2 = gsVar.p2;
            su2 su2Var3 = gsVar.o2;
            su2 su2Var4 = gsVar.g2;
            su2 su2Var5 = gsVar.f2;
            int min3 = Math.min(i3, su2Var.f());
            int min4 = Math.min(i2, gsVar.e2.f());
            cj7 cj7Var2 = s1.I3;
            if (cj7Var2 != null) {
                int min5 = Math.min(min3, cj7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
            }
            int min6 = Math.min(min3, su2Var5.f());
            int max4 = Math.max(min4, su2Var5.f());
            int min7 = Math.min(min6, su2Var4.f());
            int max5 = Math.max(max4, su2Var4.f());
            int min8 = Math.min(min7, su2Var3.f());
            int max6 = Math.max(max5, su2Var3.f());
            int min9 = Math.min(min8, su2Var2.f());
            int max7 = Math.max(max6, su2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new sc(Math.max(i4, min9), aybVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new vub(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(64.0f) / 2;
        if (ii6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        bu3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - bm.M(171.0f);
        sc scVar = this.h;
        int M2 = scVar != null ? bm.M(8.0f) + scVar.getIntrinsicWidth() : 0;
        vub vubVar = this.f;
        vubVar.p = measuredWidth - M2;
        float measuredWidth2 = ii6.a0 ? (getMeasuredWidth() - vubVar.j()) - bm.M(71.0f) : bm.M(71.0f);
        vubVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (scVar != null) {
            int j = (int) (vubVar.j() + measuredWidth2 + bm.M(6.0f));
            scVar.setBounds(j, 0, j, getHeight());
            scVar.draw(canvas);
        }
        ayb aybVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = ii6.a0 ? bm.M(58.0f) : getMeasuredWidth() - bm.M(24.0f);
            this.y.setBounds(M3 - bm.M(11.0f), dt8.E(11.0f, getMeasuredHeight(), 2), M3, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(bm.O(3.0f), eyb.u0(eyb.X5, aybVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = ii6.a0 ? bm.M(58.0f) : getMeasuredWidth() - bm.M(24.0f);
            this.y.setBounds(M4 - bm.M(11.0f), dt8.E(11.0f, getMeasuredHeight(), 2), M4, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            sc8 sc8Var = this.y;
            float O = bm.O(3.0f);
            int i = eyb.X5;
            sc8Var.f(O, eyb.u0(i, aybVar));
            this.y.draw(canvas);
            int M5 = M4 - bm.M(18.0f);
            this.x.setBounds(M5 - bm.M(11.0f), dt8.E(11.0f, getMeasuredHeight(), 2), M5, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(bm.O(3.0f), eyb.u0(i, aybVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - bm.M(116.0f)) - Math.min(vubVar.j() + (scVar == null ? 0 : bm.M(12.0f) + scVar.getIntrinsicWidth()), getMeasuredWidth() - bm.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = bm.P;
            rectF.set(ii6.a0 ? bm.M(15.0f) : e37.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - bm.M(22.0f)) / 2.0f, ii6.a0 ? bm.M(33.0f) + min : getMeasuredWidth() - bm.M(15.0f), (bm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.n);
            vub vubVar2 = this.r;
            vubVar2.p = measuredWidth3;
            vubVar2.e(canvas, ii6.a0 ? bm.M(24.0f) : e37.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = aybVar != null ? aybVar.c("paintDivider") : null;
            if (c == null) {
                c = eyb.h0;
            }
            canvas.drawLine(ii6.a0 ? 0.0f : bm.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ii6.a0 ? bm.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        sc8 sc8Var;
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
        this.r = new vub(ry3.m(trim, eyb.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
        sc8 sc8Var2 = this.x;
        if (sc8Var2 != null) {
            sc8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = sc8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            sc8Var = new sc8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = sc8Var;
        } else {
            if (tlc.n(user) >= 0) {
                sc8 c = sc8.c(i, tlc.n(user));
                c.a = bm.M(11.0f);
                c.d();
                sc8Var = c;
            } else {
                sc8Var = null;
            }
            this.x = sc8Var;
        }
        if (sc8Var != null) {
            sc8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        ayb aybVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = aybVar != null ? aybVar.a() : eyb.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(eyb.p1(0.1f, i4));
            sc8 sc8Var3 = new sc8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            sc8Var3.a = bm.M(11.0f);
            sc8Var3.d();
            this.y = sc8Var3;
            sc8Var3.e(this);
            return;
        }
        int f = tlc.f(user);
        if (f < 7) {
            int i5 = eyb.l8[f];
            this.s = i5;
            u0 = eyb.u0(i5, aybVar);
        } else {
            cj7 cj7Var = mj7.s1(glc.t0).H3;
            bj7 d = cj7Var != null ? cj7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                u0 = d.f();
            } else {
                int i6 = eyb.l8[0];
                this.s = i6;
                u0 = eyb.u0(i6, aybVar);
            }
        }
        this.r.m(u0);
        paint.setColor(eyb.p1(0.1f, u0));
        sc8 a2 = sc8.a(i, f);
        a2.a = bm.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // xxb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? eyb.g6 : eyb.k6;
        ayb aybVar = this.d;
        int u0 = eyb.u0(i2, aybVar);
        if (!this.E || this.F != u0) {
            this.E = true;
            this.F = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(eyb.u0(z ? eyb.A6 : eyb.k6, aybVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = eyb.u0(i, aybVar);
        this.r.m(u02);
        paint.setColor(eyb.p1(0.1f, u02));
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

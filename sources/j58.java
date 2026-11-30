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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j58 extends View implements hqb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final kqb d;
    public final Drawable e;
    public final enb f;
    public final gc h;
    public final Paint n;
    public enb r;
    public int s;
    public boolean w;
    public a68 x;
    public a68 y;

    public j58(int i, long j, kqb kqbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        ce7 s1 = ce7.s1(i);
        gr grVar = s1.l4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !fd2.V(M0);
        this.c = z2;
        this.d = kqbVar;
        Drawable e = b00.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        nrb.x(this, e, pqb.q6, kqbVar, PorterDuff.Mode.SRC_IN);
        String M02 = sc6.M0(z ? z2 ? 2131752519 : 2131752524 : 2131752503, null);
        if (z && !z2 && ce7.s1(i).Y3.getInt("boostingappearance", 0) < 3) {
            td7 td7Var = s1.F3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (td7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, td7Var.e(false));
                int max = Math.max(0, s1.F3.e(false));
                int min2 = Math.min(min, s1.F3.f());
                int max2 = Math.max(max, s1.F3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            ms2 ms2Var = grVar.d2;
            ms2 ms2Var2 = grVar.o2;
            ms2 ms2Var3 = grVar.n2;
            ms2 ms2Var4 = grVar.f2;
            ms2 ms2Var5 = grVar.e2;
            int min3 = Math.min(i3, ms2Var.f());
            int min4 = Math.min(i2, grVar.d2.f());
            td7 td7Var2 = s1.G3;
            if (td7Var2 != null) {
                int min5 = Math.min(min3, td7Var2.e(false));
                int max3 = Math.max(min4, s1.G3.e(false));
                min3 = Math.min(min5, s1.G3.f());
                min4 = Math.max(max3, s1.G3.f());
            }
            int min6 = Math.min(min3, ms2Var5.f());
            int max4 = Math.max(min4, ms2Var5.f());
            int min7 = Math.min(min6, ms2Var4.f());
            int max5 = Math.max(max4, ms2Var4.f());
            int min8 = Math.min(min7, ms2Var3.f());
            int max6 = Math.max(max5, ms2Var3.f());
            int min9 = Math.min(min8, ms2Var2.f());
            int max7 = Math.max(max6, ms2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new gc(Math.max(i4, min9), kqbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new enb(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = gl.M(64.0f) / 2;
        if (sc6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        lr3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - gl.M(171.0f);
        gc gcVar = this.h;
        int M2 = gcVar != null ? gl.M(8.0f) + gcVar.getIntrinsicWidth() : 0;
        enb enbVar = this.f;
        enbVar.p = measuredWidth - M2;
        float measuredWidth2 = sc6.a0 ? (getMeasuredWidth() - enbVar.j()) - gl.M(71.0f) : gl.M(71.0f);
        enbVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (gcVar != null) {
            int j = (int) (enbVar.j() + measuredWidth2 + gl.M(6.0f));
            gcVar.setBounds(j, 0, j, getHeight());
            gcVar.draw(canvas);
        }
        kqb kqbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = sc6.a0 ? gl.M(58.0f) : getMeasuredWidth() - gl.M(24.0f);
            this.y.setBounds(M3 - gl.M(11.0f), km8.D(11.0f, getMeasuredHeight(), 2), M3, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(gl.O(3.0f), pqb.v0(pqb.d6, kqbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = sc6.a0 ? gl.M(58.0f) : getMeasuredWidth() - gl.M(24.0f);
            this.y.setBounds(M4 - gl.M(11.0f), km8.D(11.0f, getMeasuredHeight(), 2), M4, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            a68 a68Var = this.y;
            float O = gl.O(3.0f);
            int i = pqb.d6;
            a68Var.f(O, pqb.v0(i, kqbVar));
            this.y.draw(canvas);
            int M5 = M4 - gl.M(18.0f);
            this.x.setBounds(M5 - gl.M(11.0f), km8.D(11.0f, getMeasuredHeight(), 2), M5, (gl.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(gl.O(3.0f), pqb.v0(i, kqbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - gl.M(116.0f)) - Math.min(enbVar.j() + (gcVar == null ? 0 : gl.M(12.0f) + gcVar.getIntrinsicWidth()), getMeasuredWidth() - gl.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = gl.P;
            rectF.set(sc6.a0 ? gl.M(15.0f) : uv6.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - gl.M(22.0f)) / 2.0f, sc6.a0 ? gl.M(33.0f) + min : getMeasuredWidth() - gl.M(15.0f), (gl.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), this.n);
            enb enbVar2 = this.r;
            enbVar2.p = measuredWidth3;
            enbVar2.e(canvas, sc6.a0 ? gl.M(24.0f) : uv6.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint d = kqbVar != null ? kqbVar.d("paintDivider") : null;
            if (d == null) {
                d = pqb.j0;
            }
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(71.0f) : 0), getMeasuredHeight() - 1, d);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        a68 a68Var;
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
        this.r = new enb(yv3.m(trim, pqb.o2.getFontMetricsInt(), false, null, 0), 13.0f, gl.o());
        a68 a68Var2 = this.x;
        if (a68Var2 != null) {
            a68Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = a68.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            a68Var = new a68(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = a68Var;
        } else {
            if (cec.n(user) >= 0) {
                a68 c = a68.c(i, cec.n(user));
                c.a = gl.M(11.0f);
                c.d();
                a68Var = c;
            } else {
                a68Var = null;
            }
            this.x = a68Var;
        }
        if (a68Var != null) {
            a68Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        kqb kqbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = kqbVar != null ? kqbVar.a() : pqb.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(pqb.p1(0.1f, i4));
            a68 a68Var3 = new a68(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            a68Var3.a = gl.M(11.0f);
            a68Var3.d();
            this.y = a68Var3;
            a68Var3.e(this);
            return;
        }
        int f = cec.f(user);
        if (f < 7) {
            int i5 = pqb.r8[f];
            this.s = i5;
            v0 = pqb.v0(i5, kqbVar);
        } else {
            td7 td7Var = ce7.s1(pdc.t0).F3;
            sd7 d = td7Var != null ? td7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                v0 = d.f();
            } else {
                int i6 = pqb.r8[0];
                this.s = i6;
                v0 = pqb.v0(i6, kqbVar);
            }
        }
        this.r.m(v0);
        paint.setColor(pqb.p1(0.1f, v0));
        a68 a2 = a68.a(i, f);
        a2.a = gl.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // hqb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? pqb.m6 : pqb.q6;
        kqb kqbVar = this.d;
        int v0 = pqb.v0(i2, kqbVar);
        if (!this.E || this.F != v0) {
            this.E = true;
            this.F = v0;
            this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(pqb.v0(z ? pqb.G6 : pqb.q6, kqbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int v02 = pqb.v0(i, kqbVar);
        this.r.m(v02);
        paint.setColor(pqb.p1(0.1f, v02));
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

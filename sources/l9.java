// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l9 extends FrameLayout implements ex4, qrb {
    public final int a;
    public final in b;
    public final in c;
    public final k9 d;
    public ArrayList e;
    public boolean f;

    public l9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout l = se4.l(activity, 1);
        in inVar = new in(activity, false, false, false);
        this.b = inVar;
        inVar.setTextSize(hl.M(14.0f));
        inVar.setTypeface(hl.o());
        inVar.setTranslationY(-hl.M(1.0f));
        l.addView(inVar, rwe.o(-1, 18));
        in inVar2 = new in(activity, false, false, false);
        this.c = inVar2;
        inVar2.setTextSize(hl.M(13.0f));
        l.addView(inVar2, rwe.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        k9 k9Var = new k9(activity, i);
        this.d = k9Var;
        k9Var.b(299L);
        addView(l, rwe.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(k9Var, rwe.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = xrb.L0(false);
        rsb M = vsb.M(xrb.i6);
        setBackground(L0);
        vsb.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override // ex4
    public final void c(ArrayList arrayList) {
        in inVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        k9 k9Var = this.d;
        if (size == 1) {
            cx4 cx4Var = (cx4) this.e.get(0);
            cx4Var.getClass();
            if (cx4Var.g(ConnectionsManager.getInstance(wec.t0).getCurrentTime())) {
                k9Var.a(cx4Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var.f;
                k9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            k9Var.f = 0;
            k9Var.c.b();
            k9Var.a.t(xd6.M0(2131750289, null), true, true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size2 = this.e.size();
        if (size2 == 0) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            inVar = this.b;
            if (i >= size2) {
                break;
            }
            cx4 cx4Var2 = (cx4) this.e.get(i);
            boolean g = cx4Var2.g(currentTime);
            int i2 = size2;
            long j = cx4Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new hm(j, inVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = cx4Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = xd6.M0(2131750354, null);
            } else {
                str = null;
                a02 = xd6.a0(null, null, 2131750353, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? xd6.M0(2131750372, null) : xd6.a0(null, null, 2131750371, Integer.valueOf(i3))));
        }
        inVar.c(spannableStringBuilder, true, true);
        this.f = false;
        in inVar2 = this.c;
        if (z) {
            inVar2.setText(xd6.M0(2131750366, str));
        } else if (z2) {
            inVar2.setText(xd6.M0(2131750365, str));
            this.f = true;
        } else if (i3 > 1) {
            inVar2.setText(xd6.M0(2131750361, str));
        } else {
            int i4 = ((cx4) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = xd6.M0(2131750364, str);
            } else if (i4 == 2) {
                a0 = xd6.M0(2131750363, str);
            } else if (i4 == 3) {
                a0 = xd6.M0(2131750362, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = xd6.a0(null, null, 2131750356, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = xd6.a0(null, null, 2131750359, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = xd6.a0(null, null, 2131750355, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = xd6.a0(null, null, 2131750357, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = xd6.a0(null, null, 2131750355, Integer.valueOf(i4));
                }
                inVar2.setText(xd6.a0(str2, str2, 2131750360, a0));
            }
            str2 = str;
            inVar2.setText(xd6.a0(str2, str2, 2131750360, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        gx4.c(i).f.add(this);
        c(gx4.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx4.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        this.b.setTextColor(xrb.w0(null, xrb.G6, false));
        this.c.setTextColor(xrb.w0(null, this.f ? xrb.q7 : xrb.y6, false));
        invalidate();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}

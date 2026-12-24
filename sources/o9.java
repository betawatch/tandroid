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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o9 extends FrameLayout implements k55, e8c {
    public final int a;
    public final kp b;
    public final kp c;
    public final n9 d;
    public ArrayList e;
    public boolean f;

    public o9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout m = rl4.m(activity, 1);
        kp kpVar = new kp(activity, false, false, false);
        this.b = kpVar;
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        kpVar.setTranslationY(-cn.M(1.0f));
        m.addView(kpVar, mgf.o(-1, 18));
        kp kpVar2 = new kp(activity, false, false, false);
        this.c = kpVar2;
        kpVar2.setTextSize(cn.M(13.0f));
        m.addView(kpVar2, mgf.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        n9 n9Var = new n9(activity, i);
        this.d = n9Var;
        n9Var.b(299L);
        addView(m, mgf.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(n9Var, mgf.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = l8c.L0(false);
        j9c M = n9c.M(l8c.c6);
        setBackground(L0);
        n9c.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new j1(this, (byte) 4));
    }

    @Override // k55
    public final void c(ArrayList arrayList) {
        kp kpVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        n9 n9Var = this.d;
        if (size == 1) {
            i55 i55Var = (i55) this.e.get(0);
            i55Var.getClass();
            if (i55Var.g(ConnectionsManager.getInstance(hwc.w0).getCurrentTime())) {
                n9Var.a(i55Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = i55Var.f;
                n9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            n9Var.f = 0;
            n9Var.c.b();
            n9Var.a.t(xo6.M0(2131750217, null), true, true);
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
            kpVar = this.b;
            if (i >= size2) {
                break;
            }
            i55 i55Var2 = (i55) this.e.get(i);
            boolean g = i55Var2.g(currentTime);
            int i2 = size2;
            long j = i55Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new co(j, kpVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = i55Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = xo6.M0(2131750282, null);
            } else {
                str = null;
                a02 = xo6.a0(null, null, 2131750281, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? xo6.M0(2131750300, null) : xo6.a0(null, null, 2131750299, Integer.valueOf(i3))));
        }
        kpVar.c(spannableStringBuilder, true, true);
        this.f = false;
        kp kpVar2 = this.c;
        if (z) {
            kpVar2.setText(xo6.M0(2131750294, str));
        } else if (z2) {
            kpVar2.setText(xo6.M0(2131750293, str));
            this.f = true;
        } else if (i3 > 1) {
            kpVar2.setText(xo6.M0(2131750289, str));
        } else {
            int i4 = ((i55) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = xo6.M0(2131750292, str);
            } else if (i4 == 2) {
                a0 = xo6.M0(2131750291, str);
            } else if (i4 == 3) {
                a0 = xo6.M0(2131750290, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = xo6.a0(null, null, 2131750284, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = xo6.a0(null, null, 2131750287, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = xo6.a0(null, null, 2131750283, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = xo6.a0(null, null, 2131750285, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = xo6.a0(null, null, 2131750283, Integer.valueOf(i4));
                }
                kpVar2.setText(xo6.a0(str2, str2, 2131750288, a0));
            }
            str2 = str;
            kpVar2.setText(xo6.a0(str2, str2, 2131750288, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        m55.c(i).f.add(this);
        c(m55.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m55.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        this.b.setTextColor(l8c.v0(null, l8c.A6, false));
        this.c.setTextColor(l8c.v0(null, this.f ? l8c.k7 : l8c.s6, false));
        invalidate();
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}

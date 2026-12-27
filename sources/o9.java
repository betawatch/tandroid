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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o9 extends FrameLayout implements f55, hrd {
    public final int a;
    public final ip b;
    public final ip c;
    public final n9 d;
    public ArrayList e;
    public boolean f;

    public o9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout m = kl4.m(activity, 1);
        ip ipVar = new ip(activity, false, false, false);
        this.b = ipVar;
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.o());
        ipVar.setTranslationY(-an.M(1.0f));
        m.addView(ipVar, tzg.o(-1, 18));
        ip ipVar2 = new ip(activity, false, false, false);
        this.c = ipVar2;
        ipVar2.setTextSize(an.M(13.0f));
        m.addView(ipVar2, tzg.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        n9 n9Var = new n9(activity, i);
        this.d = n9Var;
        n9Var.b(299L);
        addView(m, tzg.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(n9Var, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = ord.L0(false);
        msd M = qsd.M(ord.c6);
        setBackground(L0);
        qsd.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new j1(this, (byte) 4));
    }

    @Override // f55
    public final void c(ArrayList arrayList) {
        ip ipVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        n9 n9Var = this.d;
        if (size == 1) {
            d55 d55Var = (d55) this.e.get(0);
            d55Var.getClass();
            if (d55Var.g(ConnectionsManager.getInstance(mfe.w0).getCurrentTime())) {
                n9Var.a(d55Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d55Var.f;
                n9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            n9Var.f = 0;
            n9Var.c.b();
            n9Var.a.t(qo6.M0(2131750216, null), true, true);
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
            ipVar = this.b;
            if (i >= size2) {
                break;
            }
            d55 d55Var2 = (d55) this.e.get(i);
            boolean g = d55Var2.g(currentTime);
            int i2 = size2;
            long j = d55Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new ao(j, ipVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = d55Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = qo6.M0(2131750281, null);
            } else {
                str = null;
                a02 = qo6.a0(null, null, 2131750280, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? qo6.M0(2131750299, null) : qo6.a0(null, null, 2131750298, Integer.valueOf(i3))));
        }
        ipVar.c(spannableStringBuilder, true, true);
        this.f = false;
        ip ipVar2 = this.c;
        if (z) {
            ipVar2.setText(qo6.M0(2131750293, str));
        } else if (z2) {
            ipVar2.setText(qo6.M0(2131750292, str));
            this.f = true;
        } else if (i3 > 1) {
            ipVar2.setText(qo6.M0(2131750288, str));
        } else {
            int i4 = ((d55) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = qo6.M0(2131750291, str);
            } else if (i4 == 2) {
                a0 = qo6.M0(2131750290, str);
            } else if (i4 == 3) {
                a0 = qo6.M0(2131750289, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = qo6.a0(null, null, 2131750283, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = qo6.a0(null, null, 2131750286, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = qo6.a0(null, null, 2131750282, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = qo6.a0(null, null, 2131750284, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = qo6.a0(null, null, 2131750282, Integer.valueOf(i4));
                }
                ipVar2.setText(qo6.a0(str2, str2, 2131750287, a0));
            }
            str2 = str;
            ipVar2.setText(qo6.a0(str2, str2, 2131750287, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        h55.c(i).f.add(this);
        c(h55.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h55.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        this.b.setTextColor(ord.v0(null, ord.A6, false));
        this.c.setTextColor(ord.v0(null, this.f ? ord.k7 : ord.s6, false));
        invalidate();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}

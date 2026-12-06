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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n9 extends FrameLayout implements kz4, kvb {
    public final int a;
    public final ao b;
    public final ao c;
    public final m9 d;
    public ArrayList e;
    public boolean f;

    public n9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout l = gu2.l(activity, 1);
        ao aoVar = new ao(activity, false, false, false);
        this.b = aoVar;
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setTypeface(ul.o());
        aoVar.setTranslationY(-ul.M(1.0f));
        l.addView(aoVar, n0f.o(-1, 18));
        ao aoVar2 = new ao(activity, false, false, false);
        this.c = aoVar2;
        aoVar2.setTextSize(ul.M(13.0f));
        l.addView(aoVar2, n0f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        m9 m9Var = new m9(activity, i);
        this.d = m9Var;
        m9Var.b(299L);
        addView(l, n0f.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(m9Var, n0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable M0 = svb.M0(false);
        mwb M = qwb.M(svb.i6);
        setBackground(M0);
        qwb.j(this, M0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override // kz4
    public final void c(ArrayList arrayList) {
        ao aoVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        m9 m9Var = this.d;
        if (size == 1) {
            iz4 iz4Var = (iz4) this.e.get(0);
            iz4Var.getClass();
            if (iz4Var.g(ConnectionsManager.getInstance(uic.t0).getCurrentTime())) {
                m9Var.a(iz4Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = iz4Var.f;
                m9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            m9Var.f = 0;
            m9Var.c.b();
            m9Var.a.t(fg6.M0(2131750290, null), true, true);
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
            aoVar = this.b;
            if (i >= size2) {
                break;
            }
            iz4 iz4Var2 = (iz4) this.e.get(i);
            boolean g = iz4Var2.g(currentTime);
            int i2 = size2;
            long j = iz4Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new um(j, aoVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = iz4Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = fg6.M0(2131750355, null);
            } else {
                str = null;
                a02 = fg6.a0(null, null, 2131750354, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? fg6.M0(2131750373, null) : fg6.a0(null, null, 2131750372, Integer.valueOf(i3))));
        }
        aoVar.c(spannableStringBuilder, true, true);
        this.f = false;
        ao aoVar2 = this.c;
        if (z) {
            aoVar2.setText(fg6.M0(2131750367, str));
        } else if (z2) {
            aoVar2.setText(fg6.M0(2131750366, str));
            this.f = true;
        } else if (i3 > 1) {
            aoVar2.setText(fg6.M0(2131750362, str));
        } else {
            int i4 = ((iz4) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = fg6.M0(2131750365, str);
            } else if (i4 == 2) {
                a0 = fg6.M0(2131750364, str);
            } else if (i4 == 3) {
                a0 = fg6.M0(2131750363, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = fg6.a0(null, null, 2131750357, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = fg6.a0(null, null, 2131750360, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = fg6.a0(null, null, 2131750356, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = fg6.a0(null, null, 2131750358, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = fg6.a0(null, null, 2131750356, Integer.valueOf(i4));
                }
                aoVar2.setText(fg6.a0(str2, str2, 2131750361, a0));
            }
            str2 = str;
            aoVar2.setText(fg6.a0(str2, str2, 2131750361, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        mz4.c(i).f.add(this);
        c(mz4.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mz4.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        this.b.setTextColor(svb.x0(null, svb.G6, false));
        this.c.setTextColor(svb.x0(null, this.f ? svb.q7 : svb.y6, false));
        invalidate();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}

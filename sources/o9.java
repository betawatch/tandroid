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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class o9 extends FrameLayout implements j05, h0c {
    public final int a;
    public final jo b;
    public final jo c;
    public final n9 d;
    public ArrayList e;
    public boolean f;

    public o9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout k = xu2.k(activity, 1);
        jo joVar = new jo(activity, false, false, false);
        this.b = joVar;
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        joVar.setTranslationY(-bm.M(1.0f));
        k.addView(joVar, n6f.o(-1, 18));
        jo joVar2 = new jo(activity, false, false, false);
        this.c = joVar2;
        joVar2.setTextSize(bm.M(13.0f));
        k.addView(joVar2, n6f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        n9 n9Var = new n9(activity, i);
        this.d = n9Var;
        n9Var.b(299L);
        addView(k, n6f.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(n9Var, n6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = p0c.L0(false);
        n1c M = r1c.M(p0c.c6);
        setBackground(L0);
        r1c.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override // j05
    public final void c(ArrayList arrayList) {
        jo joVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        n9 n9Var = this.d;
        if (size == 1) {
            h05 h05Var = (h05) this.e.get(0);
            h05Var.getClass();
            if (h05Var.g(ConnectionsManager.getInstance(znc.t0).getCurrentTime())) {
                n9Var.a(h05Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = h05Var.f;
                n9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            n9Var.f = 0;
            n9Var.c.b();
            n9Var.a.t(wi6.M0(2131750250, null), true, true);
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
            joVar = this.b;
            if (i >= size2) {
                break;
            }
            h05 h05Var2 = (h05) this.e.get(i);
            boolean g = h05Var2.g(currentTime);
            int i2 = size2;
            long j = h05Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new bn(j, joVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = h05Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = wi6.M0(2131750315, null);
            } else {
                str = null;
                a02 = wi6.a0(null, null, 2131750314, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? wi6.M0(2131750333, null) : wi6.a0(null, null, 2131750332, Integer.valueOf(i3))));
        }
        joVar.c(spannableStringBuilder, true, true);
        this.f = false;
        jo joVar2 = this.c;
        if (z) {
            joVar2.setText(wi6.M0(2131750327, str));
        } else if (z2) {
            joVar2.setText(wi6.M0(2131750326, str));
            this.f = true;
        } else if (i3 > 1) {
            joVar2.setText(wi6.M0(2131750322, str));
        } else {
            int i4 = ((h05) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = wi6.M0(2131750325, str);
            } else if (i4 == 2) {
                a0 = wi6.M0(2131750324, str);
            } else if (i4 == 3) {
                a0 = wi6.M0(2131750323, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = wi6.a0(null, null, 2131750317, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = wi6.a0(null, null, 2131750320, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = wi6.a0(null, null, 2131750316, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = wi6.a0(null, null, 2131750318, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = wi6.a0(null, null, 2131750316, Integer.valueOf(i4));
                }
                joVar2.setText(wi6.a0(str2, str2, 2131750321, a0));
            }
            str2 = str;
            joVar2.setText(wi6.a0(str2, str2, 2131750321, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        l05.c(i).f.add(this);
        c(l05.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l05.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        this.b.setTextColor(p0c.v0(null, p0c.A6, false));
        this.c.setTextColor(p0c.v0(null, this.f ? p0c.k7 : p0c.s6, false));
        invalidate();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}

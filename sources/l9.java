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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l9 extends FrameLayout implements ex4, tqb {
    public final int a;
    public final jo b;
    public final jo c;
    public final k9 d;
    public ArrayList e;
    public boolean f;

    public l9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout m = ht2.m(activity, 1);
        jo joVar = new jo(activity, false, false, false);
        this.b = joVar;
        joVar.setTextSize(hm.L(14.0f));
        joVar.setTypeface(hm.o());
        joVar.setTranslationY(-hm.L(1.0f));
        m.addView(joVar, dve.o(-1, 18));
        jo joVar2 = new jo(activity, false, false, false);
        this.c = joVar2;
        joVar2.setTextSize(hm.L(13.0f));
        m.addView(joVar2, dve.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        k9 k9Var = new k9(activity, i);
        this.d = k9Var;
        k9Var.b(299L);
        addView(m, dve.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(k9Var, dve.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = brb.L0(false);
        wrb M = asb.M(brb.i6);
        setBackground(L0);
        asb.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override // ex4
    public final void c(ArrayList arrayList) {
        jo joVar;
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
            if (cx4Var.g(ConnectionsManager.getInstance(aec.t0).getCurrentTime())) {
                k9Var.a(cx4Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var.f;
                k9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            k9Var.f = 0;
            k9Var.c.b();
            k9Var.a.t(nd6.M0(2131750265, null), true, true);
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
            cx4 cx4Var2 = (cx4) this.e.get(i);
            boolean g = cx4Var2.g(currentTime);
            int i2 = size2;
            long j = cx4Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new hn(j, joVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                a02 = nd6.M0(2131750330, null);
            } else {
                str = null;
                a02 = nd6.a0(null, null, 2131750329, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? nd6.M0(2131750348, null) : nd6.a0(null, null, 2131750347, Integer.valueOf(i3))));
        }
        joVar.c(spannableStringBuilder, true, true);
        this.f = false;
        jo joVar2 = this.c;
        if (z) {
            joVar2.setText(nd6.M0(2131750342, str));
        } else if (z2) {
            joVar2.setText(nd6.M0(2131750341, str));
            this.f = true;
        } else if (i3 > 1) {
            joVar2.setText(nd6.M0(2131750337, str));
        } else {
            int i4 = ((cx4) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = nd6.M0(2131750340, str);
            } else if (i4 == 2) {
                a0 = nd6.M0(2131750339, str);
            } else if (i4 == 3) {
                a0 = nd6.M0(2131750338, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = nd6.a0(null, null, 2131750332, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = nd6.a0(null, null, 2131750335, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = nd6.a0(null, null, 2131750331, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = nd6.a0(null, null, 2131750333, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = nd6.a0(null, null, 2131750331, Integer.valueOf(i4));
                }
                joVar2.setText(nd6.a0(str2, str2, 2131750336, a0));
            }
            str2 = str;
            joVar2.setText(nd6.a0(str2, str2, 2131750336, a0));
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        this.b.setTextColor(brb.w0(null, brb.G6, false));
        this.c.setTextColor(brb.w0(null, this.f ? brb.q7 : brb.y6, false));
        invalidate();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

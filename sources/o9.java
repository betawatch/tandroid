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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o9 extends FrameLayout implements g45, c6c {
    public final int a;
    public final ko b;
    public final ko c;
    public final n9 d;
    public ArrayList e;
    public boolean f;

    public o9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout m = nk4.m(activity, 1);
        ko koVar = new ko(activity, false, false, false);
        this.b = koVar;
        koVar.setTextSize(cm.M(14.0f));
        koVar.setTypeface(cm.o());
        koVar.setTranslationY(-cm.M(1.0f));
        m.addView(koVar, zdf.o(-1, 18));
        ko koVar2 = new ko(activity, false, false, false);
        this.c = koVar2;
        koVar2.setTextSize(cm.M(13.0f));
        m.addView(koVar2, zdf.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        n9 n9Var = new n9(activity, i);
        this.d = n9Var;
        n9Var.b(299L);
        addView(m, zdf.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(n9Var, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable K0 = j6c.K0(false);
        i7c M = m7c.M(j6c.c6);
        setBackground(K0);
        m7c.j(this, K0, null, M, null);
        updateColors();
        setOnClickListener(new j1(this, (byte) 4));
    }

    @Override // g45
    public final void c(ArrayList arrayList) {
        ko koVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        n9 n9Var = this.d;
        if (size == 1) {
            e45 e45Var = (e45) this.e.get(0);
            e45Var.getClass();
            if (e45Var.g(ConnectionsManager.getInstance(ztc.w0).getCurrentTime())) {
                n9Var.a(e45Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = e45Var.f;
                n9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            n9Var.f = 0;
            n9Var.c.b();
            n9Var.a.t(on6.M0(2131750263, null), true, true);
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
            koVar = this.b;
            if (i >= size2) {
                break;
            }
            e45 e45Var2 = (e45) this.e.get(i);
            boolean g = e45Var2.g(currentTime);
            int i2 = size2;
            long j = e45Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new cn(j, koVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = e45Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = on6.M0(2131750328, null);
            } else {
                str = null;
                a02 = on6.a0(null, null, 2131750327, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? on6.M0(2131750346, null) : on6.a0(null, null, 2131750345, Integer.valueOf(i3))));
        }
        koVar.c(spannableStringBuilder, true, true);
        this.f = false;
        ko koVar2 = this.c;
        if (z) {
            koVar2.setText(on6.M0(2131750340, str));
        } else if (z2) {
            koVar2.setText(on6.M0(2131750339, str));
            this.f = true;
        } else if (i3 > 1) {
            koVar2.setText(on6.M0(2131750335, str));
        } else {
            int i4 = ((e45) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = on6.M0(2131750338, str);
            } else if (i4 == 2) {
                a0 = on6.M0(2131750337, str);
            } else if (i4 == 3) {
                a0 = on6.M0(2131750336, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = on6.a0(null, null, 2131750330, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = on6.a0(null, null, 2131750333, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = on6.a0(null, null, 2131750329, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = on6.a0(null, null, 2131750331, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = on6.a0(null, null, 2131750329, Integer.valueOf(i4));
                }
                koVar2.setText(on6.a0(str2, str2, 2131750334, a0));
            }
            str2 = str;
            koVar2.setText(on6.a0(str2, str2, 2131750334, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        i45.c(i).f.add(this);
        c(i45.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i45.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        this.b.setTextColor(j6c.v0(null, j6c.A6, false));
        this.c.setTextColor(j6c.v0(null, this.f ? j6c.k7 : j6c.s6, false));
        invalidate();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

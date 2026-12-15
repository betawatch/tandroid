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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class o9 extends FrameLayout implements d05, xxb {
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
        LinearLayout k = zu2.k(activity, 1);
        jo joVar = new jo(activity, false, false, false);
        this.b = joVar;
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        joVar.setTranslationY(-bm.M(1.0f));
        k.addView(joVar, j3f.o(-1, 18));
        jo joVar2 = new jo(activity, false, false, false);
        this.c = joVar2;
        joVar2.setTextSize(bm.M(13.0f));
        k.addView(joVar2, j3f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        n9 n9Var = new n9(activity, i);
        this.d = n9Var;
        n9Var.b(299L);
        addView(k, j3f.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(n9Var, j3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable K0 = eyb.K0(false);
        czb M = gzb.M(eyb.c6);
        setBackground(K0);
        gzb.j(this, K0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override // d05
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
            b05 b05Var = (b05) this.e.get(0);
            b05Var.getClass();
            if (b05Var.g(ConnectionsManager.getInstance(glc.t0).getCurrentTime())) {
                n9Var.a(b05Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = b05Var.f;
                n9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            n9Var.f = 0;
            n9Var.c.b();
            n9Var.a.t(ii6.M0(2131750287, null), true, true);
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
            b05 b05Var2 = (b05) this.e.get(i);
            boolean g = b05Var2.g(currentTime);
            int i2 = size2;
            long j = b05Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new bn(j, joVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = b05Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = ii6.M0(2131750352, null);
            } else {
                str = null;
                a02 = ii6.a0(null, null, 2131750351, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? ii6.M0(2131750370, null) : ii6.a0(null, null, 2131750369, Integer.valueOf(i3))));
        }
        joVar.c(spannableStringBuilder, true, true);
        this.f = false;
        jo joVar2 = this.c;
        if (z) {
            joVar2.setText(ii6.M0(2131750364, str));
        } else if (z2) {
            joVar2.setText(ii6.M0(2131750363, str));
            this.f = true;
        } else if (i3 > 1) {
            joVar2.setText(ii6.M0(2131750359, str));
        } else {
            int i4 = ((b05) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = ii6.M0(2131750362, str);
            } else if (i4 == 2) {
                a0 = ii6.M0(2131750361, str);
            } else if (i4 == 3) {
                a0 = ii6.M0(2131750360, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = ii6.a0(null, null, 2131750354, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = ii6.a0(null, null, 2131750357, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = ii6.a0(null, null, 2131750353, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = ii6.a0(null, null, 2131750355, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = ii6.a0(null, null, 2131750353, Integer.valueOf(i4));
                }
                joVar2.setText(ii6.a0(str2, str2, 2131750358, a0));
            }
            str2 = str;
            joVar2.setText(ii6.a0(str2, str2, 2131750358, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        f05.c(i).f.add(this);
        c(f05.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f05.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // xxb
    public final void updateColors() {
        this.b.setTextColor(eyb.v0(null, eyb.A6, false));
        this.c.setTextColor(eyb.v0(null, this.f ? eyb.k7 : eyb.s6, false));
        invalidate();
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
